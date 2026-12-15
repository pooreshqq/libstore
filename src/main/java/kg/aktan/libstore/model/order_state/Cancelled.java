package kg.aktan.libstore.model.order_state;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

public class Cancelled implements OrderState{
    @Override
    public String getCode() {
        return "CANCELLED";
    }

    @Override
    public OrderState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Отменен\" на \"Создан\"");
    }

    @Override
    public OrderState switchPaid() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Отменен\" на \"Оплачен\"");
    }

    @Override
    public OrderState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Отменен\" на \"Готов к выдаче\"");
    }

    @Override
    public OrderState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Отменен\" на \"Завершен\"");
    }

    @Override
    public OrderState switchCancelled() throws IllegalStateException{
        throw new IllegalStateException("Статус заказа и так \"Отменен\"");
    }
}
