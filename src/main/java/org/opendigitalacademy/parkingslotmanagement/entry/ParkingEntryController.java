package org.opendigitalacademy.parkingslotmanagement.entry;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parking")
public class ParkingEntryController {
    private final ParkingEntryService parkingEntryService;
    public ParkingEntryController(ParkingEntryService parkingEntryService) {
        this.parkingEntryService = parkingEntryService;
    }

    @PostMapping("/entry")
    public void saveVehiculeEntry(String vehicleNumber) {
        parkingEntryService.saveVehiculeEntry(vehicleNumber);
    }

    @PostMapping("/exit")
    public void processVehiculeExit(String vehicleNumber) {
        parkingEntryService.processVehiculeExit(vehicleNumber);
    }

}
