package com.example.shareIt.dto.bookingDto;

import com.example.shareIt.dto.itemDto.ItemOutputDto;
import com.example.shareIt.dto.userDto.UserOutputDto;
import com.example.shareIt.model.Status;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookingOutputDto {
    Long id;
    LocalDateTime start;
    LocalDateTime end;
    Status status;
    ItemOutputDto item;
    UserOutputDto booker;
}
