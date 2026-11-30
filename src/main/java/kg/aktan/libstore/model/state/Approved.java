package kg.aktan.libstore.model.state;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Approved implements State {
    @Override
    public State switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException();
    }

    @Override
    public State switchCompleted() {
        return new Completed();
    }

    @Override
    public State switchDenied() {
        return new Denied();
    }

    @Override
    public State switchApproved() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Одобрена\"");
    }

    @Override
    public State switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException();
    }

    @Override
    public State switchCreated() throws IllegalStateException{
        throw new IllegalStateException();
    }
}
