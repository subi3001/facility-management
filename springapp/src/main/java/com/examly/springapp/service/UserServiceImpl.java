package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;
import java.util.List;

@Service
public class UserServiceImpl implements UserService{
  @Autowired
  UserRepo userRepo;

  @Override
  public Page<User> pagenationandSorting(int pageNumber, int pageSize) {
    
    Sort sort=Sort.by("userId");
    Pageable pageable = PageRequest.of(pageNumber, pageSize,sort);

    return userRepo.findAll(pageable);
  }

  @Override
  public List<User> getUsersByRole(String role) {
    return userRepo.findByRole(role);
  }

  @Override
  public User getUserByEmail(String email) {
    return userRepo.findByEmail(email);
  }

  @Override
  public User saveUser(User user) {
    return userRepo.save(user);
  }

  @Override
  public List<User> getAllUsers() {
    return userRepo.findAll();
  }

  @Override
  public User getUserById(Long id) {
    return userRepo.findById(id).orElse(null);
  }

  @Override
  public User updateUser(Long id, User user) {
    user.setUserId(id);
    return userRepo.save(user);
  }

}

