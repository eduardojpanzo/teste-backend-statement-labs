package com.statementlabs.parking.infrastructure.persistence.entity;

import com.statementlabs.parking.domain.model.Ticket;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidade JPA do ticket — vive na Infrastructure.
 */
@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TicketJpaEntity {

    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "license_plate", nullable = false)
    private String licensePlate;

    @Column(name = "spot_number", nullable = false)
    private Integer spotNumber;

    @Column(name = "check_in_time", nullable = false)
    private LocalDateTime checkInTime;

    @Column(name = "check_out_time")
    private LocalDateTime checkOutTime;

    @Column(name = "total_fare", precision = 10, scale = 2)
    private BigDecimal totalFare;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Ticket.Status status;


    public static TicketJpaEntity fromDomain(Ticket ticket) {
        return new TicketJpaEntity(
                ticket.getId(),
                ticket.getLicensePlate(),
                ticket.getSpotNumber(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime(),
                ticket.getTotalFare(),
                ticket.getStatus()
        );
    }

    public Ticket toDomain() {
        return new Ticket(
                this.id,
                this.licensePlate,
                this.spotNumber,
                this.checkInTime,
                this.checkOutTime,
                this.totalFare,
                this.status
        );
    }
}