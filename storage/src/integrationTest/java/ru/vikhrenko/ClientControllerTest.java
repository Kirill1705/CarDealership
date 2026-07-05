package ru.vikhrenko;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.presentation.controller.ClientController;
import ru.vikhrenko.presentation.request.CarFilterRequest;
import ru.vikhrenko.presentation.request.ModelRequest;

import java.util.List;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Testcontainers
public class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "USER")
    public void carsTest_WhenFindByFilters_ShouldWorkCorrectly() throws Exception {
        // Act
        MvcResult showResult = mockMvc.perform(get("/api/client/car/show")
                        .param("firmName", "Toyota")
                        .param("modelName", "Camry"))
                .andExpect(status().isOk())
                .andReturn();
        CarDto carDto = objectMapper.readValue(showResult.getResponse().getContentAsString(), CarDto.class);
        CarFilterRequest filterRequest = new CarFilterRequest(
                null, null, null, null, 300, 3000, null, null,
                null, List.of("petrol", "electricity"), null, null, null, null
        );

        String filterJson = objectMapper.writeValueAsString(filterRequest);
        MvcResult filterResult = mockMvc.perform(post("/api/client/car/filter")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(filterJson))
                .andExpect(status().isOk())
                .andReturn();
        CarDto[] carDtos = objectMapper.readValue(filterResult.getResponse().getContentAsString(), CarDto[].class);

        // Assert
        Assertions.assertNotNull(carDto);
        Assertions.assertEquals("11111111-aaaa-aaaa-aaaa-aaaaaaaaaaaa", carDto.uuid().toString());
        Assertions.assertEquals(1, carDtos.length);
        Assertions.assertEquals("33333333-cccc-cccc-cccc-cccccccccccc", carDtos[0].uuid().toString());
    }

    @Test
    @WithMockUser(roles = "USER")
    public void orderTest_WhenIssueConfiguredCarOrder_ShouldCalculatePriceCorrect() throws Exception {
        // Arrange
        ClientController.IssueConfiguredCarOrderRequest request = new ClientController.IssueConfiguredCarOrderRequest(
                new ModelRequest("Toyota", "Camry"),
                List.of(UUID.fromString("11111111-2222-3333-4444-555555555555"))
        );
        String json = objectMapper.writeValueAsString(request);

        // Act
        MvcResult result = mockMvc.perform(post("/api/client/order/car/configured/issue")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andReturn();
        ConfiguredCarOrderDto orderDto = objectMapper.readValue(result.getResponse().getContentAsString(), ConfiguredCarOrderDto.class);

        // Assert
        Assertions.assertNotNull(orderDto);
        Assertions.assertEquals(30000, orderDto.price());
    }
}