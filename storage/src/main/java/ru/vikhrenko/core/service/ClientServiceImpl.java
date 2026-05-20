package ru.vikhrenko.core.service;

import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.SparePartMapper;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.spareparts.SparePart;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.exception.EntityNotFoundException;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class ClientServiceImpl implements ClientService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;

    public ClientServiceImpl(CarRepository carRepository, SparePartRepository sparePartRepository) {
        this.carRepository = carRepository;
        this.sparePartRepository = sparePartRepository;
    }

    @Override
    public CarDto getById(UUID uuid) {
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().uuids(List.of(uuid)).build());
        if (cars.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        return cars.stream().findAny().get();
    }

    @Override
    public Collection<CarDto> allCars() {
        return carRepository.find(CarQuery.builder().build());
    }

    @Override
    public Collection<CarDto> filter(CarQuery filters) {
        return carRepository.find(filters);
    }

    private Collection<SparePart> validateComponents(Collection<UUID> components) {
        Collection<ru.vikhrenko.dto.SparePartDto> dtoComponents = sparePartRepository.find(components);
        if (dtoComponents.size() != components.size()) {
            throw new EntityNotFoundException(ru.vikhrenko.dto.SparePartDto.class);
        }
        return dtoComponents.stream()
                .map(SparePartMapper::fromDto)
                .toList();
    }
}
