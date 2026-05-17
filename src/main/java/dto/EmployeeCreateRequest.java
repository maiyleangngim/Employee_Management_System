package dto;

import java.time.LocalDate;

public record EmployeeCreateRequest(
        String firstName,
        String lastName,
        String gender,
        Double salary,
        LocalDate hireDate
){
}
