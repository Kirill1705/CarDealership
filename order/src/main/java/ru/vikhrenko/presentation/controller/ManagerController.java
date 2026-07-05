package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.presentation.annotations.IsManager;
import ru.vikhrenko.presentation.annotations.IsUserOrManager;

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

    @GetMapping("/order/car/process")
    @Operation(summary = "set next order status")
    @IsManager
    public ResponseEntity<CarOrderDto> process(@RequestParam UUID uuid) {
        return ResponseEntity.ok(service.process(uuid, false));
    }

    @GetMapping("/order/car/configured/process")
    @Operation(summary = "set next configured order status")
    @IsManager
    public ResponseEntity<ConfiguredCarOrderDto> processConfigured(@RequestParam UUID uuid) {
        return ResponseEntity.ok(service.processConfigured(uuid, false));
    }

    @GetMapping("/order/car/configured/cancel")
    @Operation(summary = "cancel configured order")
    @IsUserOrManager
    public ResponseEntity<ConfiguredCarOrderDto> cancelConfigured(@RequestParam UUID uuid) {
        return ResponseEntity.ok(service.cancelConfigured(uuid));
    }

    @GetMapping("/order/car/cancel")
    @Operation(summary = "cancel order")
    @IsUserOrManager
    public ResponseEntity<CarOrderDto> cancel(@RequestParam UUID uuid) {
        return ResponseEntity.ok(service.cancel(uuid));
    }
}
