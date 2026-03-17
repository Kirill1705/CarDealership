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
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.presentation.controller.ClientController;
import ru.vikhrenko.presentation.request.CarFilterRequest;
import ru.vikhrenko.presentation.request.ModelRequest;

import java.util.List;
import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Testcontainers
public class ClientControllerTest {
    private String url;

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @BeforeEach
    public void before() {
        url = "http://localhost:" + port + "/api/client";
    }

    @Test
    public void carsTest_WhenFindByFilters_ShouldWorkCorrectly() {
        // Act
        ResponseEntity<CarDto> showEntity = restTemplate.getForEntity(url + "/car/show?firmName=Toyota&modelName=Camry", CarDto.class);
        ResponseEntity<CarDto[]> filterEntity = restTemplate.postForEntity(url + "/car/filter", new CarFilterRequest(
                null, null, null, null, 300, 3000, null, null,
                null, List.of("petrol", "electricity"), null, null, null, null
        ), CarDto[].class);
        CarDto carDto = showEntity.getBody();
        CarDto[] carDtos = filterEntity.getBody();

        // Assert
        Assertions.assertNotNull(carDto);
        Assertions.assertEquals("11111111-aaaa-aaaa-aaaa-aaaaaaaaaaaa", carDto.uuid().toString());
        Assertions.assertEquals(1, carDtos.length);
        Assertions.assertEquals("33333333-cccc-cccc-cccc-cccccccccccc", carDtos[0].uuid().toString());
    }

    public void orderTest_WhenIssueConfiguredCarOrder_ShouldCalculatePriceCorrect() {
        // Act
        ResponseEntity<ConfiguredCarOrderDto> entity = restTemplate.postForEntity(url + "/order/car/configured/issue", new ClientController.IssueConfiguredCarOrderRequest(
                UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"),
                new ModelRequest("Toyota", "Camry"),
                List.of("3NT")
        ), ConfiguredCarOrderDto.class);
        ConfiguredCarOrderDto orderDto = entity.getBody();

        // Assert
        Assertions.assertNotNull(orderDto);
        Assertions.assertEquals(3000, orderDto.price());
    }
}
