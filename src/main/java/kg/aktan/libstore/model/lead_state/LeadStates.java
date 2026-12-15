package kg.aktan.libstore.model.lead_state;

public final class LeadStates {
    private LeadStates(){

    }

    public static LeadState fromCode(String code){
        return switch (code){
            case "CREATED" -> new Created();
            case "APPROVED" -> new Approved();
            case "PREPAID" -> new Prepaid();
            case "AWAITING_STOCK" -> new AwaitingStock();
            case "READY_FOR_PICKUP" -> new ReadyForPickup();
            case "COMPLETED" -> new Completed();
            case "DENIED" -> new Denied();
            case "CANCELLED" -> new Cancelled();
            default -> throw new IllegalArgumentException("Неизвестный статус заявки");
        };
    }

}
