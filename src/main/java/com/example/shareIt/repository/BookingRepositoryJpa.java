package com.example.shareIt.repository;

import com.example.shareIt.model.Booking;
import com.example.shareIt.model.Status;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepositoryJpa extends JpaRepository<Booking, Long> {

    @Query("""
        SELECT b
        FROM Booking b
        WHERE b.item.id = :itemId
        AND b.start < :now
        AND b.status = 'APPROVED'
        ORDER BY b.start DESC
    """)
    List<Booking> findLastBooking(@Param("now") LocalDateTime now,
                                  @Param("itemId") Long itemId,
                                  Pageable pageable);

    @Query("""
        SELECT b
        FROM Booking b
        WHERE b.item.id = :itemId
        AND b.start > :now
        AND b.status = 'APPROVED'
        ORDER BY b.start ASC
    """)
    List<Booking> findNextBooking(@Param("now") LocalDateTime now,
                                  @Param("itemId") Long itemId,
                                  Pageable pageable);

    Optional<Booking> findByBookerIdAndItemIdAndEndBeforeAndStatus(
            Long bookerId,
            Long itemId,
            LocalDateTime end,
            Status status
    );
}
