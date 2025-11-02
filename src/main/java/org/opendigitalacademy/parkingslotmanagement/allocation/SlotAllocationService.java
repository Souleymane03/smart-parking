package org.opendigitalacademy.parkingslotmanagement.allocation;

import org.opendigitalacademy.parkingslotmanagement.event.VehiculeEntredEvent;
import org.springframework.context.event.EventListener;

public interface SlotAllocationService {

    @EventListener
    void handleVehiculeEntry(VehiculeEntredEvent vehiculeEntredEvent);
}
