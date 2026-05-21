package ru.vikhrenko.infrastructure.grpc;

import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;
import ru.vikhrenko.core.exception.StorageServiceUnavailableException;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.grpc.Car;
import ru.vikhrenko.grpc.CarRequest;
import ru.vikhrenko.grpc.CarServiceGrpc;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class CarRepositoryImpl implements CarRepository {
    @GrpcClient("storage-service")
    private CarServiceGrpc.CarServiceBlockingStub blockingStub;

    @Override
    public List<CarDto> getAllCars() {
        try {
            log.info("calling storage service by grpc");
            CarRequest request = CarRequest.newBuilder().build();
            return blockingStub.allCars(request).getCarsList().stream()
                    .map(this::toDto)
                    .toList();
        }
        catch (StatusRuntimeException e) {
            throw new StorageServiceUnavailableException();
        }
    }

    private CarDto toDto(Car car) {
        return new CarDto(
                UUID.fromString(car.getId()),
                car.getEngineType(),
                car.getEngineVolume(),
                car.getPower(),
                car.getBodyType(),
                car.getDriveType(),
                car.getTransmissionType(),
                car.getColor(),
                new ModelDto(
                        null,
                        car.getFirmName(),
                        car.getModelName()
                ),
                car.getPrice(),
                car.getTestDriveEnabled()
        );
    }
}
