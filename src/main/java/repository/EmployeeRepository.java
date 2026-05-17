package repository;

import config.DBConnection;
import model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    public List<Employee> findAll(){
        List<Employee> emps = new ArrayList<>();
        String sql = "select * from employees";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()){
                Employee singleRecord = new Employee();
                singleRecord.setId(resultSet.getLong("id"));
                singleRecord.setFirstName(resultSet.getString("first_name"));
                singleRecord.setLastName(resultSet.getString("last_name"));
                singleRecord.setGender(resultSet.getString("gender"));
                singleRecord.setSalary(resultSet.getDouble("salary"));
                singleRecord.setHireDate(resultSet.getDate("hire_date").toLocalDate());
                emps.add(singleRecord);
            }
            return emps;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public Employee save(Employee employee){
        String sql ="""
                insert into employees (first_name, last_name, gender ,salary, hire_date)
                values (?, ?, ?, ?, ?) returning *;
                """;
        Employee singleRecord = new Employee();

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement pts = conn.prepareStatement(sql)){
            pts.setString(1, employee.getFirstName());
            pts.setString(2, employee.getLastName());
            pts.setString(3, employee.getGender());
            pts.setDouble(4, employee.getSalary());
            pts.setDate(5, Date.valueOf(employee.getHireDate()));

            try (ResultSet rs = pts.executeQuery()){
                if(rs.next()){
                    singleRecord.setId(rs.getLong("id"));
                    singleRecord.setFirstName(rs.getString("first_name"));
                    singleRecord.setFirstName(rs.getString("last_name"));
                    singleRecord.setGender(rs.getString("gender"));
                    singleRecord.setSalary(rs.getDouble("salary"));
                    singleRecord.setHireDate(rs.getDate("hire_date").toLocalDate());
                }
            }

        }
        catch (SQLException e){
            System.out.println("Error insert data");
        }
        return singleRecord;
    }

    public Employee update(Employee employee) {

        String sql = """
            UPDATE employees
            SET first_name = ?,
                last_name = ?,
                gender = ?,
                salary = ?,
                hire_date = ?
            WHERE id = ?
            RETURNING *;
            """;

        Employee updatedEmployee = new Employee();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pts = conn.prepareStatement(sql)) {

            pts.setString(1, employee.getFirstName());
            pts.setString(2, employee.getLastName());
            pts.setString(3, employee.getGender());
            pts.setDouble(4, employee.getSalary());
            pts.setDate(5, Date.valueOf(employee.getHireDate()));
            pts.setLong(6, employee.getId());

            try (ResultSet rs = pts.executeQuery()) {

                if (rs.next()) {

                    updatedEmployee.setId(rs.getLong("id"));
                    updatedEmployee.setFirstName(rs.getString("first_name"));
                    updatedEmployee.setLastName(rs.getString("last_name"));
                    updatedEmployee.setGender(rs.getString("gender"));
                    updatedEmployee.setSalary(rs.getDouble("salary"));
                    updatedEmployee.setHireDate(
                            rs.getDate("hire_date").toLocalDate()
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error updating data");
            System.out.println(e.getMessage());
        }

        return updatedEmployee;
    }

    public boolean delete(Long id){
        String sql = """
                DELETE FROM employees
                WHERE id = ?;
                
                """;
        try (Connection conn = DBConnection.getConnection();
        PreparedStatement pts = conn.prepareStatement(sql)){
            pts.setLong(1, id);
            int rows = pts.executeUpdate();
            return rows > 0;
        } catch (SQLException e){
            System.out.println("Error: deleting employee");
        }
        return false;
    }


}
