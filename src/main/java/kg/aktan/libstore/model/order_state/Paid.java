package kg.aktan.libstore.model.order_state;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

public class Paid implements OrderState{
    @Override
    public String getCode() {
        return "PAID";
    }

    @Override
    public OrderState switchCreated() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Оплачен\" на \"Создан\" ");
    }

    @Override
    public OrderState switchPaid() throws IllegalStateException {
        throw new IllegalStateException("Статус заказа и так \"Оплачен\"");
    }

    @Override
    public OrderState switchReadyForPickup() {
        return new ReadyForPickup();
    }

    @Override
    public OrderState switchCompleted() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Оплачен\" на \"Завершен\" ");
    }

    @Override
    public OrderState switchCancelled() {
        return new Cancelled();
    }
}
