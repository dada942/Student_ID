package com.ie.service;

import com.ie.entity.User;

import java.util.List;

public interface UserService {
    User selectUserById(Integer id);
    List<User> selectAllUser();
    int updateUser(User myUser);
    int deleteUser(Integer id);
}
