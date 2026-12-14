package org.example.restapipractice.Controllers;

import org.example.restapipractice.DTO.CreateUserRequest;
import org.example.restapipractice.DTO.UserResponse;
import org.example.restapipractice.Entity.User;
import org.example.restapipractice.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {


    private UserService userService;

    @Autowired
    public UserController (UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/{userId}")
    public UserResponse getUser(@PathVariable Long userId) {
        return userService.getUser(userId);
    }

//    public ResponseEntity<UserDTO> createUser(
//            @RequestBody CreateUserRequest request) {
//        return ResponseEntity.ok(userService.createUser(request));
//    }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping
    public List<User> getUsers () {
        return userService.getUsers();
    }

//    @GetMapping("/users/{id}")
//    public User findUserById (Long id) {
//        return userService.findUserById(id);
//    }
}
