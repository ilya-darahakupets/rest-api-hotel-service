package com.dorogokupets.hotel.service;

import com.dorogokupets.hotel.dto.request.CreateHotelRequest;
import com.dorogokupets.hotel.dto.response.HotelBriefResponse;
import com.dorogokupets.hotel.dto.response.HotelDetailResponse;
import com.dorogokupets.hotel.entity.Amenity;
import com.dorogokupets.hotel.entity.Hotel;
import com.dorogokupets.hotel.exception.HotelNotFoundException;
import com.dorogokupets.hotel.mapper.HotelMapper;
import com.dorogokupets.hotel.repository.AmenityRepository;
import com.dorogokupets.hotel.repository.HotelRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    private final AmenityRepository amenityRepository;
    private final HotelMapper hotelMapper;

    @Transactional(readOnly = true)
    public List<HotelBriefResponse> getAll() {

        return hotelMapper.toBriefResponseList(
                hotelRepository.findAll()
        );
    }

    @Transactional(readOnly = true)
    public HotelDetailResponse getById(Long id) {

        return hotelMapper.toDetailResponse(
                getHotel(id)
        );
    }

    @Transactional
    public HotelBriefResponse create(CreateHotelRequest request) {

        Hotel hotel = hotelMapper.toEntity(request);

        hotel = hotelRepository.save(hotel);

        return hotelMapper.toBriefResponse(hotel);
    }

    @Transactional
    public void addAmenities(Long id, List<String> amenityNames) {

        if (amenityNames == null || amenityNames.isEmpty()) {
            return;
        }

        Hotel hotel = getHotel(id);

        for (String name : amenityNames) {

            if (name == null || name.isBlank()) {
                continue;
            }

            Amenity amenity = amenityRepository
                    .findByNameIgnoreCase(name.trim())
                    .orElseGet(() ->
                            amenityRepository.save(
                                    Amenity.builder()
                                            .name(name.trim())
                                            .build()));

            hotel.getAmenities().add(amenity);
        }

        hotelRepository.save(hotel);
    }

    private Hotel getHotel(Long id) {

        return hotelRepository.findById(id)
                .orElseThrow(() ->
                        new HotelNotFoundException(id));
    }

}