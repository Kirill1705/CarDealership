package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;

import java.util.Collection;
import java.util.Optional;

public interface WareHouseAdminService extends UserService {
    CarDto addCar(CarDto car);
    SparePartDto addSparePart(SparePartDto sparePart);
    Collection<SparePartDto> showSpareParts();
    Optional<SparePartDto> showSparePart(String name);
    SparePartDto editSparePart(String name, SparePartDto info);
    CarDto editCarInfo(ModelDto model, CarDto info);
}
