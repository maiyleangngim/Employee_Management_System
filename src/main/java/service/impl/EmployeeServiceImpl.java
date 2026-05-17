package service.impl;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import exceptions.EmployeeException;
import mapper.EmployeeMapper;
import model.Employee;
import repository.EmployeeRepository;
import service.EmployeeService;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(EmployeeRepository repository, EmployeeMapper mapper){
        this.repository = repository;
        this.mapper = mapper;

    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException {
        Employee employee = mapper.fromEmployeeCreateRequest(request);
        Employee emp = repository.save(employee);
        return mapper.toEmployeeResponse(emp);
    }

    @Override
    public List<EmployeeResponse> getAllEmployee() throws EmployeeException {
        if (repository.findAll().isEmpty()){
            throw new EmployeeException("No Data Yet");

        }
        return repository.findAll()
                .stream()
                .map(mapper::toEmployeeResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) throws EmployeeException {
        return repository.findAll()
                .stream()
                .filter(employee -> employee.getId().equals(id))
                .map(mapper::toEmployeeResponse)
                .findFirst()
                .orElseThrow(
                        () -> new EmployeeException("Employee Not Found")
                );

    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeCreateRequest request) throws EmployeeException {
        Employee existingEmployee = repository.findAll()
                .stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .orElseThrow(
                        () -> new EmployeeException("Employee Not found")
                );
        existingEmployee.setFirstName(request.firstName());
        existingEmployee.setLastName(request.lastName());
        existingEmployee.setGender(request.gender());
        existingEmployee.setSalary(request.salary());
        existingEmployee.setHireDate(request.hireDate());

        Employee updatedEmployee =
                repository.update(existingEmployee);

        return mapper.toEmployeeResponse(updatedEmployee);

    }

    @Override
    public void deleteEmployee(Long id) throws EmployeeException {
        Employee employee = repository.findAll()
                .stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElseThrow(
                        () -> new EmployeeException("Employee not found")
                );
        boolean deleted = repository.delete(employee.getId());
        if (!deleted){
            throw new EmployeeException("Delete Failed");
        }
    }
}
