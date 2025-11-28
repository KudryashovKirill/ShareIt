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
import jakarta.transaction.Transactional;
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

    @Transactional
    @Override
    public BookingOutputDto create(BookingInputDto dto, Long userId) {
        validateBookingDto(dto);

        User user = checkUserIsInTable(userId);
        Item item = checkItemIsInTable(dto);
        isAvailableItem(item);
        checkBookerIsNotOwner(item, userId);

        Booking booking = bookingMapper.toEntity(dto);
        booking.setBooker(user);
        booking.setItem(item);
        booking.setStatus(Status.WAITING);
        bookingRepositoryJpa.save(booking);
        return bookingMapper.toDto(booking);
    }

    @Transactional
    @Override
    public BookingOutputDto approve(Long bookingId, Long userId, Boolean approved) {
        Booking booking = checkBookingIsInTable(bookingId);
        validateUserForApprovingBooking(booking, userId);
        validateBookingStatusForApprove(booking, userId);
//        isOverlapping(booking);
        booking.setStatus(approved ? Status.APPROVED : Status.REJECTED);
        bookingRepositoryJpa.save(booking);
        return bookingMapper.toDto(booking);
    }

    @Override
    public BookingOutputDto getBookingByBooker(Long bookingId, Long userId) {
        Booking booking = bookingRepositoryJpa.findById(bookingId)
                .orElseThrow(() -> new MyException("no booking found by id"));
        validateUserForBooking(booking, userId);
        return bookingMapper.toDto(booking);
    }

    @Override
    public List<BookingOutputDto> getAllUsersBookings(Long userId) {
        checkUserIsInTable(userId);
        return bookingRepositoryJpa.findAll()
                .stream()
                .filter(booking -> booking.getBooker().getId().equals(userId))
                .map(bookingMapper::toDto)
                .toList();
    }

    private User checkUserIsInTable(Long userId) {
        return userRepositoryJpa.findById(userId)
                .orElseThrow(() -> new IllegalOwnerException("no user found"));
    }

    private Item checkItemIsInTable(BookingInputDto dto) {
        return itemRepositoryJpa.findById(dto.getItemId())
                .orElseThrow(() -> new MyException("no item found by id"));
    }

    private Booking checkBookingIsInTable(Long bookingId) {
        return bookingRepositoryJpa.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("no booking found by id"));
    }

    private void isAvailableItem(Item item) {
        if (!item.getAvailable()) {
            throw new IllegalItemException("item is not available for booking");
        }
    }

    private void validateBookingDto(BookingInputDto dto) {
        if (dto.getStart().isAfter(dto.getEnd()) || dto.getStart().equals(dto.getEnd())) {
            throw new IllegalArgumentException("start time must be before end time");
        }
    }

    private void validateUserForApprovingBooking(Booking booking, Long userId) {
        if (!booking.getItem().getOwner().getId().equals(userId)) {
            throw new IllegalArgumentException("wrong owner for approving booking");
        }
    }

    private void validateBookingStatusForApprove(Booking booking, Long userId) {
        if (!booking.getStatus().equals(Status.WAITING)) {
            throw new IllegalArgumentException("status has to be waiting");
        }
    }

    private void validateUserForBooking(Booking booking, Long userId) {
        if (!booking.getBooker().getId().equals(userId)) {
            throw new IllegalArgumentException("user is not owner of booking");
        }
    }

    private void checkBookerIsNotOwner(Item item, Long userId) {
        if (item.getOwner().getId().equals(userId)) {
            throw new IllegalArgumentException("owner cant book own item");
        }
    }

//    private void isOverlapping(Booking booking) {
//        List<Booking> overlapping = bookingRepositoryJpa
//                .findOverlappingApprovedBookings(booking.getItem().getId(), booking.getStart(),
//                        booking.getEnd());
//
//        if (!overlapping.isEmpty()) {
//            throw new IllegalStateException("Overlapping approved booking exists");
//        }
//    }
}