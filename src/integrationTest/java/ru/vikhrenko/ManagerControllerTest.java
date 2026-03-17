package ru.vikhrenko;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.presentation.controller.ClientController;
import ru.vikhrenko.presentation.request.ModelRequest;

import java.time.Instant;
import java.util.Arrays;
import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Testcontainers
public class ManagerControllerTest {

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
    public void TestDriveTest_WhenManagerChangeTestDriveList_ShouldBeChanged() {
        // Act
        restTemplate.getForObject(url + "/api/manager/car/test-drive?firmName=Toyota&modelName=Camry", Void.class);
        ResponseEntity<CarDto[]> carsWithToyota = restTemplate.getForEntity(url + "/api/manager/car/test-drive/all", CarDto[].class);
        restTemplate.getForEntity(url + "/api/manager/car/test-drive/delete?firmName=Toyota&modelName=Camry", Void.class);
        ResponseEntity<CarDto[]> carsWithoutToyota = restTemplate.getForEntity(url + "/api/manager/car/test-drive/all", CarDto[].class);

        // Assert
        Assertions.assertTrue(Arrays.stream(carsWithToyota.getBody()).anyMatch(carDto -> carDto.model().modelName().equals("Camry")));
        Assertions.assertFalse(Arrays.stream(carsWithoutToyota.getBody()).anyMatch(carDto -> carDto.model().modelName().equals("Camry")));

    }

    @Test
    public void OrderTest_ShouldSeeAllOrders_WhenCreate() {
        // Act
        ResponseEntity<TestDriveDto> entity = restTemplate.postForEntity(url + "/api/client/order/test-drive/issue", new ClientController.IssueTestDriveOrderRequest(
                UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"),
                new ModelRequest("Toyota", "Camry"),
                Instant.now()
        ), TestDriveDto.class);
        TestDriveDto dto = entity.getBody();
        ResponseEntity<TestDriveDto[]> ordersEntity = restTemplate.getForEntity(url + "/api/manager/order/test-drive", TestDriveDto[].class);
        TestDriveDto[] orders = ordersEntity.getBody();

        // Assert
        Assertions.assertNotNull(orders);
        Assertions.assertNotNull(dto);
        Assertions.assertTrue(Arrays.stream(orders).toList().contains(dto));
    }
}
