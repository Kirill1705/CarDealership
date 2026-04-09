package ru.vikhrenko;

import lombok.Getter;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.service.AdminServiceImpl;
import ru.vikhrenko.core.service.ClientServiceImpl;
import ru.vikhrenko.core.service.ManagerServiceImpl;
import ru.vikhrenko.core.service.WareHouseAdminServiceImpl;

import java.util.Optional;
import java.util.UUID;

public class BeforeTests {
    @Mock
    @Getter
    private CarRepository carRepository;
    @Mock
    @Getter
    private ModelRepository modelRepository;
    @Mock
    @Getter
    private SparePartRepository sparePartRepository;
    @Mock
    @Getter
    private CarOrderRepository carOrderRepository;
    @Mock
    @Getter
    private ConfiguredCarOrderRepository configuredCarOrderRepository;
    @Mock
    @Getter
    private TestDriveRepository testDriveRepository;
    @Mock
    @Getter
    private RoleManager roleManager;

    @Getter
    private final ClientService clientService;
    @Getter
    private final ManagerService managerService;
    @Getter
    private final WareHouseAdminService wareHouseAdminService;
    @Getter
    private final AdminService adminService;

    @Getter
    private final TestContent content;

    public BeforeTests() {
        content = new TestContent();
        MockitoAnnotations.openMocks(this);
        clientService = new ClientServiceImpl(carRepository, carOrderRepository, testDriveRepository, configuredCarOrderRepository, sparePartRepository, roleManager);
        managerService = new ManagerServiceImpl(carOrderRepository, testDriveRepository, carRepository, configuredCarOrderRepository, roleManager);
        wareHouseAdminService = new WareHouseAdminServiceImpl(carRepository, sparePartRepository, modelRepository);
        adminService = new AdminServiceImpl(carRepository, sparePartRepository, carOrderRepository, testDriveRepository, configuredCarOrderRepository);
        Mockito.when(roleManager.getUserId()).thenReturn(UUID.randomUUID());
    }
}
