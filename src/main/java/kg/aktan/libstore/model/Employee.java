package kg.aktan.libstore.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@RequiredArgsConstructor
@Setter
@Getter
public class Employee {
    //айди сотрудника
    private int id;

    //ФИО сотрудника
    private String fullName;

    //Должность
    private String position;

    //Логин сотрудника
    private String login;




}
