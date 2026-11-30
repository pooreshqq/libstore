package kg.aktan.libstore.model.state;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ReadyForPickup implements State{
    @Override
    public State switchAwaitingStock() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Ожидает поступления\"");
    }

    @Override
    public State switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Завершена\"");
    }

    @Override
    public State switchDenied() {
        return new Denied();
    }

    @Override
    public State switchApproved(){
        return new Approved();
    }

    @Override
    public State switchReadyForPickup() throws IllegalStateException {
        throw new IllegalStateException("Статус заявки и так \"Готова к выдаче\"");
    }

    @Override
    public State switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Создана\"");
    }
}
