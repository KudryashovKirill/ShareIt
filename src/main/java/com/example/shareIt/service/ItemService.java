package com.example.shareIt.service;

import com.example.shareIt.dto.commentDto.CommentInputDto;
import com.example.shareIt.dto.itemDto.ItemInputDto;
import com.example.shareIt.dto.itemDto.ItemOutputDto;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface ItemService {

    ItemOutputDto create(ItemInputDto dto, Long userId);

    ItemOutputDto update(Long itemId, ItemInputDto dto, Long userId);

    ItemOutputDto addComment(Long itemId, Long userId, CommentInputDto commentInputDto);

    ItemOutputDto getById(Long itemId, Long userId);

    List<ItemOutputDto> getAllByOwner(Long ownerId, Pageable pageable);

    List<ItemOutputDto> search(String text, Pageable pageable);

    Map<String, Boolean> delete(Long itemId);
}
