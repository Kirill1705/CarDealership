package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;

import java.util.Collection;

public class AdminTest {
    @Test
    public void carTestWhenDeleteShouldBeDeleted() {
        // Arrange
        TestContext context = new TestContext();
        AdminService adminService = context.getAdminService();
        ClientService clientService = context.getClientService();

        // Act
        adminService.deleteCar(new ModelDto("Spades", "Ace"));
        Collection<CarDto> cars = clientService.allCars();

        // Assert
        Assertions.assertEquals(2, cars.size());
    }

    @Test
    public void sparePartTestWhenDeleteShouldBeDeleted() {
        // Arrange
        TestContext context = new TestContext();
        AdminService adminService = context.getAdminService();
        WareHouseAdminService wareHouseAdminService = context.getWareHouseAdminService();

        // Act
        adminService.deleteSparePart("3NT");
        Collection<SparePartDto> spareParts = wareHouseAdminService.showSpareParts();

        // Assert
        Assertions.assertEquals(1, spareParts.size());
    }

    @Test
    public void orderTestWhenDeleteShouldBeDeleted() {
        // Arrange
        TestContext context = new TestContext();
        AdminService adminService = context.getAdminService();
        ManagerService managerService = context.getManagerService();
        ClientService clientService = context.getClientService();
        CarOrderDto order = clientService.issueCarOrder(new ModelDto("Spades", "Ace"), "c0");

        // Act
        adminService.deleteCarOrder(order.id());
        Collection<CarOrderDto> orders = managerService.showCarOrders();

        // Assert
        Assertions.assertEquals(0, orders.size());
    }
}
