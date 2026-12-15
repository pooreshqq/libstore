package kg.aktan.libstore.model.lead_state;

public class Approved implements LeadState{
    @Override
    public String getCode() {
        return "APPROVED";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Одобрена, ждет оплату\" на \"Создана\"");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Одобрена, ждет оплату\"");

    }

    @Override
    public LeadState switchPrepaid(){
        return new Prepaid();
    }

    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Одобрена, ждет оплату\" на \"Ожидает поставки\"");

    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Одобрена, ждет оплату\" на \"Готова к выдаче\"");

    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус заявки с \"Одобрена, ждет оплату\" на \"Выдана\"");
    }

    @Override
    public LeadState switchDenied(){
        return new Denied();
    }

    @Override
    public LeadState switchCancelled(){
        return new Cancelled();
    }
}
