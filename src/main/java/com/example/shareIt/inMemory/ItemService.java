//package com.example.shareIt.inMemory;
//
//import com.example.shareIt.dto.itemDto.ItemInputDto;
//import com.example.shareIt.dto.itemRequestDto.ItemRequestInputDto;
//import com.example.shareIt.dto.itemRequestDto.ItemRequestOutputDto;
//
//import java.util.List;
//import java.util.Map;
//
//public interface ItemService {
//
//    ItemInputDto create(ItemInputDto itemInputDto, Long userId);
//
//    ItemInputDto update(ItemInputDto item, Long id, Long userId);
//
//    ItemInputDto getById(Long id);
//
//    Map<String, Boolean> delete(Long id);
//
//    List<ItemInputDto> search(String itemName, Long userId);
//
//    List<ItemInputDto> findAll(Long userId);
//
//    ItemRequestOutputDto createItemRequest(ItemRequestInputDto dto, Long requestorId);
//
//    List<ItemRequestOutputDto> getRequestsWithAnswers(Long requestorId);
//
//    List<ItemRequestOutputDto> getRequestsByOtherUsers(Long from, Long size);
//
//    ItemRequestOutputDto getRequest(Long requestorId, Long id);
//}
