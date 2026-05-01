package com.rama.service;

import com.rama.exception.UserException;
import com.rama.model.User;
import com.rama.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) throws UserException {
        Optional<User> user= userRepository.findById(id);
        if(user.isPresent()){
            return user.get();
        }
        throw new UserException("user not found by id "+id);
    }

    @Override
    public User updateUsers(User user, Long id) throws UserException {
        Optional<User> upuser = userRepository.findById(id);
        if(upuser.isEmpty()){
            throw new UserException(" user not found by id"+id);
        }
        User existingUser = upuser.get();
        existingUser.setFullName(user.getFullName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setRole(user.getRole());
        existingUser.setUpdatedAt(user.getUpdatedAt());
        existingUser.setUsername(user.getUsername());
        existingUser.setPassword(user.getPassword());

        return userRepository.save(existingUser);
    }

    @Override
    public String deleteUserById(Long id) throws UserException {
        Optional<User> deleteUser = userRepository.findById(id);
        if(deleteUser.isEmpty()){
            throw new UserException("User not found by id" + id);
        }
        userRepository.deleteById(deleteUser.get().getId());
        return "User Deleted Successfully";
    }
}
