package com.statementlabs.parking.infrastructure.persistence.entity;

import com.statementlabs.parking.domain.model.Spot;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidade JPA da vaga — vive na Infrastructure.
 * Separada da entidade de Domain para não contaminar o núcleo com anotações JPA.
 */
@Entity
@Table(name = "spots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SpotJpaEntity {

    @Id
    @Column(name = "number")
    private Integer number;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Spot.Status status;


    public static SpotJpaEntity fromDomain(Spot spot) {
        return new SpotJpaEntity(spot.getNumber(), spot.getStatus());
    }

    public Spot toDomain() {
        Spot spot = new Spot(this.number);
        if (this.status == Spot.Status.OCCUPIED) {
            spot.occupy();
        }
        return spot;
    }
}