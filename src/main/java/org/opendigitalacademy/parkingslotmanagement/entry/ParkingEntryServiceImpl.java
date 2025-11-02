package org.opendigitalacademy.parkingslotmanagement.entry;

import org.opendigitalacademy.parkingslotmanagement.event.VehiculeEntredEvent;
import org.opendigitalacademy.parkingslotmanagement.event.VehiculeExitedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ParkingEntryServiceImpl implements ParkingEntryService {
    private final ParkingEntryRepository vehiculeEntryRepository;
    private final ApplicationEventPublisher publisher;

    public ParkingEntryServiceImpl(ParkingEntryRepository vehiculeEntryRepository, ApplicationEventPublisher publisher) {
        this.vehiculeEntryRepository = vehiculeEntryRepository;
        this.publisher = publisher;
    }

    @Override
    public void saveVehiculeEntry(String vehicleNumber) {
        this.vehiculeEntryRepository.findFirstByVehicleNumberAndActiveTrue(vehicleNumber).ifPresent(parkingEntry -> {throw new RuntimeException("Vehicle number already exists");});
        ParkingEntry vehiculeEntry = new ParkingEntry(null, true, vehicleNumber, LocalDateTime.now(), null);
        this.vehiculeEntryRepository.save(vehiculeEntry);
        this.publisher.publishEvent(new VehiculeEntredEvent(vehicleNumber, vehiculeEntry.getEntryDate()));
    }

    @Override
    public void processVehiculeExit(String vehicleNumber) {
        ParkingEntry parkingEntry = this.vehiculeEntryRepository.findFirstByVehicleNumberAndActiveTrue(vehicleNumber).orElseThrow(() -> new RuntimeException("Vehicle number not found"));
        parkingEntry.setActive(false);
        parkingEntry.setExitDate(LocalDateTime.now());
        this.vehiculeEntryRepository.save(parkingEntry);
        this.publisher.publishEvent(new VehiculeExitedEvent(vehicleNumber, parkingEntry.getEntryDate(), parkingEntry.getExitDate()));
    }

}
