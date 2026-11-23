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

//Продажа
public class Sale {
    //айди продажи
    private int id;
    //дата продажи
    private LocalDate date;
    //сумма продажи
    private double amount;
    //скидка
    private double discount;


    //методы:
    //- рассчитать сумму
    //- провести оплату
}
