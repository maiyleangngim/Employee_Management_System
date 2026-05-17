package model;
import lombok.*;
import lombok.NonNull;
import java.time.LocalDate;


@Setter
@Getter
@NoArgsConstructor
@ToString
@AllArgsConstructor

public class Employee {

    @NonNull
    private Long id;
    private String firstName;
    private String lastName;
    private String gender;
    private Double salary;
    private LocalDate hireDate;


    public Employee(String firstname, String lastName, String gender, Double salary, LocalDate hireDate) {
        this.firstName = firstname;
        this.lastName = lastName;
        this.gender = gender;
        this.salary = salary;
        this.hireDate = hireDate;
    }
}
