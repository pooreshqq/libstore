package kg.aktan.libstore.model.lead_state;

public interface LeadState {
    public String getCode();

    public LeadState switchCreated();

    public LeadState switchApproved();

    public LeadState switchPrepaid();

    public LeadState switchAwaitingStock();

    public LeadState switchReadyForPickup();

    public LeadState switchCompleted();

    public LeadState switchDenied();

    public LeadState switchCancelled();
}
