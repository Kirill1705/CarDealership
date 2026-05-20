package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.order.BuildOrder;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.mapping.BuildOrderMapper;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.ModelMapper;
import ru.vikhrenko.core.ports.mapping.SparePartMapper;
import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;
import ru.vikhrenko.core.ports.output.EventPublisher;
import ru.vikhrenko.core.ports.output.repository.BuildOrderRepository;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.core.ports.output.repository.ModelRepository;
import ru.vikhrenko.core.ports.output.repository.SparePartRepository;
import ru.vikhrenko.core.spareparts.SparePart;
import ru.vikhrenko.event.OrderApproved;
import ru.vikhrenko.event.OrderRejected;
import ru.vikhrenko.exception.EntityNotFoundException;

import java.util.*;

@AllArgsConstructor
public class WareHouseAdminServiceImpl implements WareHouseAdminService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;
    private final ModelRepository modelRepository;
    private final BuildOrderRepository buildOrderRepository;
    private final EventPublisher eventPublisher;

    @Override
    public CarDto addCar(CarDto car) {
        Optional<ModelDto> modelDtoOpt = modelRepository.find(car.model());
        ModelDto model = modelDtoOpt.orElseGet(() -> modelRepository.add(car.model()));
        Car domain = CarMapper.fromDto(car);
        domain.setModel(ModelMapper.fromDto(model));
        return carRepository.add(CarMapper.toDto(domain));
    }

    @Override
    public SparePartDto addSparePart(SparePartDto sparePart) {
        List<ModelDto> models = new ArrayList<>();
        for (ModelDto modelDto : sparePart.models()) {
            Optional<ModelDto> modelDtoOpt = modelRepository.find(modelDto);
            models.add(modelDtoOpt.orElseGet(() -> modelRepository.add(modelDto)));
        }
        SparePart domain = SparePartMapper.fromDto(sparePart, models);
        return sparePartRepository.addSparePart(SparePartMapper.toDto(domain));
    }

    @Override
    public Collection<SparePartDto> showSpareParts() {
        return sparePartRepository.findAll();
    }

    @Override
    public Optional<SparePartDto> showSparePart(UUID uuid) {
        return sparePartRepository.find(uuid);
    }

    @Override
    public SparePartDto editSparePart(UUID uuid, SparePartDto info) {
        Optional<SparePartDto> sparePartDto = showSparePart(uuid);
        if (sparePartDto.isEmpty()) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
        SparePart sparePart = SparePartMapper.fromDto(info);
        sparePart.setUuid(sparePartDto.get().uuid());
        return sparePartRepository.addSparePart(SparePartMapper.toDto(sparePart));
    }

    @Override
    public CarDto editCarInfo(ModelDto model, CarDto info) {
        Optional<CarDto> carDto = carRepository.find(CarQuery.builder().models(List.of(model)).build()).stream().findAny();
        if (carDto.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car car = CarMapper.fromDto(info);
        car.setUuid(carDto.get().uuid());
        return carRepository.add(CarMapper.toDto(car));
    }

    @Override
    public Optional<BuildOrderDto> findBuildOrder(UUID uuid) {
        return buildOrderRepository.find(uuid);
    }

    @Override
    public Collection<BuildOrderDto> findAllBuildOrders() {
        return buildOrderRepository.findAll();
    }

    @Override
    public BuildOrderDto addBuildOrder(UUID orderId, UUID carId, List<UUID> components) {
        BuildOrder order = new BuildOrder(orderId, carId, components);
        BuildOrderDto dto = BuildOrderMapper.toDto(order);
        return buildOrderRepository.add(dto);
    }

    @Override
    public BuildOrderDto tryApprove(UUID uuid) {
        Optional<BuildOrderDto> dto = findBuildOrder(uuid);
        if (dto.isEmpty()) {
            throw new EntityNotFoundException(BuildOrderDto.class);
        }
        BuildOrder buildOrder = BuildOrderMapper.fromDto(dto.get());
        String cause = checkComponents(buildOrder);
        if (cause != null) {
            reject(buildOrder, cause);
        }
        else {
            approve(buildOrder);
        }
        return buildOrderRepository.add(BuildOrderMapper.toDto(buildOrder));
    }

    private String checkComponents(BuildOrder order) {
        if (carRepository.find(CarQuery.builder().uuids(List.of(order.getCarId())).build()).isEmpty()) {
            return "Car not found";
        }
        for (UUID uuid: order.getComponents()) {
            if (sparePartRepository.find(uuid).isEmpty()) {
                return "Sparepart not found";
            }
        }
        return null;
    }

    private void reject(BuildOrder buildOrder, String cause) {
        buildOrder.reject();
        eventPublisher.publishRejected(new OrderRejected(buildOrder.getSourceOrderId(), UUID.randomUUID().toString(), cause));
    }

    private void approve(BuildOrder buildOrder) {
        buildOrder.approve();
        eventPublisher.publishApproved(new OrderApproved(buildOrder.getSourceOrderId(), UUID.randomUUID().toString()));
    }
}
