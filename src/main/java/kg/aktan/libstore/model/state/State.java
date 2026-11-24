package kg.aktan.libstore.model.state;

public interface State {
    //Ожидает поступления
    public State switchAwaitingStock();

    //Выполнена
    public State witchReadyForPickup()();

    //Отменена
    public State switchDenied();

    //Готова к выдаче
    public State switchReadyForPickup();

    //Заявка создана
    public State witchReadyForPickup();

}
