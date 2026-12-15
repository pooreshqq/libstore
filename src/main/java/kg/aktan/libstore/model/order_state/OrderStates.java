package kg.aktan.libstore.model.order_state;

public final class OrderStates {
    private OrderStates(){

    }

    public static OrderState fromCode(String code){
        return switch (code){
            case "CREATED"-> new Created();
            case "PAID" -> new Paid();
            case "READY_FOR_PICKUP" -> new ReadyForPickup();
            case "COMPLETED" -> new Completed();
            case "CANCELLED" -> new Cancelled();
            default -> throw new IllegalArgumentException("Неизвестный статус заказа");
        };
    }
}
