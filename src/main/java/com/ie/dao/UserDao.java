package com.ie.dao;

import com.ie.entity.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserDao {
    User selectUserById(Integer id);
    List<User> selectAllUser();
    int updateUser(User myUser);
    int deleteUser(Integer id);
}
