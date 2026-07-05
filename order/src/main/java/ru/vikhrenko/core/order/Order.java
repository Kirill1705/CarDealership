package ru.vikhrenko.core.order;

public interface Order {
    void cancel();

    void approve();

    void nextStatus();

    void pay();

    void finish();

    Status getStatus();

    void setStatus(Status status);
}
