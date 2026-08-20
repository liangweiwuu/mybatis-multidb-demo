package com.example.multidb.mapper;

import com.example.multidb.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    User findById(Long id);
    int insert(User user);
}