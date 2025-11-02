package org.opendigitalacademy.parkingslotmanagement.event;

import java.time.LocalDateTime;

public record VehiculeEntredEvent(String vehicleNumber, LocalDateTime entryDate) {
}
