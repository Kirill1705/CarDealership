package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "system admin controller")
public class AdminController {
    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @DeleteMapping("/car/delete")
    @Operation(summary = "delete car")
    public ResponseEntity<Void> deleteCar(@RequestParam String firmName, @RequestParam String modelName) {
        service.deleteCar(new ModelDto(null, firmName, modelName));
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/sparepart/delete")
    @Operation(summary = "delete sparepart")
    public ResponseEntity<Void> deleteSparePart(@RequestParam String name) {
        service.deleteSparePart(name);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/user/delete")
    @Operation(summary = "delete user")
    public ResponseEntity<Void> deleteUser(@RequestParam UUID uuid) {
        service.deleteUser(uuid);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/order/car/delete")
    @Operation(summary = "delete car order")
    public ResponseEntity<Void> deleteCarOrder(UUID uuid) {
        service.deleteCarOrder(uuid);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/order/car/configured/delete")
    @Operation(summary = "delete configured car order")
    public ResponseEntity<Void> deleteConfiguredOrder(UUID uuid) {
        service.deleteCarOrder(uuid);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/order/test-drive/delete")
    @Operation(summary = "delete test drive order")
    public ResponseEntity<Void> deleteTestDriveOrder(UUID uuid) {
        service.deleteCarOrder(uuid);
        return ResponseEntity.noContent().build();
    }

    public record UserAddRequest(String role){}

    @PostMapping("user/add")
    @Operation(summary = "add new user")
    public ResponseEntity<UserDto> addUser(@RequestBody UserAddRequest request) {
        return ResponseEntity.ok(service.addUser(new UserDto(null, request.role)));
    }
}
