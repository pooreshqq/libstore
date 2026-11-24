package kg.aktan.libstore.model.state;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class Pending implements State {

    @Override
    public State switchPending() throws IllegalStateException {
        throw new IllegalStateException("Не удалось сменить статус. Текущий статус и так \"Ожидает рассмотрения\"");
    }

    @Override
    public State switchApproved() {
        return new Approved();
    }

    @Override
    public State switchDenied() {
        return new Denied();
    }
}
