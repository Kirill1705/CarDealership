package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.dto.SparePartDto;
import ru.vikhrenko.exception.EntityNotFoundException;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
public class AdminServiceImpl implements AdminService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;
    private final BuildOrderRepository buildOrderRepository;

    @Override
    public void deleteCar(ModelDto model) {
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (cars.isEmpty()) {
            throw new EntityNotFoundException(ModelDto.class);
        }
        cars.forEach(carRepository::delete);
    }

    @Override
    public void deleteSparePart(UUID uuid) {
        Optional<SparePartDto> spareParts = sparePartRepository.find(uuid);
        if (spareParts.isEmpty()) {
            throw new EntityNotFoundException(ru.vikhrenko.dto.SparePartDto.class);
        }
        sparePartRepository.deleteSparePart(spareParts.get());
    }

    @Override
    public void deleteBuildOrder(UUID uuid) {
        Optional<BuildOrderDto> orderDto = buildOrderRepository.find(uuid);
        if (orderDto.isEmpty()) {
            throw new EntityNotFoundException(BuildOrderDto.class);
        }
        buildOrderRepository.delete(orderDto.get());
    }
}
