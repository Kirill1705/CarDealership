package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;

import java.util.Collection;
import java.util.Optional;

public interface WareHouseAdminService extends UserService {
    void addCar(CarDto car);
    void addSparePart(SparePartDto sparePart);
    Collection<SparePartDto> showSpareParts();
    Optional<SparePartDto> showSparePart(String name);
    void editSparePart(String name, SparePartDto info);
    void editCarInfo(ModelDto model, CarDto info);
}
