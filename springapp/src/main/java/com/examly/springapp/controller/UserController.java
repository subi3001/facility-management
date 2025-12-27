package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;

@RestController
@RequestMapping("/api/users")
public class UserController {
  @Autowired
  UserService userService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public User addUser(@RequestBody User user) {
    return userService.saveUser(user);
  }
  
  @GetMapping
  public List<User> getAllUsers() {
    return userService.getAllUsers();
  }
  
  @GetMapping("/page/{pageNumber}/{pageSize}")
  public Page<User> pagenationandSorting(@PathVariable int pageNumber,@PathVariable int pageSize){
    return userService.pagenationandSorting(pageNumber,pageSize);
  }

  @GetMapping("/{id}")
  public ResponseEntity<User> getUserById(@PathVariable Long id) {
    User user = userService.getUserById(id);
    if (user == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(user);
  }

  @PutMapping("/{id}")
  public User updateUser(@PathVariable Long id, @RequestBody User user) {
    return userService.updateUser(id, user);
  }

  @GetMapping("/role/{role}")
  public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
    List<User> users = userService.getUsersByRole(role);
    if (users.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body("No users found with role: " + role);
    }
    return ResponseEntity.ok(users);
  }

@GetMapping("/email/{email}")
  public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
    User user = userService.getUserByEmail(email);
    if (user == null) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body("User not found with email: " + email);
    }
    return ResponseEntity.ok(user);
  }
}
