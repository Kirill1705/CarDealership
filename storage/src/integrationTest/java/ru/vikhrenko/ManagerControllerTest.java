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
import ru.vikhrenko.presentation.request.ModelRequest;

import java.time.Instant;
import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Testcontainers
public class ManagerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "MANAGER")
    public void testDriveTest_WhenManagerChangeTestDriveList_ShouldBeChanged() throws Exception {
        // Act
        mockMvc.perform(get("/api/manager/car/test-drive")
                        .param("firmName", "Toyota")
                        .param("modelName", "Camry"))
                .andExpect(status().is(204));

        MvcResult resultWith = mockMvc.perform(get("/api/manager/car/test-drive/all"))
                .andExpect(status().isOk())
                .andReturn();
        CarDto[] carsWith = objectMapper.readValue(resultWith.getResponse().getContentAsString(), CarDto[].class);

        mockMvc.perform(get("/api/manager/car/test-drive/delete")
                        .param("firmName", "Toyota")
                        .param("modelName", "Camry"))
                .andExpect(status().is(204));

        MvcResult resultWithout = mockMvc.perform(get("/api/manager/car/test-drive/all"))
                .andExpect(status().isOk())
                .andReturn();
        CarDto[] carsWithout = objectMapper.readValue(resultWithout.getResponse().getContentAsString(), CarDto[].class);

        // Assert
        Assertions.assertTrue(Arrays.stream(carsWith).anyMatch(carDto -> carDto.model().modelName().equals("Camry")));
        Assertions.assertFalse(Arrays.stream(carsWithout).anyMatch(carDto -> carDto.model().modelName().equals("Camry")));
    }

    @Test
    @WithMockUser(roles = {"USER", "MANAGER"})
    public void orderTest_ShouldSeeAllOrders_WhenCreate() throws Exception {
        // Arrange
        ClientController.IssueTestDriveOrderRequest request = new ClientController.IssueTestDriveOrderRequest(
                new ModelRequest("Toyota", "Camry"),
                Instant.now()
        );
        String json = objectMapper.writeValueAsString(request);

        // Act
        MvcResult result = mockMvc.perform(post("/api/client/order/test-drive/issue")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andReturn();
        TestDriveDto dto = objectMapper.readValue(result.getResponse().getContentAsString(), TestDriveDto.class);
        MvcResult ordersResult = mockMvc.perform(get("/api/manager/order/test-drive"))
                .andExpect(status().isOk())
                .andReturn();
        TestDriveDto[] orders = objectMapper.readValue(ordersResult.getResponse().getContentAsString(), TestDriveDto[].class);

        // Assert
        Assertions.assertNotNull(orders);
        Assertions.assertNotNull(dto);
        Assertions.assertTrue(Arrays.stream(orders).toList().contains(dto));
    }
}