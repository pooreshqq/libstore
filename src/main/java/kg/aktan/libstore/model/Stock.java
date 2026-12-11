package kg.aktan.libstore.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Stock {
    //айди книги, это и первичный, и вторичный ключ
    private Integer bookId;

    //количество книг в стоке
    private Integer quantity;

}
