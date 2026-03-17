package ru.vikhrenko;

import lombok.Getter;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.core.role.Role;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TestContent {
    @Getter
    private final List<CarDto> cars = new ArrayList<>();
    @Getter
    private final List<SparePartDto> spareParts = new ArrayList<>();
    @Getter
    private final List<UserDto> users = new ArrayList<>();

    public TestContent() {
        cars.add(new CarDto(
                UUID.randomUUID(),
                "PETROL",
                12,
                5,
                "SEDAN",
                "BACK",
                "MECHANIC",
                "RED",
                new ModelDto(UUID.randomUUID(), "a", "a"),
                5,
                true
        ));
        cars.add(new CarDto(
                UUID.randomUUID(),
                "ELECTRICITY",
                13,
                6,
                "UNIVERSAL",
                "FRONT",
                "AUTOMATIC",
                "ORANGE",
                new ModelDto(UUID.randomUUID(), "a", "b"),
                6,
                false
        ));
        cars.add(new CarDto(
                UUID.randomUUID(),
                "DIESEL",
                14,
                7,
                "COUPE",
                "FULL",
                "MECHANIC",
                "YELLOW",
                new ModelDto(UUID.randomUUID(), "b", "b"),
                7,
                true
        ));
        spareParts.add(new SparePartDto(
                UUID.randomUUID(),
                "INTERIOR",
                "a",
                1,
                List.of(new ModelDto(null, "a", "a"), new ModelDto(null, "a", "b"))
        ));
        spareParts.add(new SparePartDto(
                UUID.randomUUID(),
                "WHEELS",
                "b",
                -2,
                List.of(new ModelDto(null, "a", "a"), new ModelDto(null, "b", "b"))
        ));
        users.add(new UserDto(UUID.randomUUID(), "ADMIN"));
        users.add(new UserDto(UUID.randomUUID(), "WARE_HOUSE_ADMIN"));
        users.add(new UserDto(UUID.randomUUID(), "MANAGER"));
        users.add(new UserDto(UUID.randomUUID(), "CLIENT"));
    }

    public UUID getUUID(Role role) {
        return getUser(role).uuid();
    }

    public UserDto getUser(Role role) {
        return users.stream()
                .filter(userDto -> userDto.role().equals(role.name()))
                .findAny().get();
    }
}
