package kg.aktan.libstore.model.lead_state;

//готово
public class Created implements LeadState {
    @Override
    public LeadState switchAwaitingStock() {
        //тут явно должна быть проверка того, есть ли книга в наличии или нет
        return new AwaitingStock();
    }

    @Override
    public LeadState switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Создана\" на \"Завершена\"");
    }

    @Override
    public LeadState switchDenied() {
        return new Denied();
    }

    @Override
    public LeadState switchApproved() {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Создана\" на \"Одобрена\"");
    }

    @Override
    public LeadState switchReadyForPickup() {
        //тут явно должна быть проверка того, есть ли книга в наличии или нет
        return new ReadyForPickup();
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Статус у заявки и так \"Создана\"");
    }
}
