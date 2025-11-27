package com.example.shareIt.service;

import com.example.shareIt.dto.userDto.UserInputDto;
import com.example.shareIt.dto.userDto.UserOutputDto;

import java.util.List;
import java.util.Map;

public interface UserService {
    UserOutputDto create(UserInputDto userDto);

    UserOutputDto update(Long id, UserInputDto userDto);

    UserOutputDto getById(Long id);

    List<UserOutputDto> getAll();

    Map<String, Boolean> delete(Long id);
}
