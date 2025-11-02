package org.opendigitalacademy.parkingslotmanagement.entry;

public interface ParkingEntryService {
    void saveVehiculeEntry(String vehicleNumber);
    void processVehiculeExit(String vehicleNumber);
}
