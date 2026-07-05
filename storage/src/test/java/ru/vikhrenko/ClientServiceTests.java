package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.vikhrenko.core.ports.output.query.CarQuery;

public class ClientServiceTests {
    private final BeforeTests content = new BeforeTests();

    @Test
    public void carTest_ShouldGetAllCars_WhenFind() {
        // Arrange
        CarQuery query = CarQuery.builder().build();
        Mockito.when(content.getCarRepository().find(query)).thenReturn(content.getContent().getCars());

        // Act
        int quantity = content.getClientService().allCars().size();

        // Assert
        Mockito.verify(content.getCarRepository()).find(query);
        Assertions.assertEquals(3, quantity);
    }
}
