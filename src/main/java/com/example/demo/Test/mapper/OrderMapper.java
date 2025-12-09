package com.example.demo.Test.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.tomcat.jni.User;

@Mapper
public interface OrderMapper extends MPJBaseMapper<User> {

}
