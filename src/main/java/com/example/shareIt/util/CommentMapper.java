package com.example.shareIt.util;

import com.example.shareIt.dto.commentDto.CommentInputDto;
import com.example.shareIt.dto.commentDto.CommentOutputDto;
import com.example.shareIt.model.Comment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface CommentMapper {
    Comment toEntity(CommentInputDto dto);

    CommentOutputDto toDto(Comment comment);
}
