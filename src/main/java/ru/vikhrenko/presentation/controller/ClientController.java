package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.presentation.annotations.IsUser;
import ru.vikhrenko.presentation.request.CarFilterRequest;
import ru.vikhrenko.presentation.request.CarOrderModel;
import ru.vikhrenko.presentation.request.ModelRequest;
import ru.vikhrenko.presentation.request.mapping.CarFilterRequestMapper;
import ru.vikhrenko.presentation.request.mapping.OrderModelMapper;

import java.time.Instant;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/client")
@Tag(name = "Client service")
public class ClientController {
    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @GetMapping("/car/all")
    @Operation(summary = "Get all cars")
    @IsUser
    public ResponseEntity<Collection<CarDto>> getAllCars() {
        return ResponseEntity.ok(service.allCars());
    }

    @GetMapping("/car/show")
    @Operation(summary = "Show a car by model")
    @IsUser
    public ResponseEntity<CarDto> showCar(String firmName, String modelName) {
        return ResponseEntity.ok(service.showCar(new ModelDto(null, firmName, modelName)));
    }

    @PostMapping("/car/filter")
    @Operation(summary = "Use filters to find car")
    @IsUser
    public ResponseEntity<Collection<CarDto>> filter(@RequestBody CarFilterRequest request) {
        return ResponseEntity.ok(service.filter(CarFilterRequestMapper.toQuery(request)));
    }

    public record IssueCarOrderRequest(ModelRequest model) {}

    @PostMapping("/order/car/issue")
    @Operation(summary = "Issue new car order")
    @IsUser
    public ResponseEntity<CarOrderModel> issueCarOrder(@RequestBody IssueCarOrderRequest request) {
        return ResponseEntity.ok(OrderModelMapper.mapOrder(service.issueCarOrder(request.model.toDto())));
    }

    public record IssueConfiguredCarOrderRequest(ModelRequest model, List<UUID> components) {}

    @PostMapping("/order/car/configured/issue")
    @Operation(summary = "Issue new configured car order")
    @IsUser
    public ResponseEntity<CarOrderModel> issueConfiguredCarOrder(@RequestBody IssueConfiguredCarOrderRequest request) {
        return ResponseEntity.ok(OrderModelMapper.mapConfiguredOrder(service.issueConfiguredCarOrder(request.model.toDto(), request.components())));
    }

    public record IssueTestDriveOrderRequest(ModelRequest model, Instant date) {}

    @PostMapping("/order/test-drive/issue")
    @Operation(summary = "Issue new test drive order")
    @IsUser
    public ResponseEntity<TestDriveDto> issueTestDriveOrder(@RequestBody IssueTestDriveOrderRequest request) {
        return ResponseEntity.ok(service.issueTestDrive(request.model.toDto(), Date.from(request.date())));
    }
}
