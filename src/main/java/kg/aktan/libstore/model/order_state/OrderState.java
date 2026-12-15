package kg.aktan.libstore.model.order_state;


public interface OrderState {
    public String getCode();

    public OrderState switchCreated();

    public OrderState switchPaid();

    public OrderState switchReadyForPickup();

    public OrderState switchCompleted();

    public OrderState switchCancelled();

}
