package org.example.environement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.environement.dto.travellogs.TravelLogDtoResponse;
import org.example.environement.entity.enums.TravelMode;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class TravelLog {
    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false)
    private double distanceKm;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TravelMode mode;

    private double estimatedCo2Kg;

    @ManyToOne
    @JoinColumn(name = "observation_id")
    private Observation observation;

    public void calculateCO2() {
        double factor;
        // simple emission factors (kg CO2 per km)
        switch (mode) {
            case WALKING, BIKE -> factor = 0.0;
            case TRAIN -> factor = 0.03; // approx
            case BUS -> factor = 0.11;
            case CAR -> factor = 0.22;
            case PLANE -> factor = 0.259;
            default -> factor = 0.0;
        }
        this.estimatedCo2Kg = distanceKm * factor;
    }

    public TravelLogDtoResponse entityToDto() {
        return TravelLogDtoResponse.builder()
                .id(this.id)
                .distanceKm(this.distanceKm)
                .mode(this.mode.toString())
                .estimatedCo2Kg(this.estimatedCo2Kg)
                .build();
    }
}
