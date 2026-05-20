package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.presentation.annotations.IsUser;

import java.time.Instant;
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
}
