//package com.example.shareIt.repository;
//
//import com.example.shareIt.model.Item;
//import com.example.shareIt.model.ItemRequest;
//import org.springframework.stereotype.Repository;
//
//import java.time.LocalDateTime;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Repository
//public class ItemRepositoryImpl implements ItemRepository {
//    private final Map<Long, Item> items = new HashMap<>();
//    private final Map<Long, Map<Long, ItemRequest>> requests = new HashMap<>();
//    private final Map<Long, Map<Long, Item>> usersItems = new HashMap<>();
//    private Long itemId = 0L;
//    private Long itemRequestId = 0L;
//
//    @Override
//    public Item create(Item item, Long userId) {
//        validateItem(item);
//        items.put(++itemId, item);
//        item.setId(itemId);
//        usersItems.putIfAbsent(userId, new HashMap<>());
//        usersItems.get(userId).put(itemId, item);
//        return item;
//    }
//
//    @Override
//    public Item update(Item item, Long itemId, Long userId) {
//        checkItemIsInTable(itemId);
//        Item itemFromMap = items.get(itemId);
//        updateItem(item, itemFromMap);
//        items.put(this.itemId, itemFromMap);
//
//        Item usersItemForUpdate = usersItems.get(userId)
//                .get(itemId);
//        updateItem(item, usersItemForUpdate);
//        usersItems.get(userId).put(itemId, usersItemForUpdate);
//        return itemFromMap;
//    }
//
//    @Override
//    public Optional<Item> getById(Long id) {
//        checkItemIsInTable(id);
//        return Optional.ofNullable(items.get(id));
//    }
//
//    @Override
//    public Map<String, Boolean> delete(Long id) {
//        if (!items.containsKey(id)) {
//            return Map.of("deleted", false);
//        }
//        items.remove(id);
//        return Map.of("deleted", true);
//    }
//
//    @Override
//    public List<Item> search(String itemName, Long userId) {
//        return usersItems.getOrDefault(userId, Collections.emptyMap())
//                .values()
//                .stream()
//                .filter(Item::getAvailable)
//                .filter(item -> item.getName().toLowerCase().contains(itemName.toLowerCase())
//                        || item.getDescription().contains(itemName.toLowerCase()))
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public List<Item> findAll(Long userId) {
//        return usersItems.getOrDefault(userId, Collections.emptyMap())
//                .values()
//                .stream().toList();
//    }
//
//    @Override
//    public ItemRequest createItemRequest(ItemRequest itemRequest, Long requestorId) {
//        validateItemRequest(itemRequest);
//        itemRequest.setCreated(LocalDateTime.now());
//        itemRequest.setId(++itemRequestId);
//
//        if (itemRequest.getRequestedItems() == null) {
//            itemRequest.setRequestedItems(new ArrayList<>());
//        }
//        requests.computeIfAbsent(requestorId, id -> new HashMap<>())
//                .put(itemRequestId, itemRequest);
//        return itemRequest;
//    }
//
//    @Override
//    public List<ItemRequest> getRequestsWithAnswers(Long requestorId) {
//        return new ArrayList<>(requests.getOrDefault(requestorId, Collections.emptyMap()).values());
//    }
//
//    @Override
//    public List<ItemRequest> getRequestsByOtherUsers(Long from, Long size) {
//         List<ItemRequest> allRequests = requests.entrySet()
//                 .stream()
//    }
//
//    @Override
//    public Optional<ItemRequest> getRequest(Long requestorId) {
//        return null;
//    }
//
//    private void checkItemIsInTable(Long id) {
//        if (!items.containsKey(id)) {
//            throw new NoSuchElementException("No item found by id");
//        }
//    }
//
//    private void validateItem(Item item) {
//        if (item.getAvailable() == null) {
//            throw new IllegalArgumentException("available must be not null");
//        }
//        if (item.getName() == null || item.getName().isBlank()) {
//            throw new IllegalArgumentException("item name has to be not null");
//        }
//        if (item.getDescription() == null || item.getDescription().isBlank()) {
//            throw new IllegalArgumentException("item name has to be not null");
//        }
//    }
//
//    private void validateItemRequest(ItemRequest itemRequest) {
//        if (itemRequest.getDescription() == null || itemRequest.getDescription().isBlank()) {
//            throw new IllegalArgumentException("description must be not blank");
//        }
//    }
//
//    private void updateItem(Item newItem, Item itemFromMap) {
//        if (newItem.getName() != null) {
//            itemFromMap.setName(newItem.getName());
//        }
//        if (newItem.getDescription() != null) {
//            itemFromMap.setDescription(newItem.getDescription());
//        }
//        if (newItem.getRequestId() != null) {
//            itemFromMap.setRequestId(newItem.getRequestId());
//        }
//        if (newItem.getOwner() != null) {
//            itemFromMap.setOwner(newItem.getOwner());
//        }
//        if (newItem.getAvailable() != null) {
//            itemFromMap.setAvailable(newItem.getAvailable());
//        }
//    }
//}
