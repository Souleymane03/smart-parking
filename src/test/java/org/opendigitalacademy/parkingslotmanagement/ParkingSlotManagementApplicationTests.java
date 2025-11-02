package org.opendigitalacademy.parkingslotmanagement;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.ApplicationModule;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@SpringBootTest
class ParkingSlotManagementApplicationTests {

    @Test
    void contextLoads() {
        ApplicationModules modules = ApplicationModules.of(ParkingSlotManagementApplication.class).verify();
        new Documenter(modules).writeDocumentation();
    }

}
