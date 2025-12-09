package com.example.demo.Test.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.Test.Entity.userex;

import java.util.List;

public interface UserexMapper extends BaseMapper<userex> {
    // 查询订单列表
    List<userex> selectOrders();
}