package kg.aktan.libstore.model.order_state;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

public class ReadyForPickup implements OrderState {
    @Override
    public String getCode() {
        return "READY_FOR_PICKUP";
    }

    @Override
    public OrderState switchCreated() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Готов к выдаче\" на \"Создан\"");
    }

    @Override
    public OrderState switchPaid() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Готов к выдаче\" на \"Оплачен\"");
    }

    @Override
    public OrderState switchReadyForPickup() throws IllegalStateException {
        throw new IllegalStateException("Статус заказа и так \"Готов к выдаче\"");
    }

    @Override
    public OrderState switchCompleted() {
        return new Completed();
    }

    @Override
    public OrderState switchCancelled() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заказа с \"Готов к выдаче\" на \"Отменен\"");
    }
}
