package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.presentation.annotations.IsManager;

import java.util.Collection;

@RestController
@RequestMapping("/api/manager")
@Tag(name = "manager service")
public class ManagerController {
    private final ManagerService service;

    public ManagerController(ManagerService service) {
        this.service = service;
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
}
