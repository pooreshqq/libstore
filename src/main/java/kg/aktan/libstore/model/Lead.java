package kg.aktan.libstore.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lead {
    //айди заявки
    private int id;
    //дата заявки
    private LocalDate date;
    //статус заявки
    //нужны статусы заявок, шаблон проектирования применим

}
