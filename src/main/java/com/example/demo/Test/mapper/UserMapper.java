package com.example.demo.Test.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.Test.Entity.User;
import com.example.demo.Test.model.uservo;

import java.util.List;

public interface UserMapper extends BaseMapper<User> {
    // 查询订单列表
    List<uservo> selectOrders();
}
