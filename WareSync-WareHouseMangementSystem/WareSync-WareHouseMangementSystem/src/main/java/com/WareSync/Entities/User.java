package com.WareSync.Entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Users")
@AttributeOverride(name = "id", column = @Column(name = "user_id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude = "password")
public class User extends BaseEntity {
    @NonNull
    @Column(nullable = false)
    private String name;
    
    
    @NonNull
    @Email
    @Column(unique = true, nullable = false)
    private String email;
    
    
    @NonNull
//    @NotBlank(message = "Password is required")
//    @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
//    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
//        message = "Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character")
    @Column(name = "password", nullable = false)
    private String password;
    
    
    @NonNull
////    @NotBlank(message = "Phone number is required")
////    @Pattern(
//        regexp = "^(\\+91[\\-\\s]?)?[6-9]\\d{9}$",
//        message = "Invalid Indian mobile number format")
    @Column(length = 15, nullable = false)
    private String phone;
    
    
    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;

}
