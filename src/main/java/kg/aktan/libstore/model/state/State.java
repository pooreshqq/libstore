package kg.aktan.libstore.model.state;

public interface State {
    //Ожидает рассмотрения
    public State switchPending();

    //Одобрена
    public State switchApproved();

    //Отклонена
    public State switchDenied();

}
