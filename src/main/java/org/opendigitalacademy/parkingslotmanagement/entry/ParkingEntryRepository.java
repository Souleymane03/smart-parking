package org.opendigitalacademy.parkingslotmanagement.entry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingEntryRepository extends JpaRepository<ParkingEntry, Integer> {
    Optional<ParkingEntry> findFirstByVehicleNumberAndActiveTrue(String vehicleNumber);

}
