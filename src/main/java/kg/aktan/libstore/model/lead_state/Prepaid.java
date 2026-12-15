package kg.aktan.libstore.model.lead_state;

public class Prepaid implements LeadState{
    @Override
    public String getCode() {
        return "PREPAID";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус с \"Предоплата внесена\" на \"Создана\" ");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус с \"Предоплата внесена\" на \"Одобрена, ждет оплату\" ");
    }

    @Override
    public LeadState switchPrepaid() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Предоплата внесена\" ");
    }

    @Override
    public LeadState switchAwaitingStock(){
        return new AwaitingStock();
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус с \"Предоплата внесена\" на \"Готова к выдаче\" ");
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус с \"Предоплата внесена\" на \"Выдана\" ");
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
