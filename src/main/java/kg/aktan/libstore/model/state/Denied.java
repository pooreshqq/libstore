package kg.aktan.libstore.model.state;

//готово
public class Denied implements State{
    @Override
    public State switchAwaitingStock() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Ожидает поставки\"");
    }

    @Override
    public State switchCompleted() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Завершена\"");
    }

    @Override
    public State switchDenied() throws IllegalStateException{
        throw new IllegalStateException("Статус заявки и так \"Отклонена\"");
    }

    @Override
    public State switchApproved() {
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Одобрена\"");
    }

    @Override
    public State switchReadyForPickup() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Готова к выдаче\"");
    }

    @Override
    public State switchCreated() throws IllegalStateException{
        throw new IllegalStateException("Нельзя поменять статус заявки с \"Отклонена\" на \"Создана\"");
    }
}
