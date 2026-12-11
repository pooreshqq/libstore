package kg.aktan.libstore.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//книга
//завершенная версия для мвп
public class Book {
    //айди книги
    private int id;

    //название книги
    private String title;

   //автор книги
    private String author;

    //описание книги
    private String description;

    //издательство
    private String publisher;

    //дата издания
    private int publishingYear;

    //цена
    private double price;

    //Количество
    private int quantity;
}


