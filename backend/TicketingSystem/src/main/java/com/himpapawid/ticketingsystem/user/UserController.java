package com.himpapawid.ticketingsystem.user;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    //CREATE
    @PostMapping("addUser")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody User user){
        return ResponseEntity.ok(userService.createUser(user));
    }

    //READ
    @GetMapping("getUsers")
    public ResponseEntity<List<UserDTO>> getUsers(){
        return ResponseEntity.ok(userService.getUsers());
    }

    //PRACTICE STREAM
    @GetMapping("getCromwell")
    public ResponseEntity<List<UserDTO>> getSelectedUser(){
        return ResponseEntity.ok(userService.getSelectedRole());
    }

    //UPDATE
    @PatchMapping("updateUser/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable int userId, @RequestBody User user){
        return ResponseEntity.ok(userService.updateUser(userId, user));
    }

    //DELETE
    @DeleteMapping("deleteUser/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable int userId){
        userService.deleteUser(userId);
        return ResponseEntity.ok().body("User Deleted");
    }
}
