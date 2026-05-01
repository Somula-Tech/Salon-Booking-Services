package com.rama.controller;

import com.rama.model.User;
import com.rama.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {




    private final UserService userService;

    @PostMapping("/api/users")
    public ResponseEntity<User> createUser(@RequestBody @Valid User user){
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getUsers(){
        List<User> getUser = userService.getUsers();
        return new ResponseEntity<>(getUser, HttpStatus.OK);
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) throws Exception {
        User getUserbyId = userService.getUserById(id);
        return new ResponseEntity<>(getUserbyId, HttpStatus.OK);
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<User> updateUsers(@RequestBody User user, @PathVariable Long id) throws Exception{
       User updatedUser = userService.updateUsers(user, id);
       return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }


    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable Long id) throws Exception{
        String deleteUser = userService.deleteUserById(id);
        return new ResponseEntity<>(deleteUser, HttpStatus.ACCEPTED);
    }
}
