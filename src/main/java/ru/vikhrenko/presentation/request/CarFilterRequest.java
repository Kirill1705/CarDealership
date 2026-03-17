package ru.vikhrenko.presentation.request;

import java.util.List;
import java.util.UUID;

public record CarFilterRequest(
        List<UUID> uuids,
        Integer minPrice,
        Integer maxPrice,
        Integer minPower,
        Integer maxPower,
        Integer minVolume,
        Integer maxVolume,
        List<ModelRequest> models,
        List<String> bodyTypes,
        List<String> fuelTypes,
        List<String> transmissionTypes,
        List<String> driveTypes,
        List<String> colors,
        Boolean testDrive
) {

}
