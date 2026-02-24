package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.filter.BiFilter;
import ru.vikhrenko.core.ports.output.query.CarQuery;

import java.time.Instant;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class ClientTest {
    @Test
    public void serviceTestWhenShowCarShouldShowAllCars() {
        // Arrange
        ClientService service = createService();

        // Act
        Collection<CarDto> cars = service.allCars();

        // Assert
        Assertions.assertEquals(3, cars.size());
    }

    @Test
    public void serviceTestWhenFindCarByModelShouldBeFound() {
        // Arrange
        ClientService service = createService();

        // Act
        Optional<CarDto> cars = service.showCar(new ModelDto("Spades", "Ace"));

        // Assert
        Assertions.assertTrue(cars.isPresent());
    }

    @Test
    public void filterTestWhenFilterByManyParametersShouldBeFoundOne() {
        // Arrange
        ClientService service = createService();

        // Act
        Collection<CarDto> cars = service.filter(CarQuery.builder()
                .color(List.of("BLUE", "GRAY"))
                .drive(List.of("FULL"))
                .price(new BiFilter<>(610, 630))
                .build()
        );

        // Assert
        Assertions.assertFalse(cars.isEmpty());
        Assertions.assertEquals("Ace", cars.iterator().next().model().modelName());
    }

    @Test
    public void issueTestWhenIssueCarOrderShouldCalculatePriceCorrect() {
        // Arrange
        ClientService service = createService();
        ModelDto model = new ModelDto("Spades", "Ace");

        // Act
        ConfiguredCarOrderDto order = service.issueConfiguredCarOrder(model, "c0", List.of(
                "3NT",
                "7NT"
        ));

        // Assert
        Assertions.assertEquals(620 - 400 + 2220, order.carDto().price());
    }

    @Test
    public void issueTestWhenIssueTestDriveShouldWork() {
        // Arrange
        ClientService service = createService();
        ModelDto model = new ModelDto("Spades", "Ace");

        // Act
        TestDriveDto order = service.issueTestDrive(model, "c0", Date.from(Instant.now()));

        // Assert
        Assertions.assertEquals(model.modelName(), order.carDto().model().modelName());
    }

    public static ClientService createService() {
        TestContext context = new TestContext();
        return context.getClientService();
    }
}
