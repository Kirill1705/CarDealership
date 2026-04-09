package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.presentation.annotations.IsManager;
import ru.vikhrenko.presentation.annotations.IsUserOrManager;
import ru.vikhrenko.presentation.request.CarOrderModel;
import ru.vikhrenko.presentation.request.SparePartModel;
import ru.vikhrenko.presentation.request.mapping.OrderModelMapper;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/manager")
@Tag(name = "manager service")
public class ManagerController {
    private final ManagerService service;

    public ManagerController(ManagerService service) {
        this.service = service;
    }

    @GetMapping("/order/car")
    @Operation(summary = "show all car orders")
    @IsUserOrManager
    public ResponseEntity<Collection<CarOrderDto>> showOrders() {
        return ResponseEntity.ok(service.showCarOrders());
    }

    @GetMapping("/order/car/configured")
    @Operation(summary = "show all configured car orders")
    @IsUserOrManager
    public ResponseEntity<Collection<ConfiguredCarOrderDto>> showConfiguredOrders() {
        return ResponseEntity.ok(service.showConfiguredCarOrders());
    }

    @GetMapping("/order/test-drive")
    @Operation(summary = "show all test drive orders")
    @IsUserOrManager
    public ResponseEntity<Collection<TestDriveDto>> showTestDriveOrders() {
        return ResponseEntity.ok(service.showTestDriveOrders());
    }

    @GetMapping("/car/test-drive")
    @Operation(summary = "add car to test drive")
    @IsManager
    public ResponseEntity<Void> addCarToTestDrive(@RequestParam String firmName, @RequestParam String modelName) {
        service.addCarToTestDrive(new ModelDto(null, firmName, modelName));
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/car/test-drive/delete")
    @Operation(summary = "delete car from test drive list")
    @IsManager
    public ResponseEntity<Void> deleteCarToTestDrive(@RequestParam String firmName, @RequestParam String modelName) {
        service.deleteCarToTestDrive(new ModelDto(null, firmName, modelName));
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/car/test-drive/all")
    @Operation(summary = "show all cars in test drive list")
    @IsManager
    public ResponseEntity<Collection<CarDto>> allTestDriveCars() {
        Collection<CarDto> body = service.showCarsToTestDrive();
        return ResponseEntity.ok(body);
    }

    @GetMapping("/order/car/process")
    @Operation(summary = "set next order status")
    @IsManager
    public ResponseEntity<CarOrderModel> process(@RequestParam UUID uuid) {
        CarOrderModel body = OrderModelMapper.mapOrder(service.process(uuid));
        return ResponseEntity.ok(body);
    }

    @GetMapping("/order/car/configured/process")
    @Operation(summary = "set next configured order status")
    @IsManager
    public ResponseEntity<CarOrderModel> processConfigured(@RequestParam UUID uuid) {
        CarOrderModel body = OrderModelMapper.mapConfiguredOrder(service.processConfigured(uuid));
        return ResponseEntity.ok(body);
    }

    @GetMapping("/order/car/configured/cancel")
    @Operation(summary = "cancel configured order")
    @IsUserOrManager
    public ResponseEntity<CarOrderModel> cancelConfigured(@RequestParam UUID uuid) {
        CarOrderModel body = OrderModelMapper.mapConfiguredOrder(service.cancelConfigured(uuid));
        return ResponseEntity.ok(body);
    }

    @GetMapping("/order/car/cancel")
    @Operation(summary = "cancel order")
    @IsUserOrManager
    public ResponseEntity<CarOrderModel> cancel(@RequestParam UUID uuid) {
        CarOrderModel body = OrderModelMapper.mapOrder(service.cancel(uuid));
        return ResponseEntity.ok(body);
    }
}
