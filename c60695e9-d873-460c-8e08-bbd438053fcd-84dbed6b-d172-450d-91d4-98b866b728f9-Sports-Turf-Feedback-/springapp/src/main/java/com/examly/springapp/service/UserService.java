package com.examly.springapp.service;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import com.examly.springapp.model.User;

public interface UserService {
  User addUser(User user);
  List<User> getAllUsers();
  User getUserById(int id);
  User updateUser(int id, User user);
  List<User> getUsersByRole(String role);
  List<User> getUserByUsernameAndRole(String username, String role);
}

