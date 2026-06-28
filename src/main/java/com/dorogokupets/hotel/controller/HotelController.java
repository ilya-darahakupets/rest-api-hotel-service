package com.dorogokupets.hotel.controller;

import com.dorogokupets.hotel.dto.request.CreateHotelRequest;
import com.dorogokupets.hotel.dto.response.HotelBriefResponse;
import com.dorogokupets.hotel.dto.response.HotelDetailResponse;
import com.dorogokupets.hotel.service.HotelService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @GetMapping
    public List<HotelBriefResponse> getAll() {

        return hotelService.getAll();
    }

    @GetMapping("/{id}")
    public HotelDetailResponse getById(
            @PathVariable Long id) {

        return hotelService.getById(id);
    }

    @PostMapping
    public ResponseEntity<HotelBriefResponse> create(
            @Valid
            @RequestBody
            CreateHotelRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(hotelService.create(request));
    }

    @PostMapping("/{id}/amenities")
    public ResponseEntity<Void> addAmenities(
            @PathVariable Long id,
            @RequestBody List<String> amenities) {

        hotelService.addAmenities(id, amenities);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

}