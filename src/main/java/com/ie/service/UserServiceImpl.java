package com.ie.service;

import com.ie.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ie.dao.UserDao;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserDao userDao;

    @Override
    public User selectUserById(Integer id) {
        return userDao.selectUserById(id);
    }
    @Override
    public List<User> selectAllUser() {
        return userDao.selectAllUser();
    }
    @Override
    public int updateUser(User myUser) {
        return userDao.updateUser(myUser);
    }

    @Override
    public int deleteUser(Integer id) {
        return userDao.deleteUser(id);
    }
}
