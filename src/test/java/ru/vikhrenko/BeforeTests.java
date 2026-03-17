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
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.service.AdminServiceImpl;
import ru.vikhrenko.core.service.ClientServiceImpl;
import ru.vikhrenko.core.service.ManagerServiceImpl;
import ru.vikhrenko.core.service.WareHouseAdminServiceImpl;

import java.util.Optional;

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
    private UserRepository userRepository;
    @Mock
    @Getter
    private CarOrderRepository carOrderRepository;
    @Mock
    @Getter
    private ConfiguredCarOrderRepository configuredCarOrderRepository;
    @Mock
    @Getter
    private TestDriveRepository testDriveRepository;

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
        clientService = new ClientServiceImpl(carRepository, userRepository, carOrderRepository, testDriveRepository, configuredCarOrderRepository, sparePartRepository);
        managerService = new ManagerServiceImpl(carOrderRepository, testDriveRepository, carRepository, configuredCarOrderRepository, userRepository);
        wareHouseAdminService = new WareHouseAdminServiceImpl(carRepository, sparePartRepository, userRepository, modelRepository);
        adminService = new AdminServiceImpl(carRepository, sparePartRepository, carOrderRepository, testDriveRepository, userRepository, configuredCarOrderRepository);

        Mockito.when(userRepository.find(content.getUUID(Role.CLIENT))).thenReturn(Optional.ofNullable(content.getUser(Role.CLIENT)));
        Mockito.when(userRepository.find(content.getUUID(Role.MANAGER))).thenReturn(Optional.ofNullable(content.getUser(Role.MANAGER)));
        Mockito.when(userRepository.find(content.getUUID(Role.WARE_HOUSE_ADMIN))).thenReturn(Optional.ofNullable(content.getUser(Role.WARE_HOUSE_ADMIN)));
        Mockito.when(userRepository.find(content.getUUID(Role.ADMIN))).thenReturn(Optional.ofNullable(content.getUser(Role.ADMIN)));

        clientService.authorize(content.getUUID(Role.CLIENT));
        managerService.authorize(content.getUUID(Role.MANAGER));
        wareHouseAdminService.authorize(content.getUUID(Role.WARE_HOUSE_ADMIN));
        adminService.authorize(content.getUUID(Role.ADMIN));
    }
}
