package kg.aktan.libstore.model.state;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AwaitingStock implements State {
    @Override
    public State switchAwaitingStock() throws IllegalStateException {
        throw new IllegalStateException("Статус заявки и так \"Ожидает поступления\"");

    }

    @Override
    public State switchCompleted() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Ожидает поступления\" на \"Завершена\"");
    }

    @Override
    public State switchDenied() {
        return new Denied();
    }

    @Override
    public State switchApproved() {
        return new Approved();
    }

    @Override
    public State switchReadyForPickup() {
        return new ReadyForPickup();
    }

    @Override
    public State switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Ожидает поступления\" на \"Создана\"");
    }
}
