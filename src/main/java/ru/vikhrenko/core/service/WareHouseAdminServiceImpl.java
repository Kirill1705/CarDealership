package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.ModelMapper;
import ru.vikhrenko.core.ports.mapping.SparePartMapper;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.core.ports.output.repository.ModelRepository;
import ru.vikhrenko.core.ports.output.repository.SparePartRepository;
import ru.vikhrenko.core.ports.output.repository.UserRepository;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.spareparts.SparePart;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class WareHouseAdminServiceImpl extends AbstractUserService implements WareHouseAdminService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;
    private final ModelRepository modelRepository;

    public WareHouseAdminServiceImpl(CarRepository carRepository, SparePartRepository sparePartRepository, UserRepository userRepository, ModelRepository modelRepository) {
        super(userRepository, Role.WARE_HOUSE_ADMIN);
        this.carRepository = carRepository;
        this.sparePartRepository = sparePartRepository;
        this.modelRepository = modelRepository;
    }

    @Override
    public CarDto addCar(CarDto car) {
        checkUser();
        Optional<ModelDto> modelDtoOpt = modelRepository.find(car.model());
        ModelDto model = modelDtoOpt.orElseGet(() -> modelRepository.add(car.model()));
        Car domain = CarMapper.fromDto(car);
        domain.setModel(ModelMapper.fromDto(model));
        return carRepository.add(CarMapper.toDto(domain));
    }

    @Override
    public SparePartDto addSparePart(SparePartDto sparePart) {
        checkUser();
        List<ModelDto> models = new ArrayList<>();
        for (ModelDto modelDto: sparePart.models()) {
            Optional<ModelDto> modelDtoOpt = modelRepository.find(modelDto);
            models.add(modelDtoOpt.orElseGet(() -> modelRepository.add(modelDto)));
        }
        SparePart domain = SparePartMapper.fromDto(sparePart, models);
        return sparePartRepository.addSparePart(SparePartMapper.toDto(domain));
    }

    @Override
    public Collection<SparePartDto> showSpareParts() {
        checkUser();
        return sparePartRepository.findAll();
    }

    @Override
    public Optional<SparePartDto> showSparePart(String name) {
        checkUser();
        Collection<SparePartDto> spareParts = sparePartRepository.find(List.of(name));
        return spareParts.stream().findAny();
    }

    @Override
    public SparePartDto editSparePart(String name, SparePartDto info) {
        checkUser();
        Optional<SparePartDto> sparePartDto = showSparePart(name);
        if (sparePartDto.isEmpty()) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
        SparePart sparePart = SparePartMapper.fromDto(info);
        sparePart.setUuid(sparePartDto.get().uuid());
        return sparePartRepository.addSparePart(SparePartMapper.toDto(sparePart));
    }

    @Override
    public CarDto editCarInfo(ModelDto model, CarDto info) {
        checkUser();
        Optional<CarDto> carDto = carRepository.find(CarQuery.builder().models(List.of(model)).build()).stream().findAny();
        if (carDto.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car car = CarMapper.fromDto(info);
        car.setUuid(carDto.get().uuid());
        return carRepository.add(CarMapper.toDto(car));
    }
}
