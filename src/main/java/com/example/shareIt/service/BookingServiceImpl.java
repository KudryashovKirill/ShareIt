package com.example.shareIt.service;

import com.example.shareIt.dto.bookingDto.BookingInputDto;
import com.example.shareIt.dto.bookingDto.BookingOutputDto;
import com.example.shareIt.model.Booking;
import com.example.shareIt.model.Item;
import com.example.shareIt.model.Status;
import com.example.shareIt.model.User;
import com.example.shareIt.repository.BookingRepositoryJpa;
import com.example.shareIt.repository.ItemRepositoryJpa;
import com.example.shareIt.repository.UserRepositoryJpa;
import com.example.shareIt.util.BookingMapper;
import com.example.shareIt.util.ItemMapper;
import com.example.shareIt.util.exception.IllegalItemException;
import com.example.shareIt.util.exception.IllegalOwnerException;
import com.example.shareIt.util.exception.MyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepositoryJpa bookingRepositoryJpa;
    private final UserRepositoryJpa userRepositoryJpa;
    private final ItemRepositoryJpa itemRepositoryJpa;
    private final BookingMapper bookingMapper;
    private final ItemMapper itemMapper;

    @Autowired
    public BookingServiceImpl(BookingRepositoryJpa bookingRepositoryJpa,
                              UserRepositoryJpa userRepositoryJpa,
                              BookingMapper bookingMapper,
                              ItemRepositoryJpa itemRepositoryJpa,
                              ItemMapper itemMapper) {
        this.bookingRepositoryJpa = bookingRepositoryJpa;
        this.userRepositoryJpa = userRepositoryJpa;
        this.bookingMapper = bookingMapper;
        this.itemRepositoryJpa = itemRepositoryJpa;
        this.itemMapper = itemMapper;
    }

    @Override
    public BookingOutputDto create(BookingInputDto dto, Long xSharerUserId) {
        User user = userRepositoryJpa.findById(xSharerUserId)
                .orElseThrow(() -> new IllegalOwnerException("no user found"));
        Item item = itemRepositoryJpa.findById(dto.getItemId())
                .orElseThrow(() -> new MyException("no item found by id"));
        if (!item.getAvailable()) {
            throw new IllegalItemException("item is not available for booking");
        }
        if (dto.getStart().isAfter(dto.getEnd()) || dto.getStart().equals(dto.getEnd())) {
            throw new IllegalArgumentException("start time must be before end time");
        }
        Booking booking = bookingMapper.toEntity(dto);
        booking.setBooker(user);
        booking.setItem(item);
        booking.setStatus(Status.WAITING);
        bookingRepositoryJpa.save(booking);
        return bookingMapper.toDto(booking);
    }

    @Override
    public BookingOutputDto approve(Long bookingId, Long userId, Boolean approved) {
        Booking booking = bookingRepositoryJpa.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("no booking found by id"));
        if (!booking.getItem().getOwner().getId().equals(userId)) {
            throw new IllegalArgumentException("wrong owner for approving booking");
        }
        if (!booking.getStatus().equals(Status.WAITING)) {
            throw new IllegalArgumentException("status has to be waiting");
        }
        if (!approved) {
            booking.setStatus(Status.REJECTED);
        }
        booking.setStatus(Status.APPROVED);
        return bookingMapper.toDto(booking);
    }

    @Override
    public BookingOutputDto getBookingByBooker(Long bookingId, Long userId) {
        Booking booking = bookingRepositoryJpa.findById(bookingId)
                .orElseThrow(() -> new MyException("no booking found by id"));
        if (!booking.getBooker().getId().equals(userId)) {
            throw new IllegalArgumentException("user is not owner of booking");
        }
        return bookingMapper.toDto(booking);
    }


    @Override
    public List<BookingOutputDto> getAllUsersBookings(Long userId) {
        if (userRepositoryJpa.findById(userId).isEmpty()) {
            throw new MyException("no user found by id");
        }
        return bookingRepositoryJpa.findAll()
                .stream()
                .filter(booking -> booking.getBooker().getId().equals(userId))
                .map(bookingMapper::toDto)
                .toList();
    }
}
