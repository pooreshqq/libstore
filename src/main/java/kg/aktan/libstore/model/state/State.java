package kg.aktan.libstore.model.state;

public interface State {
    //Ожидает поступления
    public State switchAwaitingStock();

    //Выполнена
    public State switchCompleted();

    //Отменена
    public State switchDenied();

    //Одобрена
    public State switchApproved();

    //Готова к выдаче
    public State switchReadyForPickup();

    //Заявка создана
    public State switchCreated();

}
