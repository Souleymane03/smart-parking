package org.opendigitalacademy.parkingslotmanagement.entry;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicule_entry")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ParkingEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Boolean active;
    private String vehicleNumber;
    private LocalDateTime entryDate;
    private LocalDateTime exitDate;

}
