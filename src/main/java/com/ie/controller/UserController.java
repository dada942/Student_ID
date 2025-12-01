package com.ie.controller;

import com.ie.entity.User;
import com.ie.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/test")
    public String test() {
        return "test"; // 返回测试视图名
    }

    @RequestMapping("/selectAllUser")
    public String selectAllUser(Model model) {
        List<User> userlist = userService.selectAllUser();
        model.addAttribute("user", userlist);
        return "showalluser";
    }

    @RequestMapping("/showuserdetail")
    public String showuserdetail(int id, Model model) {
        User user = userService.selectUserById(id);
        model.addAttribute("user", user);
        return "showuserdetail";
    }

    @RequestMapping("/deleteuser")
    public String deleteUserById(Integer id, Model model) {
        userService.deleteUser(id);
        List<User> users = userService.selectAllUser();
        model.addAttribute("user", users);
        return "showalluser";
    }
    @RequestMapping("/updateuser")
    public String updateUserById(User user, Model model) throws IOException {
        userService.updateUser(user);
        List<User> users = userService.selectAllUser();
        model.addAttribute("user", users);
        return "showalluser";
    }}
