package com.sm2.service.impl;

import com.sm2.mapper.UsersMapper;
import com.sm2.pojo.Users;
import com.sm2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersServiceImpl implements UserService {

    @Autowired
    private UsersMapper usersMapper;

    public List<Users> getAllUsers(){

return  usersMapper.getAllUsers();
}
}
