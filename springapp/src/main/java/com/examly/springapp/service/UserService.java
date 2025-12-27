package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import com.examly.springapp.model.User;
import java.util.List;

public interface UserService {

  public Page<User> pagenationandSorting(int pageSize, int pageNumber);
  public List<User> getUsersByRole(String role);
  public User getUserByEmail(String email);
  public User saveUser(User user);
  public List<User> getAllUsers();
  public User getUserById(Long id);
  public User updateUser(Long id, User user);
}
