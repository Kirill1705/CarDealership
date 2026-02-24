package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.SparePartMapper;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.query.SparePartQuery;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.core.ports.output.repository.ManagerRepository;
import ru.vikhrenko.core.ports.output.repository.SparePartRepository;
import ru.vikhrenko.core.spareparts.SparePart;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class WareHouseAdminServiceImpl implements WareHouseAdminService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;

    public WareHouseAdminServiceImpl(CarRepository carRepository, SparePartRepository sparePartRepository) {
        this.carRepository = carRepository;
        this.sparePartRepository = sparePartRepository;
    }

    @Override
    public void addCar(CarDto car) {
        Car domain = CarMapper.fromDto(car);
        carRepository.add(CarMapper.toDto(domain));
    }

    @Override
    public void addSparePart(SparePartDto sparePart) {
        SparePart domain = SparePartMapper.fromDto(sparePart);
        sparePartRepository.addSparePart(SparePartMapper.toDto(domain));
    }

    @Override
    public Collection<SparePartDto> showSpareParts() {
        return sparePartRepository.find(SparePartQuery.builder().build());
    }

    @Override
    public Optional<SparePartDto> showSparePart(String name) {
        return sparePartRepository.find(SparePartQuery.builder().names(List.of(name)).build()).stream().findAny();
    }

    @Override
    public void editSparePart(String name, SparePartDto info) {
        if (!sparePartRepository.deleteSparePart(SparePartQuery.builder().names(List.of(name)).build())) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
        addSparePart(info);
    }

    @Override
    public void editCarInfo(ModelDto model, CarDto info) {
        if (!carRepository.delete(CarQuery.builder().models(List.of(model)).build())) {
            throw new EntityNotFoundException(ModelDto.class);
        }
        addCar(info);
    }
}
