package org.opendigitalacademy.parkingslotmanagement.billing;

import org.opendigitalacademy.parkingslotmanagement.event.VehiculeExitedEvent;
import org.springframework.context.event.EventListener;

import java.time.Duration;

public class BillingServiceImpl implements BillingService{
    private final BillingTraceRepository billingTraceRepository;

    public BillingServiceImpl(BillingTraceRepository billingTraceRepository) {
        this.billingTraceRepository = billingTraceRepository;
    }

    @EventListener
    @Override
    public void handleBillOnVehiculeExit(VehiculeExitedEvent event) {
        Duration duration = Duration.between(event.entryDate(), event.exitDate());
        Double amount = duration.toMinutes() * 0.1;
        this.billingTraceRepository.save(new BillingTrace(null, event.vehicleNumber(), amount, event.exitDate()));
        System.out.println("Bill for vehicle number " + event.vehicleNumber() + " has been sent");
    }
}
