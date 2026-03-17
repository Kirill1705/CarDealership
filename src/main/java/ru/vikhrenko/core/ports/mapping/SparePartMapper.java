package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.spareparts.SparePart;
import ru.vikhrenko.core.spareparts.SparePartType;
import ru.vikhrenko.core.spareparts.Surcharge;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SparePartMapper {
    public static SparePartDto toDto(SparePart sparePart) {
        List<ModelDto> models = new ArrayList<>();
        sparePart.getModels().forEach(model -> models.add(ModelMapper.toDto(model)));
        return new SparePartDto(
                sparePart.getUuid(),
                sparePart.getType().name().toLowerCase(),
                sparePart.getName(),
                sparePart.getCostDifference().amount(),
                Collections.unmodifiableList(models)
        );
    }

    public static SparePart fromDto(SparePartDto dto) {
        List<Model> models = new ArrayList<>();
        dto.models().forEach(model -> models.add(ModelMapper.fromDto(model)));
        return new SparePart(
                dto.uuid(),
                SparePartType.valueOf(dto.type().toUpperCase()),
                dto.name(),
                models,
                new Surcharge(dto.costDifference())
        );
    }

    public static SparePart fromDto(SparePartDto dto, List<ModelDto> modelDtos) {
        List<Model> models = new ArrayList<>();
        modelDtos.forEach(model -> models.add(ModelMapper.fromDto(model)));
        return new SparePart(
                dto.uuid(),
                SparePartType.valueOf(dto.type().toUpperCase()),
                dto.name(),
                models,
                new Surcharge(dto.costDifference())
        );
    }
}
