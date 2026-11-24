package kg.aktan.libstore.model.state;

public class Approved implements State{
    @Override
    public State switchPending() throws IllegalStateException {
        throw new IllegalStateException("Не удалось изменить статус. Нельзя сменить статус с \"Одобрена\" на \"Ожидает рассмотрения\"");
    }

    @Override
    public State switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Не удалось изменить статус. Текущий статус и так \"Одобрена\"");
    }

    @Override
    public State switchDenied() throws IllegalStateException {
        throw new IllegalStateException("Не удалось изменить статус. Нельзя сменить статус с \"Одобрена\" на \"Отклонена\"");
    }
}
