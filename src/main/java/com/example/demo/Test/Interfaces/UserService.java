package com.example.demo.Test.Interfaces;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.Test.Entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService  extends IService<User> {
}
