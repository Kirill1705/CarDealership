package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.presentation.annotations.IsUser;
import ru.vikhrenko.presentation.annotations.IsUserOrWareHouseAdmin;
import ru.vikhrenko.presentation.request.CarFilterRequest;
import ru.vikhrenko.presentation.request.mapping.CarFilterRequestMapper;

import java.util.Collection;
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

    @GetMapping("/car/get")
    @Operation(summary = "Show a car by id")
    @IsUserOrWareHouseAdmin
    public ResponseEntity<CarDto> showCar(UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping("/car/filter")
    @Operation(summary = "Use filters to find car")
    @IsUser
    public ResponseEntity<Collection<CarDto>> filter(@RequestBody CarFilterRequest request) {
        return ResponseEntity.ok(service.filter(CarFilterRequestMapper.toQuery(request)));
    }
}
