package kg.aktan.libstore.model.state;

public class Denied implements State{
    @Override
    public State switchPending() throws IllegalStateException {
        throw new IllegalStateException("Не удалось изменить статус. Нельзя сменить статус с \"Отклонена\" на \"Ожидает рассмотрения\"");
    }

    @Override
    public State switchApproved() throws IllegalStateException {
        throw new IllegalStateException("Не удалось изменить статус. Нельзя сменить статус с \"Отклонена\" на \"Одобрено\"");
    }

    @Override
    public State switchDenied() throws IllegalStateException{
        throw new IllegalStateException("Не удалось изменить статус. Текущий статус и так \"Отклонена\"");
    }
}
