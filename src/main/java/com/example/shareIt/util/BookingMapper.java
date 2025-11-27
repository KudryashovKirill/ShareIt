package com.example.shareIt.util;

import com.example.shareIt.dto.bookingDto.BookingInputDto;
import com.example.shareIt.dto.bookingDto.BookingOutputDto;
import com.example.shareIt.model.Booking;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring", uses = {UserMapper.class, ItemMapper.class})
public interface BookingMapper {
    Booking toEntity(BookingInputDto dto);

    BookingOutputDto toDto(Booking booking);

    List<BookingOutputDto> toDtoList(List<Booking> bookings);

}
