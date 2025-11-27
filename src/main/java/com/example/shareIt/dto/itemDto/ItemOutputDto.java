package com.example.shareIt.dto.itemDto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ItemOutputDto {
    Long id;
    String name;
    String description;
    Boolean available;
    Long requestId;
    Long ownerId;
    Long lastBooking;
    Long nextBooking;
    List<Long> comments;
}
