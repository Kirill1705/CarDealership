package ru.vikhrenko.infrastructure.postgres;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.input.service.EventListenerService;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.output.EventPublisher;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.TestDriveRepository;
import ru.vikhrenko.core.ports.output.rest.StorageService;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.core.service.AdminServiceImpl;
import ru.vikhrenko.core.service.ClientServiceImpl;
import ru.vikhrenko.core.service.EventListenerServiceImpl;
import ru.vikhrenko.core.service.ManagerServiceImpl;
import ru.vikhrenko.infrastructure.event.EventPublisherImpl;
import ru.vikhrenko.infrastructure.event.ResponseHandler;

@Configuration
public class Config {
    @Bean
    public ClientService clientService(TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, CarOrderRepository carOrderRepository, RoleManager roleManager, StorageService storageService) {
        return new ClientServiceImpl(carOrderRepository, testDriveRepository, configuredCarOrderRepository, storageService, roleManager);
    }

    @Bean
    public ManagerService managerService(RoleManager userRepository, TestDriveRepository testDriveRepository, CarOrderRepository carOrderRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, EventPublisher eventPublisher) {
        return new ManagerServiceImpl(carOrderRepository, testDriveRepository, configuredCarOrderRepository, userRepository, eventPublisher);
    }

    @Bean
    public AdminService adminService(TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, CarOrderRepository carOrderRepository) {
        return new AdminServiceImpl(carOrderRepository, testDriveRepository, configuredCarOrderRepository);
    }

    @Bean
    public EventListenerService eventListenerService(ManagerService managerService, CarOrderRepository carOrderRepository, ConfiguredCarOrderRepository configuredCarOrderRepository) {
        return new EventListenerServiceImpl(managerService, carOrderRepository, configuredCarOrderRepository);
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Car shop")
                        .version("1.0")
                        .description("api for carId shop"))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
