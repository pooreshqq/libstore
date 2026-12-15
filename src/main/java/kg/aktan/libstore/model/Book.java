package kg.aktan.libstore.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//книга
//завершенная версия для мвп
public class Book {
    //айди книги
    private Integer id;

    //название книги
    private String title;

    //описание книги
    private String description;

   //автор книги
    private String author;

    //издательство
    private String publisher;

    //дата издания
    private Integer publishingYear;

    //цена
    private BigDecimal price;

}


