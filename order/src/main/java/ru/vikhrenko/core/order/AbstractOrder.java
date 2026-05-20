package ru.vikhrenko.core.order;

import ru.vikhrenko.core.exception.IncorrectUpdateOrderStatusException;

public abstract class AbstractOrder implements Order {
    private Status status = Status.ISSUED;

    public AbstractOrder(Status status) {
        if (status != null) {
            this.status = status;
        }
    }

    @Override
    public void cancel() {
        switch (status) {
            case ISSUED, APPROVED, PAY_PENDING -> status = Status.CANCELED;
            default -> throw new IncorrectUpdateOrderStatusException();
        }
    }

    @Override
    public void approve() {
        switch (status) {
            case ISSUED -> status = Status.APPROVED;
            default -> throw new IncorrectUpdateOrderStatusException();
        }
    }

    @Override
    public void nextStatus() {
        switch (status) {
            case ISSUED -> status = Status.APPROVED;
            case APPROVED -> status = Status.PAY_PENDING;
            case PAY_PENDING -> status = Status.PAYED;
            case PAYED -> status = Status.CAR_PREPARED;
            case CAR_PREPARED -> status = Status.FINISHED;
            default -> throw new IncorrectUpdateOrderStatusException();
        }
    }

    @Override
    public void pay() {
        switch (status) {
            case PAY_PENDING -> status = Status.PAYED;
            default -> throw new IncorrectUpdateOrderStatusException();
        }
    }

    @Override
    public void finish() {
        switch (status) {
            case CAR_PREPARED -> status = Status.FINISHED;
            default -> throw new IncorrectUpdateOrderStatusException();
        }
    }

    @Override
    public Status getStatus() {
        return status;
    }

    @Override
    public void setStatus(Status status) {
        this.status = status;
    }
}
