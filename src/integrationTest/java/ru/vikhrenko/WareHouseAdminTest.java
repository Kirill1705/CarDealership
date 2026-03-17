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
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Testcontainers
public class WareHouseAdminTest {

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
    public void sparePartTest_WhenAddOne_ShouldSeeIt() {
        // Act
        ResponseEntity<SparePartDto> entity = restTemplate.postForEntity(url + "/api/stock/sparepart/add", new SparePartDto(
                UUID.randomUUID(),
                "interior",
                "6NTxx",
                300,
                List.of(new ModelDto(null, "Toyota", "Camry"))
        ), SparePartDto.class);
        SparePartDto sparePart = entity.getBody();
        ResponseEntity<SparePartDto[]> entities = restTemplate.getForEntity(url + "/api/stock/sparepart/all", SparePartDto[].class);
        SparePartDto[] spareParts = entities.getBody();
        SparePartDto byName = restTemplate.getForEntity(url + "/api/stock/sparepart/find?name=6NTxx", SparePartDto.class).getBody();

        // Assert
        Assertions.assertFalse(entity.getStatusCode().isError());
        Assertions.assertNotNull(spareParts);
        Assertions.assertNotNull(sparePart);
        Assertions.assertTrue(Arrays.stream(spareParts).toList().contains(sparePart));
        Assertions.assertEquals(byName.uuid(), sparePart.uuid());
    }

    @Test
    public void sparePartTest_WhenUpdate_ShouldUpdateCorrectly() {
        // Act
        restTemplate.put(url + "/api/stock/sparepart/update?name=3NT", new SparePartDto(
                null,
                "interior",
                "4NT",
                500,
                List.of()
        ));
        SparePartDto dto = restTemplate.getForEntity(url + "/api/stock/sparepart/find?name=4NT", SparePartDto.class).getBody();

        // Assert
        Assertions.assertEquals("4NT", dto.name());
    }
}
