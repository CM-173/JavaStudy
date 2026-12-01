package com.example.day31springbootnew.mapper;

import com.example.day31springbootnew.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    User findByUsername(String username);

    int updatePassword(@Param("id") Integer id, @Param("password") String password);

    List<User> findAllUsers();
}