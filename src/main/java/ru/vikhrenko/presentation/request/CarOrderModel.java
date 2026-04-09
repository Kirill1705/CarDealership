package ru.vikhrenko.presentation.request;

import java.util.List;
import java.util.UUID;

public record CarOrderModel(UUID uuid, UUID client, UUID carId, List<SparePartModel> components, int price, String status) {
}
