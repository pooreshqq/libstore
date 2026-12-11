package kg.aktan.libstore.model.lead_state;

//готово
public class Denied implements LeadState {
    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Ожидает поставки\"");
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Завершена\"");
    }

    @Override
    public LeadState switchDenied() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Отклонена\"");
    }

    @Override
    public LeadState switchApproved() {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Одобрена\"");
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Готова к выдаче\"");
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Создана\"");
    }
}
