package org.opendigitalacademy.parkingslotmanagement.event;

import java.time.LocalDateTime;

public record VehiculeExitedEvent(String vehicleNumber, LocalDateTime entryDate, LocalDateTime exitDate) {
}
