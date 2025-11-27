package com.example.shareIt.service;

import com.example.shareIt.dto.itemRequestDto.ItemRequestInputDto;
import com.example.shareIt.dto.itemRequestDto.ItemRequestOutputDto;

import java.util.List;

public interface ItemRequestService {
    ItemRequestOutputDto createItemRequest(ItemRequestInputDto dto, Long requestorId);

    List<ItemRequestOutputDto> getRequestsWithAnswers(Long requestorId);

    List<ItemRequestOutputDto> getRequestsByOtherUsers(Long from, Long size, Long userId);

    ItemRequestOutputDto getRequest(Long requestorId, Long requestId);
}
