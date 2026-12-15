package kg.aktan.libstore.model;

import kg.aktan.libstore.model.enums.CustomerDiscount;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Customer extends User{
    private CustomerDiscount discount;
}
