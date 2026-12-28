package com.WareSync.Entities;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "WareHouses")
@AttributeOverride(name = "id", column = @Column(name = "WareHouse_Id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude="owner")
public class Warehouse extends BaseEntity {
    @NonNull
    @ManyToOne
    @JoinColumn(name = "Owner_Id", nullable = false)
    private User owner;
    @NonNull
    @Column(name = "FullName" , nullable = false)
    private String name;
    
    @Column(name="Description" , length = 500 )
    private String description;
    @NonNull
    @Column(name="Address" , nullable = false)
    private String address;
    @NonNull
    @Column(name="City" , nullable = false)
    private String city;
    @NonNull
    @Pattern(regexp = "\\d{6}", message = "Invalid pincode")
    @Column(name="PinCode" , nullable = false)
    private String pincode;
    @NonNull 
    @Positive
    @Column(name="TotalArea" , nullable=false)
    private Double totalArea;
    @NonNull
    @Column(name="Facilities")
    private String facilities;
    @NonNull
    @Column(name="WareHouseImageUrl" ) //nullable=false
    private String imageUrl;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;
}