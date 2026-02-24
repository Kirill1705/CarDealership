package ru.vikhrenko;

import ru.vikhrenko.core.car.parts.*;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.service.AdminServiceImpl;
import ru.vikhrenko.core.service.ClientServiceImpl;
import ru.vikhrenko.core.service.ManagerServiceImpl;
import ru.vikhrenko.core.service.WareHouseAdminServiceImpl;
import ru.vikhrenko.infrastructure.inmemory.repository.*;

import java.util.List;

public class TestContext {
    private final ClientService clientService;
    private final ManagerService managerService;
    private final WareHouseAdminService wareHouseAdminService;
    private final AdminService adminService;

    public TestContext() {
        CarOrderRepository carOrderRepository = new CarOrderRepositoryImpl();
        CarRepository carRepository = new CarRepositoryImpl();
        ClientRepository clientRepository = new ClientRepositoryImpl();
        ManagerRepository managerRepository = new ManagerRepositoryImpl();
        SparePartRepository sparePartRepository = new SparePartRepositoryImpl();
        TestDriveRepository testDriveRepository = new TestDriveOrderRepositoryImpl();
        ConfiguredCarOrderRepository configuredCarOrderRepository = new ConfiguredCarOrderRepositoryImpl();
        clientService = new ClientServiceImpl(carRepository, clientRepository, managerRepository, carOrderRepository, testDriveRepository, configuredCarOrderRepository, sparePartRepository);
        managerService = new ManagerServiceImpl(carOrderRepository, testDriveRepository, carRepository, configuredCarOrderRepository);
        wareHouseAdminService = new WareHouseAdminServiceImpl(carRepository, sparePartRepository);
        adminService = new AdminServiceImpl(carRepository, sparePartRepository, carOrderRepository, testDriveRepository, clientRepository, managerRepository, configuredCarOrderRepository);
        fill();
    }

    private void fill() {
        wareHouseAdminService.addCar(new CarDto("PETROL", 10, 10, "UNIVERSAL", "BACK",
                "AUTOMATIC", "GRAY", new ModelDto("Renault", "Capture"), 90));
        wareHouseAdminService.addCar(new CarDto("ELECTRICITY", 200, 100, "SEDAN", "FULL",
                "MECHANIC", "BLUE", new ModelDto("Spades", "Ace"), 620));
        wareHouseAdminService.addCar(new CarDto("PETROL", 10, 1, "UNIVERSAL", "FRONT",
                "AUTOMATIC", "GRAY", new ModelDto("Diamonds", "King"), 1440));
        adminService.addClient("c0");
        adminService.addClient("c1");
        adminService.addManager("m0");
        adminService.addManager("m1");
        wareHouseAdminService.addSparePart(new SparePartDto(
                "WHEELS",
                "3NT",
                -400,
                List.of(new ModelDto("Spades", "Ace"), new ModelDto("Diamonds", "King"))
        ));
        wareHouseAdminService.addSparePart(new SparePartDto(
                "STEERING_WHEEL",
                "7NT",
                2220,
                List.of(new ModelDto("Spades", "Ace"), new ModelDto("Renault", "Capture"))
        ));
    }

    public ClientService getClientService() {
        return clientService;
    }

    public ManagerService getManagerService() {
        return managerService;
    }

    public WareHouseAdminService getWareHouseAdminService() {
        return wareHouseAdminService;
    }

    public AdminService getAdminService() {
        return adminService;
    }
}
