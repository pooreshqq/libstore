package kg.aktan.libstore.model.lead_state;

public class Cancelled implements LeadState{
    @Override
    public String getCode() {
        return "CANCELLED";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отменена клиентом\" на \"Создана\"");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отменена клиентом\" на \"Одобрена, ждет оплату\"");
    }

    @Override
    public LeadState switchPrepaid() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отменена клиентом\" на \"Предоплата внесена\"");
    }

    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отменена клиентом\" на \"Ожидает поставки\"");
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отменена клиентом\" на \"Готова к выдаче\"");
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отменена клиентом\" на \"Выдана\"");
    }

    @Override
    public LeadState switchDenied() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отменена клиентом\" на \"Отклонена магазином\"");
    }

    @Override
    public LeadState switchCancelled() throws IllegalStateException {
        throw new IllegalStateException("Статус заявки и так \"Отменена клиентом\"");
    }
}
