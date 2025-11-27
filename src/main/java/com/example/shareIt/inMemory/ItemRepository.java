//package com.example.shareIt.inMemory;
//
//import com.example.shareIt.model.Item;
//import com.example.shareIt.model.ItemRequest;
//
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//public interface ItemRepository {
//    Item create(Item item, Long userId);
//
//    Item update(Item item, Long itemId, Long userId);
//
//    Optional<Item> getById(Long id);
//
//    Map<String, Boolean> delete(Long id);
//
//    List<Item> search(String itemName, Long userId);
//
//    List<Item> findAll(Long userId);
//
//    ItemRequest createItemRequest(ItemRequest itemRequest, Long requestorId);
//
//    List<ItemRequest> getRequestsWithAnswers(Long requestorId);
//
//    List<ItemRequest> getRequestsByOtherUsers(Long from, Long size);
//
//    Optional<ItemRequest> getRequest(Long id);
//}

