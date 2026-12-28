package com.WareSync.Entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Storage_Units",
        uniqueConstraints = @UniqueConstraint(
        columnNames = {"Warehouse_Id", "Unit_Number"}))

@AttributeOverride(name = "id", column = @Column(name = "Unit_Id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude="warehouse")

public class StorageUnit extends BaseEntity {
	
	@NonNull
    @ManyToOne
    @JoinColumn(name = "Warehouse_Id", nullable = false)
    private Warehouse warehouse;
	
	
	@NonNull
    @Column(name = "Unit_Number", nullable = false)
    private String unitNumber;
	
	
	@NonNull
    @Column(name="Area" , nullable = false)
    private Double area;
    
	
	@NonNull
    @Enumerated(EnumType.STRING)
    private StorageType storageType;
	
	
	@NonNull
    @Column( name="PricePerDay",nullable = false)
    private Double pricePerDay;
	
	
	@NonNull
    @Column(name="MaxWeight" , nullable=false)
    private Double maxWeight;
	
	
	
    @Column(name="Description",length=500)
    private String description;
    
	
	@NonNull
	@Column(name="StorageImageUrl" , nullable=false)
    private String imageUrl;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;
}