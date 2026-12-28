package com.WareSync.Entities;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Bookings")
@AttributeOverride(name = "id",
        column = @Column(name = "Booking_Id"))
@Getter
@Setter
@NoArgsConstructor
public class Booking extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Customer_Id", nullable = false)
    private User customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Unit_Id", nullable = false)
    private StorageUnit storageUnit;

    @Column(name="StartDate" , nullable = false)
    private LocalDate startDate;
    
    
    @Column(name="EndDate",nullable = false)
    private LocalDate endDate;
    
    
    @Column(name="BookingDate",nullable = false)
    private LocalDateTime bookingDate;
    

    @Column( name="PricePerDay",nullable = false)
    private Double dailyRate;

    
    @Column(name="TotalAmount" ,  nullable = false)
    private Double totalAmount;

    @Column(name="goodDescription" , nullable = false)
    private String goodsDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus = BookingStatus.PENDING;
   
    @Column(name = "ExpireDate",nullable = false)
    private LocalDateTime expiresAt;
}
