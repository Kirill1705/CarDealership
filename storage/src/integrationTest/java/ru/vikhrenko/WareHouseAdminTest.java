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
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.dto.SparePartDto;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Testcontainers
public class WareHouseAdminTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "WAREHOUSE_ADMIN")
    public void sparePartTest_WhenAddOne_ShouldSeeIt() throws Exception {
        // Arrange
        SparePartDto sparePartDto = new SparePartDto(
                UUID.randomUUID(),
                "interior",
                "6NTxx",
                300,
                List.of(new ModelDto(null, "Toyota", "Camry"))
        );
        String json = objectMapper.writeValueAsString(sparePartDto);

        // Act
        MvcResult result = mockMvc.perform(post("/api/stock/sparepart/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andReturn();
        SparePartDto sparePart = objectMapper.readValue(result.getResponse().getContentAsString(), SparePartDto.class);
        MvcResult allResult = mockMvc.perform(get("/api/stock/sparepart/all"))
                .andExpect(status().isOk())
                .andReturn();
        SparePartDto[] spareParts = objectMapper.readValue(allResult.getResponse().getContentAsString(), SparePartDto[].class);
        UUID newUuid = Arrays.stream(spareParts)
                .filter(sparePartDto1 -> sparePartDto1.name().equals("6NTxx"))
                .findAny().get().uuid();
        MvcResult findResult = mockMvc.perform(get("/api/stock/sparepart/find")
                        .param("name", newUuid.toString()))
                .andExpect(status().isOk())
                .andReturn();
        SparePartDto byName = objectMapper.readValue(findResult.getResponse().getContentAsString(), SparePartDto.class);

        // Assert
        Assertions.assertNotNull(spareParts);
        Assertions.assertNotNull(sparePart);
        Assertions.assertTrue(Arrays.stream(spareParts).toList().contains(sparePart));
        Assertions.assertEquals(byName.uuid(), sparePart.uuid());
    }
}