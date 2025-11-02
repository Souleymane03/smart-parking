package org.opendigitalacademy.parkingslotmanagement.notification;

import org.opendigitalacademy.parkingslotmanagement.event.VehiculeEntredEvent;
import org.opendigitalacademy.parkingslotmanagement.event.VehiculeExitedEvent;
import org.springframework.context.event.EventListener;

public interface NotificationService {
    @EventListener
    void notificationOnVehicleEntry(VehiculeEntredEvent event);

    @EventListener
    void notifyOnVehicleExit(VehiculeExitedEvent event);
}
