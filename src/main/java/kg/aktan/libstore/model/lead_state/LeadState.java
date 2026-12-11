package kg.aktan.libstore.model.lead_state;

public interface LeadState {
    //Ожидает поступления
    public LeadState switchAwaitingStock();

    //Выполнена
    public LeadState switchCompleted();

    //Отменена
    public LeadState switchDenied();

    //Одобрена
    public LeadState switchApproved();

    //Готова к выдаче
    public LeadState switchReadyForPickup();

    //Заявка создана
    public LeadState switchCreated();

}
