package ru.vikhrenko;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.vikhrenko.dto.CarDto;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Testcontainers
public class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "ADMIN")
    public void deleteTest_WhenDeleteCar_ShouldntBeFound() throws Exception {
        // Act
        mockMvc.perform(delete("/api/admin/car/delete")
                        .param("firmName", "Honda")
                        .param("modelName", "Civic"))
                .andExpect(status().is(204));
        MvcResult result = mockMvc.perform(get("/api/client/car/all"))
                .andExpect(status().isOk())
                .andReturn();

        CarDto[] cars = objectMapper.readValue(result.getResponse().getContentAsString(), CarDto[].class);

        // Assert
        Assertions.assertFalse(Arrays.stream(cars).anyMatch(carDto -> carDto.model().modelName().equals("Civic")));
    }
}