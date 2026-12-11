package kg.aktan.libstore.model.lead_state;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Approved implements LeadState {
    @Override
    public LeadState switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException();
    }

    @Override
    public LeadState switchCompleted() {
        return new Completed();
    }

    @Override
    public LeadState switchDenied() {
        return new Denied();
    }

    @Override
    public LeadState switchApproved() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Одобрена\"");
    }

    @Override
    public LeadState switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException();
    }

    @Override
    public LeadState switchCreated() throws IllegalStateException{
        throw new IllegalStateException();
    }
}
