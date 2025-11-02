package org.opendigitalacademy.parkingslotmanagement.notification;

import org.opendigitalacademy.parkingslotmanagement.event.VehiculeEntredEvent;
import org.opendigitalacademy.parkingslotmanagement.event.VehiculeExitedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService{

    @EventListener
    @Override
    public void notificationOnVehicleEntry(VehiculeEntredEvent event) {
        System.out.println("Notification sent for vehicle number " + event.vehicleNumber() + " at " + event.entryDate() + ". Welcome");
    }

    @EventListener
    @Override
    public void notifyOnVehicleExit(VehiculeExitedEvent event) {
        System.out.println("Notification sent for vehicle number " + event.vehicleNumber() + " at " + event.exitDate() + ". Goodbye");
    }
}
