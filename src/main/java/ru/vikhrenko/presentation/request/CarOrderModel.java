package ru.vikhrenko.presentation.request;

import ru.vikhrenko.core.ports.mapping.dto.UserDto;

import java.util.List;
import java.util.UUID;

public record CarOrderModel(UUID uuid, UserDto client, UserDto manager, UUID carId, List<SparePartModel> components, int price, String status) {
}
