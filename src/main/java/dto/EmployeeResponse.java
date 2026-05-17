package dto;

import java.time.LocalDate;

public record  EmployeeResponse (
    Long id,
    String firstName,
    String lastName,
    String gender,
    Double salary,
    LocalDate hireDate
){

}
