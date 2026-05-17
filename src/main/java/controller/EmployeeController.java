package controller;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import exceptions.EmployeeException;
import service.EmployeeService;
import view.EmployeeView;

import java.util.List;

public class EmployeeController {
    private final EmployeeView view;
    private final EmployeeService service;

    public EmployeeController(EmployeeView view, EmployeeService service){
        this.view = view;
        this.service = service;

    }
    public void create(){
        EmployeeCreateRequest request = view.createEmployee();
        EmployeeResponse response = service.createEmployee(request);
        view.displayEmployeeResponse(response, "Created Employee");
    }
    public void update(){
        Long id = view.inputId();
        EmployeeCreateRequest request =view.updateEmployee();
        EmployeeResponse response = service.updateEmployee(id, request);
        view.displayEmployeeResponse(
                response, "Updated Employee"
        );

    }
    public void getAll(){
        List<EmployeeResponse> responseList = service.getAllEmployee();
        view.displayTableEmployee(responseList);
    }

    public void getByID(){
        Long id = view.inputId();
        EmployeeResponse response = service.getEmployeeById(id);
        view.displayEmployeeResponse(response, "Employee Details.");
    }

    public void delete() {
        Long id = view.inputId();
        try {
            EmployeeResponse employee = service.getEmployeeById(id);
            view.displayEmployeeResponse(employee,"Employee Found");
            boolean confirm = view.confirmDelete();
            if (!confirm) {
                System.out.println("Delete operation cancelled.");
                return;
            }
            service.deleteEmployee(id);
            System.out.println("Employee deleted successfully.");

        } catch (EmployeeException e) {
            System.out.println("Info: " + e.getMessage());
        }
    }

    public void start(){
        while (true){
            int option = view.showMenuAndGetOption();
            if(option == 0){
                System.out.println("Exiting........");
                System.exit(0);
            }
            switch (option){
                case 1 -> create();
                case 2 -> update();
                case 3 -> getAll();
                case 4 -> {
                    do {
                        try {
                            getByID();
                        } catch (EmployeeException e) {
                            System.out.println("Info: " + e.getMessage());
                        }
                    } while (view.continueOption("Search again? (y/n): "));
                }

                case 5 -> {
                    do {
                        try {
                            delete();
                        } catch (EmployeeException e) {
                            System.out.println("Info: " + e.getMessage());
                        }
                    } while (view.continueOption("Delete another employee? (y/n): "));
                }
                default -> System.out.println("Invalid Option!");


            }
        }
    }
}
