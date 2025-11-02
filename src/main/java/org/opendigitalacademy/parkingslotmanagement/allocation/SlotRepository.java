package org.opendigitalacademy.parkingslotmanagement.allocation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Integer> {
    Optional<Slot> findFirstByVehicleNumberNotAndAvailableTrue(String vehiculeNumber);
}
