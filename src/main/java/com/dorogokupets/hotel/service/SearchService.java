package com.dorogokupets.hotel.service;

import com.dorogokupets.hotel.dto.response.HotelBriefResponse;
import com.dorogokupets.hotel.entity.Hotel;
import com.dorogokupets.hotel.mapper.HotelMapper;
import com.dorogokupets.hotel.repository.HotelRepository;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SearchService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    public List<HotelBriefResponse> search(
            String name, String brand, String city, String country, List<String> amenities) {

        String firstAmenity = extractFirstAmenity(amenities);
        List<Hotel> hotels = hotelRepository.search(name, brand, city, country, firstAmenity);

        if (amenities != null && amenities.size() > 1) {
            for (int i = 1; i < amenities.size(); i++) {
                String amenity = amenities.get(i);
                if (!StringUtils.hasText(amenity)) {
                    continue;
                }

                Set<Long> hotelIdsWithAmenity = hotelRepository.search(null, null, null, null, amenity.trim())
                        .stream()
                        .map(Hotel::getId)
                        .collect(Collectors.toSet());

                hotels = hotels.stream()
                        .filter(hotel -> hotelIdsWithAmenity.contains(hotel.getId()))
                        .toList();
            }
        }

        return hotelMapper.toBriefResponseList(hotels);
    }

    private String extractFirstAmenity(List<String> amenities) {
        if (amenities == null || amenities.isEmpty()) {
            return null;
        }
        String first = amenities.get(0);
        return StringUtils.hasText(first) ? first.trim() : null;
    }
}
