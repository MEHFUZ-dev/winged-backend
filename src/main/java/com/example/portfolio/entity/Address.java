package com.example.portfolio.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "employee")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Street is required")
    @Size(min = 3, max = 150, message = "Street must be 3 to 150 characters")
    private String street;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 50, message = "City must be 2 to 50 characters")
    private String city;

    @NotBlank(message = "State is required")
    @Size(min = 2, max = 50, message = "State must be 2 to 50 characters")
    private String state;

    @NotBlank(message = "Country is required")
    @Size(min = 2, max = 50, message = "Country must be 2 to 50 characters")
    private String country;

    @NotBlank(message = "PinCode is required")
    @Pattern(regexp = "[0-9]{6}", message = "PinCode must be 6 digits")
    private String pinCode;

    @OneToOne(mappedBy = "address")
    @JsonBackReference
    private Employee employee;
}
