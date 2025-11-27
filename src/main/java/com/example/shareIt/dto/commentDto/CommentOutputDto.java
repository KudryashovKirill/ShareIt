package com.example.shareIt.dto.commentDto;

import com.example.shareIt.dto.userDto.UserOutputDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommentOutputDto {
    Long id;
    Long authorId;
    String text;
}
