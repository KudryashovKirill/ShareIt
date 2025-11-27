//package com.example.shareIt.service;
//
//import com.example.shareIt.dto.UserDto;
//import com.example.shareIt.model.User;
//import com.example.shareIt.inMemory.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Map;
//import java.util.NoSuchElementException;
//
//@Service
//public class UserServiceImpl implements UserService {
//    private final UserRepository userRepository;
//
//    @Autowired
//    public UserServiceImpl(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    @Override
//    public UserDto create(UserDto userDto) {
//        User user = UserMapper.toUserEntity(userDto);
//        return UserMapper.toUserDto(userRepository.create(user));
//    }
//
//    @Override
//    public UserDto update(UserDto userDto, Long id) {
//        User user = UserMapper.toUserEntity(userDto);
//        return UserMapper.toUserDto(userRepository.update(user, id));
//    }
//
//    @Override
//    public UserDto getById(Long id) {
//        return UserMapper.toUserDto(userRepository.getById(id)
//                .orElseThrow(() -> new NoSuchElementException("No user found by id")));
//    }
//
//    @Override
//    public Map<String, Boolean> delete(Long id) {
//        return userRepository.delete(id);
//    }
//
//    @Override
//    public List<UserDto> findAll() {
//        return userRepository.findAll()
//                .stream()
//                .map(UserMapper::toUserDto)
//                .toList();
//    }
//}
