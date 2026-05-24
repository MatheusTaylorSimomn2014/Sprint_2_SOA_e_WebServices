package com.ford.vinservice.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleDTO {

    @NotBlank(message = "VIN é obrigatório")
    @jakarta.validation.constraints.Size(min = 17, max = 17, message = "VIN deve ter exatamente 17 caracteres")
    private String vin;

    @NotNull(message = "ID do cliente é obrigatório")
    private Long customerId;

    private String make;

    private String model;

    private Integer year;

    private Integer mileage;

    private String color;

    private String engineType;

    private String transmission;

    private LocalDate lastServiceDate;

    private LocalDate nextServiceDate;

    private String warrantyStatus;

    private LocalDate warrantyExpiryDate;
}
