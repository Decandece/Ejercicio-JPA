package com.ejercicoVehiculo.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false , unique = true)
    private String email;

    @Column(nullable = false , unique = true)
    private String phone;

    @OneToOne
    @JoinColumn(name = "driver_license_id", referencedColumnName = "id")
    private DriverLicense driverLicense;

    @OneToMany(mappedBy = "user")
    private Set<Reservation> reservations;

}
