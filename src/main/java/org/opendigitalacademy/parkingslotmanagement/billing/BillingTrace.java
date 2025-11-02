package org.opendigitalacademy.parkingslotmanagement.billing;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "billing_trace")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BillingTrace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String vehicleNumber;
    private Double amount;
    private LocalDateTime billingDate;
}
