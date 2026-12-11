package kg.aktan.libstore.model;

import kg.aktan.libstore.model.enums.EmployeePosition;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Employee extends User{
    private EmployeePosition position;
}
