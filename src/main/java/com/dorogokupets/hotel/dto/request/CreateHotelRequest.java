package com.dorogokupets.hotel.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateHotelRequest {

    @NotBlank
    private String name;

    private String description;

    @NotBlank
    private String brand;

    @NotNull
    @Valid
    private AddressRequest address;

    @NotNull
    @Valid
    private ContactsRequest contacts;

    @NotNull
    @Valid
    private ArrivalTimeRequest arrivalTime;
}
