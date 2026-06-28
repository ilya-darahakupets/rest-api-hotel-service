package com.dorogokupets.hotel.service;

import com.dorogokupets.hotel.exception.InvalidHistogramParamException;
import com.dorogokupets.hotel.repository.HotelRepository;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class HistogramService {

    private final HotelRepository repository;

    public Map<String, Long> getHistogram(String param) {

        List<Object[]> rows =
                switch (param.toLowerCase()) {
                    case "brand" -> repository.countByBrand();
                    case "city" -> repository.countByCity();
                    case "country" -> repository.countByCountry();
                    case "amenities" -> repository.countByAmenities();
                    default -> throw new InvalidHistogramParamException(param);
                };

        Map<String, Long> result = new LinkedHashMap<>();

        for (Object[] row : rows) {
            result.put((String) row[0], ((Number) row[1]).longValue());
        }

        return result;
    }
}
