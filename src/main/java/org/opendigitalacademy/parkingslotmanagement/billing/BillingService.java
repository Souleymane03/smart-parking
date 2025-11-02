package org.opendigitalacademy.parkingslotmanagement.billing;

import org.opendigitalacademy.parkingslotmanagement.event.VehiculeExitedEvent;
import org.springframework.context.event.EventListener;

public interface BillingService {
    @EventListener
    void handleBillOnVehiculeExit(VehiculeExitedEvent event);
}
