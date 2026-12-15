package kg.aktan.libstore.model.lead_state;

public class Completed implements LeadState{
    @Override
    public String getCode() {
        return "COMPLETED";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Выдана\" на \"Создана\"");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Выдана\" на \"Одобрена, ждет оплату\"");
    }

    @Override
    public LeadState switchPrepaid() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Выдана\" на \"Предоплата внесена\"");
    }

    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Выдана\" на \"Ожидает поставки\"");
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Выдана\" на \"Готова к выдаче\"");
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException {
        throw new IllegalStateException("Статус заявки и так \"Выдана\"");
    }

    @Override
    public LeadState switchDenied() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Выдана\" на \"Отклонена магазином\"");
    }

    @Override
    public LeadState switchCancelled() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Выдана\" на \"Отменена клиентом\"");
    }
}
