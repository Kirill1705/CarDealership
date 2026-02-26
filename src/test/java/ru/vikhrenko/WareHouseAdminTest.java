package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class WareHouseAdminTest {
    @Test
    public void CarTestWhenCRUDCarsShouldWorkCorrect() {
        // Arrange
        TestContext context = new TestContext();
        WareHouseAdminService adminService = context.getWareHouseAdminService();
        ClientService clientService = context.getClientService();

        // Act
        adminService.addCar(new CarDto(
                "PETROL",
                1,
                1,
                "SEDAN",
                "BACK",
                "MECHANIC",
                "BLACK",
                new ModelDto("Clubs", "Jack"),
                10
        ));
        adminService.editCarInfo(new ModelDto("Spades", "Ace"), new CarDto(
                "PETROL",
                1,
                1,
                "SEDAN",
                "BACK",
                "MECHANIC",
                "BLACK",
                new ModelDto("Spades", "Ace"),
                8
        ));
        Optional<CarDto> addedCar = clientService.showCar(new ModelDto("Clubs", "Jack"));
        Optional<CarDto> editedCar = clientService.showCar(new ModelDto("Spades", "Ace"));

        // Assert
        Assertions.assertTrue(addedCar.isPresent());
        Assertions.assertTrue(editedCar.isPresent());
        Assertions.assertEquals(8, editedCar.get().price());
    }

    @Test
    public void SparePartTestWhenCRUDShouldWorkCorrect() {
        // Arrange
        WareHouseAdminService adminService = new TestContext().getWareHouseAdminService();

        // Act
        adminService.addSparePart(new SparePartDto(
                "INTERIOR",
                "6hsxx",
                -1100,
                List.of(new ModelDto("Spades", "Ace"))
        ));
        adminService.editSparePart("3NT", new SparePartDto(
                "WHEELS",
                "3NT",
                -100,
                List.of(new ModelDto("Spades", "Ace"))
        ));
        Optional<SparePartDto> added = adminService.showSparePart("6hsxx");
        Optional<SparePartDto> edited = adminService.showSparePart("3NT");

        // Assert
        Assertions.assertTrue(added.isPresent());
        Assertions.assertTrue(edited.isPresent());
        Assertions.assertEquals(-100, edited.get().costDifference());
    }

    @Test
    public void SparePartTestWhenShowAllShouldWork() {
        // Arrange
        WareHouseAdminService adminService = new TestContext().getWareHouseAdminService();

        // Act
        Collection<SparePartDto> spareParts = adminService.showSpareParts();

        // Assert
        Assertions.assertEquals(2, spareParts.size());
    }
}
