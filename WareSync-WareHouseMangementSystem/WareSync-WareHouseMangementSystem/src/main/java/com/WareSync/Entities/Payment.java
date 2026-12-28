package com.WareSync.Entities;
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
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Payments")
@AttributeOverride(name = "id",
        column = @Column(name = "Payment_Id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Payment extends BaseEntity {
	
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Invoice_Id", nullable = false)
    private Invoice invoice;
    @NonNull
    @Column(name="GateWayOrderId" , nullable=false)
    private String gatewayOrderId;
    @NonNull
    @Column(name="TransactionId",unique = true , nullable=false)
    private String transactionId;
    @NonNull
    @Column(name="Amount", nullable = false)
    private Double  amount;
    @NonNull
    @Column(name="PaymentDate" , nullable=false)
    private LocalDateTime paymentDate;
    @NonNull
    @Column(name="PaymentMethod" , nullable=false)
    private String paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus= PaymentStatus.PENDING ;
}
