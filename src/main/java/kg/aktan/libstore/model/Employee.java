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
    //айди пользователя
    private int id;

    //ФИО пользователя
    private String fullName;

    //Должность
    private String position;

    //Логин пользователя
    private String login;



    //Функция входа в систему
    private boolean authorize;
}
