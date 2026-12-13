package kg.aktan.libstore.model;

import kg.aktan.libstore.model.order_state.OrderState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Order {
    private Integer id;

    private Integer customerId;

    private Integer employeeId;

    private LocalDateTime createdAt;

    private OrderState orderState;
}
