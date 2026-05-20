package ru.vikhrenko.core.exception;

import lombok.Getter;

import java.util.UUID;

public class InsecureOrderOperation extends SecurityException {
    @Getter
    private final UUID owner;
    @Getter
    private final UUID client;

    public InsecureOrderOperation(UUID owner, UUID client) {
        super("User " + client + "tried to do operation order with owner " + owner);
        this.owner = owner;
        this.client = client;
    }
}
