package kg.aktan.libstore.model.order_state;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

public class Created implements OrderState {
    @Override
    public String getCode() {
        return "CREATED";
    }

    @Override
    public OrderState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Статус заказа и так \"Создан\"");
    }

    @Override
    public OrderState switchPaid() {
        return new Paid();
    }

    @Override
    public OrderState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Создан\" на \"Готов к выдаче\"");
    }

    @Override
    public OrderState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Создан\" на \"Завершен\"");
    }

    @Override
    public OrderState switchCancelled(){
        return new Cancelled();
    }
}
