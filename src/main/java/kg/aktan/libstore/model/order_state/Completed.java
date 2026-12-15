package kg.aktan.libstore.model.order_state;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

public class Completed implements OrderState{
    @Override
    public String getCode() {
        return "COMPLETED";
    }

    @Override
    public OrderState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершен\" на \"Создан\"");
    }

    @Override
    public OrderState switchPaid() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершен\" на \"Оплачен\"");
    }

    @Override
    public OrderState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершен\" на \"Готов к выдаче\"");
    }

    @Override
    public OrderState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Статус заказа и так \"Завершен\"");
    }

    @Override
    public OrderState switchCancelled() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершен\" на \"Завершен\"");
    }
}
