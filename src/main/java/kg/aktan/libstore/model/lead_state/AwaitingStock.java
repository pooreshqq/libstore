package kg.aktan.libstore.model.lead_state;

public class AwaitingStock implements LeadState {
    @Override
    public String getCode() {
        return "AWAITING_STOCK";
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус с \"Ожидает поставки\" на \"Создана\"");
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус с \"Ожидает поставки\" на \"Одобрена, ждет оплату\"");

    }

    @Override
    public LeadState switchPrepaid() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус с \"Ожидает поставки\" на \"Предоплата внесена\"");

    }

    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Ожидает поставки\"");

    }

    @Override
    public LeadState switchReadyForPickup() {
        return new ReadyForPickup();
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя сменить статус с \"Ожидает поставки\" на \"Выдана\"");

    }

    @Override
    public LeadState switchDenied() {
        return new Denied();
    }

    @Override
    public LeadState switchCancelled() {
        return new Cancelled();
    }
}
