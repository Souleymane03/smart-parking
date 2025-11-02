package org.opendigitalacademy.parkingslotmanagement.billing;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillingTraceRepository extends JpaRepository<BillingTrace, Integer> {
}
