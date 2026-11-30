package kg.aktan.libstore.model.state;

//готово
public class Created implements State{
    @Override
    public State switchAwaitingStock() {
        //тут явно должна быть проверка того, есть ли книга в наличии или нет
        return new AwaitingStock();
    }

    @Override
    public State switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Создана\" на \"Завершена\"");
    }

    @Override
    public State switchDenied() {
        return new Denied();
    }

    @Override
    public State switchApproved() {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Создана\" на \"Одобрена\"");
    }

    @Override
    public State switchReadyForPickup() {
        //тут явно должна быть проверка того, есть ли книга в наличии или нет
        return new ReadyForPickup();
    }

    @Override
    public State switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Статус у заявки и так \"Создана\"");
    }
}
