package view;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.text.Format;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeView {
    private final Scanner scanner = new Scanner(System.in);
    public EmployeeCreateRequest createEmployee(){
        System.out.println("================ [[Employee Creation]] =================");
        String firstname = getStringInput(scanner, "[-] Input First Name: ");
        String lastname = getStringInput(scanner, "[-] Input Last Name: ");
        String gender = getGenderInput(scanner, "[-] Choose Gender: ");
        Double salary = getDoubleInput(scanner, "[-] Input Salary: ");
        LocalDate hire = getDateTimeInput(scanner, "[-] Input Hire Date: ");

        return new EmployeeCreateRequest(firstname, lastname, gender, salary, hire);
    }
    public Long inputId(){
        while (true){
            System.out.println("[-] Input ID: ");
            try{
                return Long.parseLong(scanner.nextLine());

            }catch (NumberFormatException e){
                System.out.println("Invalid!");
            }
        }
    }

    private String getStringInput(Scanner sc, String context){
        while(true){
            System.out.print(context);
            String input = sc.nextLine();
            if(input.isBlank() || !input.matches("[A-Za-z]{2,}")){
                System.out.println("Invalid Input. Please try again.");
            }
            else {
                return input;
            }
        }

    }

    public String getGenderInput(Scanner sc, String context){
        while (true){
            System.out.println(context);
            System.out.println("""
                    1. Male
                    2. Female
                    3. Other
                    """);
            System.out.print("- Enter an option: ");
            String choice = sc.nextLine();
            switch (choice){
                case "1" -> {
                    return "Male";
                }
                case "2" -> {
                    return "Female";
                }
                case "3" -> {
                    return "Other";
                }
                default -> System.out.println("Invalid option! Please choose 1 to 3.");
            }
        }
    }

    private Double getDoubleInput(Scanner sc, String context){
        while (true){
            System.out.print(context);
            try {
                double salary = Double.parseDouble(sc.nextLine());
                if(salary < 0){
                    System.out.println("Salary cannot be negative");
                    continue;
                }
                return salary;
            }catch (NumberFormatException e){
                System.out.println("Invalid Double Value. Please try again.");
            }
        }

    }
    private LocalDate getDateTimeInput(Scanner sc, String context){
        while (true) {
            System.out.print(context);
            String input = sc.nextLine();

            if (!input.matches("^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$")) {
                System.out.println("Invalid Format for Date (yyyy-MM-dd). Try Again.");
            } else {
                LocalDate result = LocalDate.parse(input);
                if (result.isAfter(LocalDate.now())) {
                    System.out.println("Cannot hire employee from the future");
                } else {
                    return result;
                }
            }

        }
    }

    public void displayEmployeeResponse(EmployeeResponse response, String context){
        Table table = new Table(
                3,
                BorderStyle.CLASSIC
        );
        table.addCell(context, 3);
        table.addCell("ID");
        table.addCell(response.id().toString(), 2);

        table.addCell("First Name");
        table.addCell(response.firstName(), 2);
        table.addCell("Last Name");
        table.addCell(response.lastName(), 2);
        table.addCell("Gender");
        table.addCell(response.gender(), 2);
        table.addCell("Salary");
        table.addCell(response.salary().toString(), 2);
        table.addCell("Hire Date");
        table.addCell(response.hireDate().toString(), 2);
        System.out.println(table.render());
    }

    public void displayTableEmployee(List<EmployeeResponse> responses){
        Table table = new Table(
                6,
                BorderStyle.CLASSIC
        );
        String[] columns = {"ID", "First Name", "Last Name", "Gender", "Salary", "Hire Date"};
        for(String column : columns){
            table.addCell(column);
        }
        responses.forEach(
                user -> {
                    table.addCell(user.id().toString());
                    table.addCell(user.firstName());
                    table.addCell(user.lastName());
                    table.addCell(user.gender());
                    table.addCell(user.salary().toString());
                    table.addCell(user.hireDate().toString());

                }
        );
        System.out.println(table.render());
    }

    public EmployeeCreateRequest updateEmployee(){
        System.out.println("=============== [[Employee Update]] ===============");

        String firstname = getStringInput(scanner, "[-] Input First Name: ");
        String lastname = getStringInput(scanner, "[-] Input Last Name: ");
        String gender = getStringInput(scanner, "[-] Input Gender: ");
        Double salary = getDoubleInput(scanner, "[-] Input Salary: ");
        LocalDate hire = getDateTimeInput(scanner, "[-] Input Hire Date: ");

        return new EmployeeCreateRequest(
                firstname,
                lastname,
                gender,
                salary,
                hire
        );
    }

    public int showMenuAndGetOption(){
        while (true) {
            System.out.println("""
                =============== [[ Employee Management ]] =================
                
                1. Create Employee
                2. Update Employee
                3. Get all Employee
                4. Get Employees by ID
                5. Delete Employee
                0. Exit the System
                
                ============================================================
                """);
            System.out.print("Choose an option (0-5): ");
            try {
                int option = Integer.parseInt(scanner.nextLine());
                if (option < 0 || option > 5) {
                    System.out.println("Option must be between 0 and 5.");
                    continue;
                }
                return option;
            } catch (NumberFormatException e) {

                System.out.println("Invalid Input! Please input a number.");
            }
        }

    }

    public boolean continueOption(String context){
        while (true){
            System.out.println(context);
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("y")){
                return true;
            }
            if (choice.equalsIgnoreCase("n")){
                return false;
            }
            System.out.println("Invalid choice! Please enter y or n.");
        }
    }

    public boolean confirmDelete(){
        while (true){
            System.out.println("Are you sure you want to delete? (y/n): ");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("y")) {
                return true;
            } else if (choice.equalsIgnoreCase("n")) {
                return false;
            }else System.out.println("Invalid choice! Please enter y or n.");
        }
    }


}
