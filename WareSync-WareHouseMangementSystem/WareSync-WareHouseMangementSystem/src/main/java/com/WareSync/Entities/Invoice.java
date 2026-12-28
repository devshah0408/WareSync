package com.WareSync.Entities;
import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Invoices")
@AttributeOverride(name = "id",
        column = @Column(name = "Invoice_Id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude="booking")
public class Invoice extends BaseEntity {
	@NonNull
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Booking_Id",
            nullable = false, unique = true)
    private Booking booking;
	@NonNull
    @Column(name="InvoiceNumber", unique = true, nullable = false)
    private String invoiceNumber;
	@NonNull
	@Positive
    @Column( name="Amount",nullable = false)
    private Double amount;
	@NonNull
    @Column(name="IssueDate", nullable = false)
    private LocalDate issueDate;
	@NonNull
    @Enumerated(EnumType.STRING)
    @Column(name="InvoiceStatus", nullable = false)
    private InvoiceStatus invoiceStatus = InvoiceStatus.UNPAID;
}
