package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.presentation.controller.AdminController;
import ru.vikhrenko.presentation.controller.ClientController;
import ru.vikhrenko.presentation.request.ModelRequest;

import java.util.Arrays;
import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Testcontainers
public class AdminControllerTest {

    private String url;

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @BeforeEach
    public void before() {
        url = "http://localhost:" + port;
    }

    @Test
    public void userTest_WhenAddUserAndDelete_ShouldBeAddedAndDeleted() {
        // Act
        restTemplate.delete(url + "/api/admin/user/delete?uuid=bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb");
        UserDto newUser = restTemplate.postForEntity(url + "/api/admin/user/add", new AdminController.UserAddRequest("manager"), UserDto.class).getBody();
        CarOrderDto orderDto = restTemplate.postForEntity(url + "/api/client/order/car/issue", new ClientController.IssueCarOrderRequest(
                UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"),
                new ModelRequest("Toyota", "Camry")
        ), CarOrderDto.class).getBody();

        // Assert
        Assertions.assertEquals(newUser.uuid(), orderDto.manager().uuid());
    }

    @Test
    public void deleteTest_WhenDeleteCar_ShouldntBeFound() {
        // Act
        restTemplate.delete(url + "/api/admin/car/delete?firmName=Honda&modelName=Civic");
        CarDto[] cars = restTemplate.getForEntity(url + "/api/client/car/all", CarDto[].class).getBody();

        // Assert
        Assertions.assertFalse(Arrays.stream(cars).anyMatch(carDto -> carDto.model().modelName().equals("Civic")));
    }
}
