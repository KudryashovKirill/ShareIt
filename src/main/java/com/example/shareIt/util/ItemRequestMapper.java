package com.example.shareIt.util;

import com.example.shareIt.dto.itemRequestDto.ItemRequestInputDto;
import com.example.shareIt.dto.itemRequestDto.ItemRequestOutputDto;
import com.example.shareIt.model.ItemRequest;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ItemMapper.class, UserMapper.class})
public interface ItemRequestMapper {
    ItemRequest toEntity(ItemRequestInputDto dto);

    ItemRequestOutputDto toOutputDto(ItemRequest entity);

    List<ItemRequestOutputDto> toOutputDtoList(List<ItemRequest> requests);
}
