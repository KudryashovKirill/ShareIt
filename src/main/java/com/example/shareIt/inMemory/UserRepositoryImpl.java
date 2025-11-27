//package com.example.shareIt.repository;
//
//import com.example.shareIt.model.User;
//import org.springframework.stereotype.Repository;
//
//import java.util.*;
//
//@Repository
//public class UserRepositoryImpl implements UserRepository {
//    private final Map<Long, User> users = new HashMap<>();
//    private Long id = 0L;
//
//    @Override
//    public User create(User user) {
//        if (validateEmail(user.getEmail()) > 0) {
//            throw new IllegalArgumentException("Email must be unique");
//        }
//        validateUser(user);
//        users.put(++id, user);
//        user.setId(id);
//        return user;
//    }
//
//    @Override
//    public User update(User user, Long id) {
//        checkUserIsInTable(id);
//        if (validateEmail(user.getEmail()) > 0) {
//            throw new IllegalArgumentException("Email must be unique");
//        }
//        User userFromMap = users.get(id);
//        if (user.getName() != null) {
//            userFromMap.setName(user.getName());
//        }
//        if (user.getEmail() != null) {
//            userFromMap.setEmail(user.getEmail());
//        }
//        users.put(id, userFromMap);
//        return userFromMap;
//    }
//
//    @Override
//    public Optional<User> getById(Long id) {
////        checkUserIsInTable(id);
//        return Optional.ofNullable(users.get(id));
//    }
//
//    @Override
//    public Map<String, Boolean> delete(Long id) {
//        if (users.containsKey(id)) {
//            return Map.of("deleted", false);
//        }
//        users.remove(id);
//        return Map.of("deleted", true);
//    }
//
//    @Override
//    public List<User> findAll() {
//        return new ArrayList<>(users.values());
//    }
//
//    private void checkUserIsInTable(Long id) {
//        if (!users.containsKey(id)) {
//            throw new NoSuchElementException("No users found by id");
//        }
//    }
//
//    private void validateUser(User user) {
//        if (user.getName() == null) {
//            throw new IllegalArgumentException("name must be not null");
//        }
//        if (user.getEmail() == null || !user.getEmail()
//                .matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
//            throw new IllegalArgumentException("email must be not null");
//        }
//    }
//
//    private long validateEmail(String email) {
//        return users.values()
//                .stream()
//                .filter(user -> user.getEmail().equalsIgnoreCase(email))
//                .count();
//    }
//}
