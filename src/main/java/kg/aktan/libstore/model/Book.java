package kg.aktan.libstore.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    private int id;
    private String title;
    //надо добавить описание
    private String author;
    private String publisher;
    private int publishingYear;
    private double price;
    private int quantity;
}


