package com.example.shareIt.inMemory;

//@Service
//public class ItemServiceImpl implements ItemService {
//    private final ItemRepository itemRepository;
//    private final UserRepository userRepository;
//
//    @Autowired
//    public ItemServiceImpl(ItemRepository itemRepository, UserRepository userRepository) {
//        this.itemRepository = itemRepository;
//        this.userRepository = userRepository;
//    }
//
//    @Override
//    public ItemInputDto create(ItemInputDto itemInputDto, Long userId) {
//        User owner = checkOwnerForItem(userId);
//        Item item = ItemMapper.toEntityItem(itemInputDto);
//        item.setOwner(owner);
//        return ItemMapper.toItemDto(itemRepository.create(item, userId));
//    }
//
//    @Override
//    public ItemInputDto update(ItemInputDto itemInputDto, Long itemId, Long userId) {
//        checkOwnerForItem(userId);
//        Item item = ItemMapper.toEntityItem(itemInputDto);
//        return ItemMapper.toItemDto(itemRepository.update(item, itemId, userId));
//    }
//
//    @Override
//    public ItemInputDto getById(Long id) {
//        return ItemMapper.toItemDto(itemRepository.getById(id)
//                .orElseThrow(() -> new NoSuchElementException("Item not found by id")));
//    }
//
//    @Override
//    public Map<String, Boolean> delete(Long id) {
//        return itemRepository.delete(id);
//    }
//
//    @Override
//    public List<ItemInputDto> search(String itemName, Long userId) {
//        if (userRepository.getById(userId).isEmpty()) {
//            return Collections.emptyList();
//        }
//        return itemRepository.search(itemName, userId)
//                .stream()
//                .map(ItemMapper::toItemDto)
//                .toList();
//    }
//
//    @Override
//    public List<ItemInputDto> findAll(Long userId) {
//        return itemRepository.findAll(userId)
//                .stream()
//                .map(ItemMapper::toItemDto)
//                .toList();
//    }
//
//    @Override
//    public ItemRequestDto createItemRequest(ItemRequestDto dto, Long requestorId) {
//        return null;
//    }
//
//    @Override
//    public List<ItemRequestDto> getRequestsWithAnswers(Long requestorId) {
//        return List.of();
//    }
//
//    @Override
//    public List<ItemRequestDto> getRequestsByOtherUsers(Long from, Long size) {
//        return List.of();
//    }
//
//    @Override
//    public ItemRequestDto getRequest(Long requestorId, Long id) {
//        return null;
//    }
//
//    private User checkOwnerForItem(Long userId) {
//        return userRepository.getById(userId)
//                .orElseThrow(() -> new NoSuchElementException("no user found by id"));
//    }
//}
