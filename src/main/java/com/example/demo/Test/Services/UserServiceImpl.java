package com.example.demo.Test.Services;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.Test.Entity.User;
import com.example.demo.Test.Interfaces.UserService;
import com.example.demo.Test.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}
