package com.example.shareIt.service;

import com.example.shareIt.dto.commentDto.CommentInputDto;
import com.example.shareIt.dto.itemDto.ItemInputDto;
import com.example.shareIt.dto.itemDto.ItemOutputDto;
import com.example.shareIt.model.*;
import com.example.shareIt.repository.BookingRepositoryJpa;
import com.example.shareIt.repository.CommentRepositoryJpa;
import com.example.shareIt.repository.ItemRepositoryJpa;
import com.example.shareIt.repository.UserRepositoryJpa;
import com.example.shareIt.util.BookingMapper;
import com.example.shareIt.util.CommentMapper;
import com.example.shareIt.util.ItemMapper;
import com.example.shareIt.util.exception.IllegalOwnerException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ItemServiceImpl implements ItemService {
    private final ItemRepositoryJpa itemRepositoryJpa;
    private final UserRepositoryJpa userRepositoryJpa;
    private final BookingRepositoryJpa bookingRepositoryJpa;
    private final CommentRepositoryJpa commentRepositoryJpa;
    private final ItemMapper itemMapper;
    private final BookingMapper bookingMapper;
    private final CommentMapper commentMapper;

    @Autowired
    public ItemServiceImpl(ItemRepositoryJpa itemRepositoryJpa,
                           UserRepositoryJpa userRepositoryJpa,
                           ItemMapper itemMapper,
                           BookingRepositoryJpa bookingRepositoryJpa,
                           BookingMapper bookingMapper,
                           CommentRepositoryJpa commentRepositoryJpa,
                           CommentMapper commentMapper) {
        this.itemRepositoryJpa = itemRepositoryJpa;
        this.userRepositoryJpa = userRepositoryJpa;
        this.itemMapper = itemMapper;
        this.bookingRepositoryJpa = bookingRepositoryJpa;
        this.bookingMapper = bookingMapper;
        this.commentRepositoryJpa = commentRepositoryJpa;
        this.commentMapper = commentMapper;
    }

    @Transactional
    @Override
    public ItemOutputDto create(ItemInputDto dto, Long userId) {
        User owner = userRepositoryJpa.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("no user found by id"));
        Item item = itemMapper.toEntity(dto);
        item.setOwner(owner);
        itemRepositoryJpa.save(item);
        return itemMapper.toOutputDto(item);
    }

    @Transactional
    @Override
    public ItemOutputDto update(Long itemId, ItemInputDto dto, Long userId) {
        Item item = itemRepositoryJpa.findById(itemId)
                .orElseThrow(() -> new NoSuchElementException("Item not found"));
        if (!Objects.equals(item.getOwner().getId(), userId)) {
            throw new IllegalOwnerException("Only owner can update item");
        }

        if (dto.getName() != null) {
            item.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            item.setDescription(dto.getDescription());
        }
        if (dto.getAvailable() != null) {
            item.setAvailable(dto.getAvailable());
        }

        return itemMapper.toOutputDto(item);
    }

    @Override
    public ItemOutputDto addComment(Long itemId, Long userId, CommentInputDto commentInputDto) {
        Item item = itemRepositoryJpa.findById(itemId)
                .orElseThrow(() -> new NoSuchElementException("Item not found"));
        User user = userRepositoryJpa.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        boolean hasPastBooking = bookingRepositoryJpa
                .findByBookerIdAndItemIdAndEndBeforeAndStatus(
                        userId,
                        itemId,
                        LocalDateTime.now(),
                        Status.APPROVED
                )
                .isPresent();

        if (!hasPastBooking) {
            throw new IllegalStateException("User cannot comment without past approved booking");
        }
        Comment comment = commentMapper.toEntity(commentInputDto);
        comment.setItem(item);
        comment.setAuthor(user);
        comment.setCreated(LocalDateTime.now());

        commentRepositoryJpa.save(comment);

        ItemOutputDto dto = itemMapper.toOutputDto(item);

        dto.setComments(
                commentRepositoryJpa.findAllByItemId(itemId)
                        .stream()
                        .map(Comment::getId)
                        .toList()
        );

        return dto;
    }

    @Override
    public ItemOutputDto getById(Long itemId, Long userId) {
        Item item = itemRepositoryJpa.findById(itemId)
                .orElseThrow(() -> new NoSuchElementException("Item not found"));
        ItemOutputDto itemOutputDto = itemMapper.toOutputDto(item);

        itemOutputDto.setComments(
                commentRepositoryJpa.findAllByItemId(itemId)
                        .stream()
                        .map(Comment::getId)
                        .toList()
        );

        if (item.getOwner().getId().equals(userId)) {
            itemOutputDto.setOwnerId(userId);
            itemOutputDto.setLastBooking(
                    bookingRepositoryJpa.findLastBooking(LocalDateTime.now(), itemId, PageRequest.of(0, 1))
                            .stream()
                            .findFirst()
                            .map(Booking::getId)
                            .orElse(null)
            );

            itemOutputDto.setNextBooking(
                    bookingRepositoryJpa.findNextBooking(LocalDateTime.now(), itemId, PageRequest.of(0, 1))
                            .stream()
                            .findFirst()
                            .map(Booking::getId)
                            .orElse(null)
            );
        }

        return itemOutputDto;
    }

    @Override
    public List<ItemOutputDto> getAllByOwner(Long ownerId, Pageable pageable) {
        return itemRepositoryJpa.findAllByOwnerId(ownerId, pageable)
                .stream()
                .map(itemMapper::toOutputDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ItemOutputDto> search(String text, Pageable pageable) {
        return itemRepositoryJpa.search(text, pageable)
                .stream()
                .map(itemMapper::toOutputDto)
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Boolean> delete(Long itemId) {
        Item item = itemRepositoryJpa.findById(itemId)
                .orElseThrow(() -> new NoSuchElementException("Item not found"));
        itemRepositoryJpa.delete(item);
        return Map.of("deleted", true);
    }
}
