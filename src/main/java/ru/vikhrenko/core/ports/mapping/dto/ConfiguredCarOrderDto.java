package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Objects;

public final class ConfiguredCarOrderDto {
    private long id;
    private final String status;
    private final ConfiguredCarDto carDto;
    private final UserDto clientId;
    private final UserDto managerId;

    public ConfiguredCarOrderDto(long id, String status, ConfiguredCarDto carDto, UserDto clientId, UserDto managerId) {
        this.id = id;
        this.status = status;
        this.carDto = carDto;
        this.clientId = clientId;
        this.managerId = managerId;
    }

    public long id() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String status() {
        return status;
    }

    public ConfiguredCarDto carDto() {
        return carDto;
    }

    public UserDto clientId() {
        return clientId;
    }

    public UserDto managerId() {
        return managerId;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ConfiguredCarOrderDto) obj;
        return this.id == that.id &&
                Objects.equals(this.status, that.status) &&
                Objects.equals(this.carDto, that.carDto) &&
                Objects.equals(this.clientId, that.clientId) &&
                Objects.equals(this.managerId, that.managerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, status, carDto, clientId, managerId);
    }

    @Override
    public String toString() {
        return "CarOrderDto[" +
                "id=" + id + ", " +
                "status=" + status + ", " +
                "carDto=" + carDto + ", " +
                "clientId=" + clientId + ", " +
                "managerId=" + managerId + ']';
    }
}
