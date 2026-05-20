package ru.vikhrenko.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.dto.SparePartDto;
import ru.vikhrenko.presentation.annotations.IsWareHouseAdmin;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/stock")
@Tag(name = "warehouse admin controller")
public class WareHouseAdminController {
    private final WareHouseAdminService service;

    public WareHouseAdminController(WareHouseAdminService service) {
        this.service = service;
    }

    @PostMapping("/car/add")
    @Operation(summary = "add new car")
    @IsWareHouseAdmin
    public ResponseEntity<CarDto> addCar(CarDto carDto) {
        return ResponseEntity.ok(service.addCar(carDto));
    }

    @PostMapping("/sparepart/add")
    @Operation(summary = "add new sparepart")
    @IsWareHouseAdmin
    public ResponseEntity<SparePartDto> addSparePart(@RequestBody SparePartDto sparePartDto) {
        return ResponseEntity.ok(service.addSparePart(sparePartDto));
    }

    @PutMapping("/car/update")
    @Operation(summary = "update car")
    @IsWareHouseAdmin
    public ResponseEntity<CarDto> updateCar(@RequestParam String firmName, @RequestParam String modelName, @RequestBody CarDto carDto) {
        return ResponseEntity.ok(service.editCarInfo(new ModelDto(null, firmName, modelName), carDto));
    }

    @PutMapping("/sparepart/update")
    @Operation(summary = "update sparepart")
    @IsWareHouseAdmin
    public ResponseEntity<SparePartDto> updateSparePart(@RequestParam UUID name, @RequestBody SparePartDto sparePartDto) {
        return ResponseEntity.ok(service.editSparePart(name, sparePartDto));
    }

    @GetMapping("sparepart/all")
    @Operation(summary = "show all spareparts")
    @IsWareHouseAdmin
    public ResponseEntity<Collection<SparePartDto>> showSpareParts() {
        return ResponseEntity.ok(service.showSpareParts());
    }

    @GetMapping("sparepart/find")
    @Operation(summary = "find a sparepart")
    @IsWareHouseAdmin
    public ResponseEntity<Optional<SparePartDto>> showSparePart(UUID id) {
        return ResponseEntity.ok(service.showSparePart(id));
    }

    @GetMapping("order/build/find")
    @Operation(summary = "find a build order")
    @IsWareHouseAdmin
    public ResponseEntity<Optional<BuildOrderDto>> findBuildOrder(UUID id) {
        return ResponseEntity.ok(service.findBuildOrder(id));
    }

    @GetMapping("order/build/all")
    @Operation(summary = "show all build orders")
    @IsWareHouseAdmin
    public ResponseEntity<Collection<BuildOrderDto>> allBuildOrders() {
        return ResponseEntity.ok(service.findAllBuildOrders());
    }

    @PostMapping("order/build/add")
    @Operation(summary = "add new build order")
    @IsWareHouseAdmin
    public ResponseEntity<BuildOrderDto> addBuildOrder(UUID orderId, UUID carId, List<UUID> components) {
        return ResponseEntity.ok(service.addBuildOrder(orderId, carId, components));
    }

    @GetMapping("order/build/approve")
    @Operation(summary = "try to approve build order")
    @IsWareHouseAdmin
    public ResponseEntity<BuildOrderDto> tryApprove(UUID id) {
        return ResponseEntity.ok(service.tryApprove(id));
    }
}
