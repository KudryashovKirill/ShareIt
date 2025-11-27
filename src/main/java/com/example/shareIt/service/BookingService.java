package com.example.shareIt.service;

import com.example.shareIt.dto.bookingDto.BookingInputDto;
import com.example.shareIt.dto.bookingDto.BookingOutputDto;
import com.example.shareIt.model.Booking;
import com.example.shareIt.model.Status;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BookingService {
    BookingOutputDto create(BookingInputDto dto, Long xSharerUserId);

    BookingOutputDto approve(Long bookingId, Long userId, Boolean approved);

    BookingOutputDto getBookingByBooker(Long bookingId, Long userId);

    List<BookingOutputDto> getAllUsersBookings(Long userId);
}
