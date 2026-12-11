package kg.aktan.libstore.model.lead_state;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ReadyForPickup implements LeadState {
    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Ожидает поступления\"");
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Завершена\"");
    }

    @Override
    public LeadState switchDenied() {
        return new Denied();
    }

    @Override
    public LeadState switchApproved(){
        return new Approved();
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException {
        throw new IllegalStateException("Статус заявки и так \"Готова к выдаче\"");
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Создана\"");
    }
}
