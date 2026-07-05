package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vikhrenko.core.ports.input.service.CarService;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.presentation.annotations.IsUser;

import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api/client")
@Tag(name = "Client service")
@AllArgsConstructor
public class ClientController {
    private final ClientService service;
    private final CarService carService;

    public record IssueCarOrderRequest(UUID car) {
    }

    @PostMapping("/order/car/issue")
    @Operation(summary = "Issue new car order")
    @IsUser
    public ResponseEntity<CarOrderDto> issueCarOrder(@RequestBody IssueCarOrderRequest request) {
        return ResponseEntity.ok(service.issueCarOrder(request.car));
    }

    public record IssueConfiguredCarOrderRequest(UUID car, List<UUID> components) {
    }

    @PostMapping("/order/car/configured/issue")
    @Operation(summary = "Issue new configured car order")
    @IsUser
    public ResponseEntity<ConfiguredCarOrderDto> issueConfiguredCarOrder(@RequestBody IssueConfiguredCarOrderRequest request) {
        return ResponseEntity.ok(service.issueConfiguredCarOrder(request.car, request.components));
    }

    public record IssueTestDriveOrderRequest(UUID car, Instant date) {
    }

    @PostMapping("/order/test-drive/issue")
    @Operation(summary = "Issue new test drive order")
    @IsUser
    public ResponseEntity<TestDriveDto> issueTestDriveOrder(@RequestBody IssueTestDriveOrderRequest request) {
        return ResponseEntity.ok(service.issueTestDrive(request.car, Date.from(request.date())));
    }

    @GetMapping("/car/all")
    @Operation(summary = "Get all cars")
    @IsUser
    public ResponseEntity<Collection<CarDto>> getAllCars() {
        return ResponseEntity.ok(carService.getAllCars());
    }

    @GetMapping("/car/get")
    @Operation(summary = "Show car by id")
    @IsUser
    public ResponseEntity<Optional<CarDto>> showCar(UUID id) {
        return ResponseEntity.ok(carService.getCarById(id));
    }
}
