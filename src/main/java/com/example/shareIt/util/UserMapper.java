package com.example.shareIt.util;

import com.example.shareIt.dto.userDto.UserInputDto;
import com.example.shareIt.dto.userDto.UserOutputDto;
import com.example.shareIt.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserInputDto dto);
    UserOutputDto toOutputDto(User user);
}
