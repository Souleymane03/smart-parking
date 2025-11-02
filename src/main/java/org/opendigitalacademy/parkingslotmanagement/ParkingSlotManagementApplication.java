package org.opendigitalacademy.parkingslotmanagement;

import org.opendigitalacademy.parkingslotmanagement.allocation.SlotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ParkingSlotManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParkingSlotManagementApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(SlotRepository slotRepository) {
        return args -> {
            if (slotRepository.count() > 0) {
                slotRepository.save(new org.opendigitalacademy.parkingslotmanagement.allocation.Slot(null, null, true, "A1"));
                slotRepository.save(new org.opendigitalacademy.parkingslotmanagement.allocation.Slot(null, null, true, "A2"));
                slotRepository.save(new org.opendigitalacademy.parkingslotmanagement.allocation.Slot(null, null, true, "B1"));
                slotRepository.save(new org.opendigitalacademy.parkingslotmanagement.allocation.Slot(null, null, true, "C1"));
            }
        };
    }
}
