package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Objects;

public final class TestDriveDto {
    private long id;
    private final UserDto clientId;
    private final String date;
    private final CarDto carDto;

    public TestDriveDto(long id, UserDto clientId, String date, CarDto carDto) {
        this.id = id;
        this.clientId = clientId;
        this.date = date;
        this.carDto = carDto;
    }

    public long id() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public UserDto clientId() {
        return clientId;
    }

    public String date() {
        return date;
    }

    public CarDto carDto() {
        return carDto;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (TestDriveDto) obj;
        return this.id == that.id &&
                Objects.equals(this.clientId, that.clientId) &&
                Objects.equals(this.date, that.date) &&
                Objects.equals(this.carDto, that.carDto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, clientId, date, carDto);
    }

    @Override
    public String toString() {
        return "TestDriveDto[" +
                "id=" + id + ", " +
                "clientId=" + clientId + ", " +
                "date=" + date + ", " +
                "carDto=" + carDto + ']';
    }

}
