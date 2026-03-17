package ru.vikhrenko.infrastructure.postgres;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.service.AdminServiceImpl;
import ru.vikhrenko.core.service.ClientServiceImpl;
import ru.vikhrenko.core.service.ManagerServiceImpl;
import ru.vikhrenko.core.service.WareHouseAdminServiceImpl;

@Configuration
public class Config {
    @Bean
    public ClientService clientService(CarRepository carRepository, SparePartRepository sparePartRepository, UserRepository userRepository, TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, CarOrderRepository carOrderRepository) {
        return new ClientServiceImpl(carRepository, userRepository, carOrderRepository, testDriveRepository, configuredCarOrderRepository, sparePartRepository);
    }

    @Bean
    public ManagerService managerService(CarRepository carRepository, UserRepository userRepository, TestDriveRepository testDriveRepository, CarOrderRepository carOrderRepository, ConfiguredCarOrderRepository configuredCarOrderRepository) {
        return new ManagerServiceImpl(carOrderRepository, testDriveRepository, carRepository, configuredCarOrderRepository, userRepository);
    }

    @Bean
    public WareHouseAdminService wareHouseAdminService(CarRepository carRepository, SparePartRepository sparePartRepository, UserRepository userRepository, ModelRepository modelRepository) {
        return new WareHouseAdminServiceImpl(carRepository, sparePartRepository, userRepository, modelRepository);
    }

    @Bean
    public AdminService adminService(CarRepository carRepository, SparePartRepository sparePartRepository, UserRepository userRepository, TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, CarOrderRepository carOrderRepository) {
        return new AdminServiceImpl(carRepository, sparePartRepository, carOrderRepository, testDriveRepository, userRepository, configuredCarOrderRepository);
    }
}
