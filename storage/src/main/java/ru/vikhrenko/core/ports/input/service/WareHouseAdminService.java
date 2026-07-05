package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.BuildOrderMapper;
import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.dto.SparePartDto;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WareHouseAdminService {
    CarDto addCar(CarDto car);

    SparePartDto addSparePart(SparePartDto sparePart);

    Collection<SparePartDto> showSpareParts();

    Optional<SparePartDto> showSparePart(UUID uuid);

    SparePartDto editSparePart(UUID uuid, SparePartDto info);

    CarDto editCarInfo(ModelDto model, CarDto info);

    Optional<BuildOrderDto> findBuildOrder(UUID uuid);

    Collection<BuildOrderDto> findAllBuildOrders();

    BuildOrderDto addBuildOrder(UUID orderId, UUID carId, List<UUID> components);

    BuildOrderDto tryApprove(UUID uuid);
}
