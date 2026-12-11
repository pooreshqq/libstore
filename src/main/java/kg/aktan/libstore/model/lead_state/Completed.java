package kg.aktan.libstore.model.lead_state;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Completed implements LeadState {
    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Ожидает поступления");
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Статус у заявки и так \"Завершена\"");
    }

    @Override
    public LeadState switchDenied() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Отклонена\"");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Одобрена\"");
    }


    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Готова к выдаче\"");
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Завершена\" на \"Создана\"");
    }
}
