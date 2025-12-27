package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

  @Autowired
  private UserService userService;

  // Create a new user
  @PostMapping
  public ResponseEntity<User> addUser(@RequestBody User user) {
    User savedUser = userService.addUser(user);
    return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
  }

  // Get all users
  @GetMapping
  public ResponseEntity<List<User>> getAllUsers() {
    List<User> users = userService.getAllUsers();
    if (users.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(users, HttpStatus.OK);
  }

  // Get user by ID
  @GetMapping("/{id}")
  public ResponseEntity<User> getUserById(@PathVariable int id) {
    User user = userService.getUserById(id);
    return new ResponseEntity<>(user, HttpStatus.OK);
  }

  // Update user
  @PutMapping("/{id}")
  public ResponseEntity<User> updateUser(@PathVariable int id, @RequestBody User user) {
    User updatedUser = userService.updateUser(id, user);
    return new ResponseEntity<>(updatedUser, HttpStatus.OK);
  }

  @GetMapping("/role/{role}")
public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
  List<User> users = userService.getUsersByRole(role);
  if (users.isEmpty()) {
    return ResponseEntity.status(HttpStatus.NO_CONTENT)
        .body("No users found with role: " + role);
  }
  return ResponseEntity.ok(users);
}

  // Get user by username and role
  @GetMapping("/username/{username}/role/{role}")
  public ResponseEntity<List<User>> getUserByUsernameAndRole(@PathVariable String username, @PathVariable String role) {
    List<User> users = userService.getUserByUsernameAndRole(username, role);
    if (users.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(users, HttpStatus.OK);
  }
}

