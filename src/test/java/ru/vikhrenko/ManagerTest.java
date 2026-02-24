package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;

import java.util.Collection;
import java.util.List;

public class ManagerTest {
    @Test
    public void ordersListTestWhenManagerAskOrdersShouldShowAll() {
        // Arrange
        TestContext context = new TestContext();
        ManagerService managerService = context.getManagerService();
        ClientService clientService = context.getClientService();
        clientService.issueConfiguredCarOrder(
                new ModelDto("Spades", "Ace"),
                "c1",
                List.of("3NT")
        );
        clientService.issueConfiguredCarOrder(
                new ModelDto("Spades", "Ace"),
                "c0",
                List.of("7NT", "3NT")
        );

        // Act
        Collection<ConfiguredCarOrderDto> orders = managerService.showConfiguredCarOrders();

        // Assert
        Assertions.assertEquals(2, orders.size());
    }

    @Test
    public void testDriveTestWhenManagerAddCarShouldBeAdded() {
        // Arrange
        TestContext context = new TestContext();
        ManagerService managerService = context.getManagerService();
        ClientService clientService = context.getClientService();
        List<CarDto> cars = clientService.allCars().stream().toList();

        // Act
        managerService.addCarToTestDrive(cars.get(0));
        managerService.addCarToTestDrive(cars.get(1));
        managerService.deleteCarToTestDrive(cars.get(0).model());
        Collection<CarDto> testDriveCars = managerService.showCarsToTestDrive();

        // Assert
        Assertions.assertEquals(1, testDriveCars.size());
        Assertions.assertEquals(cars.get(1).model().modelName(), testDriveCars.iterator().next().model().modelName());
    }
}
