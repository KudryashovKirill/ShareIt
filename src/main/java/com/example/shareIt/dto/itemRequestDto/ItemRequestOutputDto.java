package com.example.shareIt.dto.itemRequestDto;

import com.example.shareIt.dto.itemDto.ItemOutputDto;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ItemRequestOutputDto {
    Long id;
    String description;
    Long requestorId;
    LocalDateTime created;
    List<ItemOutputDto> answers;
}
