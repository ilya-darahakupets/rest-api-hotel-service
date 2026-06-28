package com.dorogokupets.hotel.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelBriefResponse {

    private Long id;
    private String name;
    private String description;
    private String address;
    private String phone;
}
