package kg.aktan.libstore.model.state;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Completed implements State {
    @Override
    public State switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Ожидает поступления");
    }

    @Override
    public State switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Статус у заявки и так \"Завершена\"");
    }

    @Override
    public State switchDenied() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Отклонена\"");
    }

    @Override
    public State switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Одобрена\"");
    }


    @Override
    public State switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Готова к выдаче\"");
    }

    @Override
    public State switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Создана\"");
    }
}
