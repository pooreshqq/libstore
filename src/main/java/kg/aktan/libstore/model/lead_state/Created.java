package kg.aktan.libstore.model.lead_state;

public class Created implements LeadState{
    @Override
    public String getCode() {
        return "CREATED";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Создана\"");
    }

    @Override
    public LeadState switchApproved() {
        return new Approved();
    }

    @Override
    public LeadState switchPrepaid() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус с \"Создана\" на \"Предоплата внесена\"");

    }

    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус с \"Создана\" на \"Ожидает поставки\"");

    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус с \"Создана\" на \"Готова к выдаче\"");

    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException {
        throw new IllegalStateException("Нельзя сменить статус с \"Создана\" на \"Выдана\"");

    }

    @Override
    public LeadState switchDenied(){
        return new Denied();
    }

    @Override
    public LeadState switchCancelled() {
        return new Cancelled();
    }
}



