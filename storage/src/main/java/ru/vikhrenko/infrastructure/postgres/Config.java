package ru.vikhrenko.infrastructure.postgres;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.vikhrenko.core.ports.input.service.*;
import ru.vikhrenko.core.ports.output.EventPublisher;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.core.service.*;

@Configuration
public class Config {
    @Bean
    public ClientService clientService(CarRepository carRepository, SparePartRepository sparePartRepository) {
        return new ClientServiceImpl(carRepository, sparePartRepository);
    }

    @Bean
    public ManagerService managerService(CarRepository carRepository) {
        return new ManagerServiceImpl(carRepository);
    }

    @Bean
    public WareHouseAdminService wareHouseAdminService(CarRepository carRepository, SparePartRepository sparePartRepository, ModelRepository modelRepository, BuildOrderRepository buildOrderRepository, EventPublisher eventPublisher) {
        return new WareHouseAdminServiceImpl(carRepository, sparePartRepository, modelRepository, buildOrderRepository, eventPublisher);
    }

    @Bean
    public AdminService adminService(CarRepository carRepository, SparePartRepository sparePartRepository, BuildOrderRepository buildOrderRepository) {
        return new AdminServiceImpl(carRepository, sparePartRepository, buildOrderRepository);
    }

    @Bean
    public EventHandler eventHandler(WareHouseAdminService wareHouseAdminService) {
        return new EventHandlerImpl(wareHouseAdminService);
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Car shop")
                        .version("1.0")
                        .description("api for car shop"))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
