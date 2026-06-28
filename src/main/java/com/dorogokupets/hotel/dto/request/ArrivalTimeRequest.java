package com.dorogokupets.hotel.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArrivalTimeRequest {

    private String checkIn = "14:00";

    private String checkOut;
}
