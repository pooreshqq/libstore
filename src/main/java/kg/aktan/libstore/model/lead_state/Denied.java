package kg.aktan.libstore.model.lead_state;

public class Denied implements LeadState{
    @Override
    public String getCode() {
        return "DENIED";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отклонена магазином\" на \"Создана\"");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отклонена магазином\" на \"Одобрена, ждет оплату\"");
    }

    @Override
    public LeadState switchPrepaid() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отклонена магазином\" на \"Предоплата внесена\"");
    }

    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отклонена магазином\" на \"Ожидает поставки\"");
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отклонена магазином\" на \"Готова к выдаче\"");
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отклонена магазином\" на \"Выдана\"");
    }

    @Override
    public LeadState switchDenied() throws IllegalStateException {
        throw new IllegalStateException("Статус заявки и так \"Отклонена магазином\"");
    }

    @Override
    public LeadState switchCancelled() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Отклонена магазином\" на \"Отменена клиентом\"");
    }
}
