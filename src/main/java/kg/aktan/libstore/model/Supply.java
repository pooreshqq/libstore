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
public class Supply {
    private int id;
    private LocalDate date;
    private String supplier;
    private int InvoiceNumber;

    //Методы
    //- принять
}
