package ru.vikhrenko.infrastructure.grpc;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.grpc.Car;
import ru.vikhrenko.grpc.CarRequest;
import ru.vikhrenko.grpc.CarResponse;
import ru.vikhrenko.grpc.CarServiceGrpc;

@GrpcService
@RequiredArgsConstructor
@Slf4j
public class GrpcCarService extends CarServiceGrpc.CarServiceImplBase {
    private final ClientService clientService;

    @Override
    public void allCars(CarRequest request, StreamObserver<CarResponse> responseObserver) {
        try {
            log.info("Accepting order service car request by grpc");
            CarResponse response = CarResponse.newBuilder()
                    .addAllCars(clientService.allCars().stream().map(this::fromDto).toList())
                    .build();
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }
        catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    private Car fromDto(CarDto carDto) {
        return Car.newBuilder()
                .setBodyType(carDto.bodyType())
                .setColor(carDto.color())
                .setDriveType(carDto.driveType())
                .setEngineVolume(carDto.engineVolume())
                .setFirmName(carDto.model().firmName())
                .setModelName(carDto.model().modelName())
                .setId(carDto.uuid().toString())
                .setPower(carDto.power())
                .setPrice(carDto.price())
                .setTestDriveEnabled(carDto.testDrive())
                .setTransmissionType(carDto.transmissionType())
                .setEngineType(carDto.engineType())
                .build();
    }
}
