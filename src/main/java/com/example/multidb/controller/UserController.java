package com.example.multidb.controller;

import com.example.multidb.entity.User;
import com.example.multidb.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/{id}")
    public User get(@PathVariable Long id) {
        return userMapper.findById(id);
    }

    @PostMapping
    public String add(@RequestBody User user) {
        int rows = userMapper.insert(user);
        return "inserted: " + rows;
    }
}