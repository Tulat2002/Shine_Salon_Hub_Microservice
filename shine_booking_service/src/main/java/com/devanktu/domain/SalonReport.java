package com.devanktu.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Data
public class SalonReport {

    private Long salonId;

    private String salonName;

    private int totalEarnings;

    private Integer totalBookings;

    private Integer cancelledBookings;

    private Double totalRefund;

}
