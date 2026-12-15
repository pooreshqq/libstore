package kg.aktan.libstore.model.lead_state;

public class ReadyForPickup implements LeadState{
    @Override
    public String getCode() {
        return "READY_FOR_PICKUP";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Создана\"");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Одобрена, ждет оплату\"");
    }

    @Override
    public LeadState switchPrepaid() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Предоплата внесена\"");
    }

    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Ожидает поставки\"");
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Готова к выдаче\"");
    }

    @Override
    public LeadState switchCompleted() {
        return new Completed();
    }

    @Override
    public LeadState switchDenied() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Отклонена магазином\"");
    }

    @Override
    public LeadState switchCancelled() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Готова к выдаче\" на \"Отменена клиентом\"");
    }
}
