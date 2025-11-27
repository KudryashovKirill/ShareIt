package com.example.shareIt.util;

import com.example.shareIt.dto.itemDto.ItemInputDto;
import com.example.shareIt.dto.itemDto.ItemOutputDto;
import com.example.shareIt.model.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ItemMapper {
    @Mapping(target = "lastBooking", ignore = true)
    @Mapping(target = "nextBooking", ignore = true)
    @Mapping(target = "comments", ignore = true)
    ItemOutputDto toOutputDto(Item item);

    Item toEntity(ItemInputDto dto);
}

