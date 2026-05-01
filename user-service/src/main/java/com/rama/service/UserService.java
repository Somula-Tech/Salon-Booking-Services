package com.rama.service;

import com.rama.exception.UserException;
import com.rama.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);
    List<User> getUsers();
    User getUserById(Long id) throws UserException;
    User updateUsers(User user, Long id) throws UserException;
    String deleteUserById(Long id) throws UserException;
}
