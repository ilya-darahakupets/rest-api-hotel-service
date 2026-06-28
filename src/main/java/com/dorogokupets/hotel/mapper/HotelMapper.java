package com.dorogokupets.hotel.mapper;

import com.dorogokupets.hotel.dto.request.ArrivalTimeRequest;
import com.dorogokupets.hotel.dto.request.CreateHotelRequest;
import com.dorogokupets.hotel.dto.response.AddressResponse;
import com.dorogokupets.hotel.dto.response.ArrivalTimeResponse;
import com.dorogokupets.hotel.dto.response.ContactsResponse;
import com.dorogokupets.hotel.dto.response.HotelBriefResponse;
import com.dorogokupets.hotel.dto.response.HotelDetailResponse;
import com.dorogokupets.hotel.entity.Hotel;
import com.dorogokupets.hotel.entity.embeddable.Address;
import com.dorogokupets.hotel.entity.embeddable.ArrivalTime;
import com.dorogokupets.hotel.entity.embeddable.Contacts;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class HotelMapper {

    public Hotel toEntity(CreateHotelRequest request) {
        ArrivalTimeRequest arrivalTimeRequest = request.getArrivalTime();
        String checkIn = arrivalTimeRequest.getCheckIn();
        if (checkIn == null || checkIn.isBlank()) {
            checkIn = "14:00";
        }

        return Hotel.builder()
                .name(request.getName())
                .description(request.getDescription())
                .brand(request.getBrand())
                .address(Address.builder()
                        .houseNumber(request.getAddress().getHouseNumber())
                        .street(request.getAddress().getStreet())
                        .city(request.getAddress().getCity())
                        .country(request.getAddress().getCountry())
                        .postCode(request.getAddress().getPostCode())
                        .build())
                .contacts(Contacts.builder()
                        .phone(request.getContacts().getPhone())
                        .email(request.getContacts().getEmail())
                        .build())
                .arrivalTime(ArrivalTime.builder()
                        .checkIn(checkIn)
                        .checkOut(arrivalTimeRequest.getCheckOut())
                        .build())
                .build();
    }

    public HotelBriefResponse toBriefResponse(Hotel hotel) {
        return HotelBriefResponse.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .description(hotel.getDescription())
                .address(formatAddress(hotel.getAddress()))
                .phone(hotel.getContacts().getPhone())
                .build();
    }

    public List<HotelBriefResponse> toBriefResponseList(List<Hotel> hotels) {
        return hotels.stream().map(this::toBriefResponse).toList();
    }

    public HotelDetailResponse toDetailResponse(Hotel hotel) {
        Address address = hotel.getAddress();
        Contacts contacts = hotel.getContacts();
        ArrivalTime arrivalTime = hotel.getArrivalTime();

        List<String> amenities = hotel.getAmenities().stream()
                .map(amenity -> amenity.getName())
                .sorted(Comparator.naturalOrder())
                .toList();

        return HotelDetailResponse.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .description(hotel.getDescription())
                .brand(hotel.getBrand())
                .address(AddressResponse.builder()
                        .houseNumber(address.getHouseNumber())
                        .street(address.getStreet())
                        .city(address.getCity())
                        .country(address.getCountry())
                        .postCode(address.getPostCode())
                        .build())
                .contacts(ContactsResponse.builder()
                        .phone(contacts.getPhone())
                        .email(contacts.getEmail())
                        .build())
                .arrivalTime(ArrivalTimeResponse.builder()
                        .checkIn(arrivalTime.getCheckIn())
                        .checkOut(arrivalTime.getCheckOut())
                        .build())
                .amenities(amenities)
                .build();
    }

    public String formatAddress(Address address) {
        return String.format(
                "%d %s, %s, %s, %s",
                address.getHouseNumber(),
                address.getStreet(),
                address.getCity(),
                address.getPostCode(),
                address.getCountry());
    }
}
