package org.opendigitalacademy.parkingslotmanagement.allocation;

import org.opendigitalacademy.parkingslotmanagement.event.VehiculeEntredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class SlotAllocationServiceImpl implements SlotAllocationService{
    private final SlotRepository slotRepository;

    public SlotAllocationServiceImpl(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @EventListener
    @Override
    public void handleVehiculeEntry(VehiculeEntredEvent vehiculeEntredEvent) {
        Slot slot = this.slotRepository.findFirstByVehicleNumberNotAndAvailableTrue(vehiculeEntredEvent.vehicleNumber()).orElseThrow(
                () -> new RuntimeException("No available slot found for vehicle number " + vehiculeEntredEvent.vehicleNumber())
        );
        slot.setAvailable(false);
        slot.setVehicleNumber(vehiculeEntredEvent.vehicleNumber());
        this.slotRepository.save(slot);
        System.out.println("Slot allocated for vehicle number " + vehiculeEntredEvent.vehicleNumber());
    }
}
