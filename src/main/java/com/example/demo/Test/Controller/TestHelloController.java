package com.example.demo.Test.Controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.Test.Entity.User;
import com.example.demo.Test.mapper.UserMapper;
import com.example.demo.Test.mapper.UserexMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.io.ResolverUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@Slf4j
public class TestHelloController {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserexMapper userexMapper;
    private static final Logger logger = LoggerFactory.getLogger(ResolverUtil.Test.class);
    @GetMapping("testinfo")
    public String TestInfo() {
        logger.info("请求地址: xiaoma");
        logger.info("请求地址: xiaozhu");
        logger.info("请求地址: xiaozhu");

        HashMap<Integer,String> test=new HashMap<Integer, String>();
        test.put(1,"test1");
        test.put(2,"test2");
        test.put(3,"test3");
        System.out.printf("hashmap:test"+test);
        return "Hello World";
    }
    /**  */
    @GetMapping("show")
    public Object show() {
        var test =userMapper.selectList(null);
        return test;
    }

    /** 查询数据 */
    @PostMapping("add")
    public Object adduser() {
        try {
            logger.info("新增数据开始");
            User user=new User();
            user.setName("xiaozhu2");
            var tt= userMapper.insert(user);
            logger.info("新增数据结束");
            return tt;
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            return "Error: " + ex.getMessage();
        }
    }

    @DeleteMapping("delete")
    public Object deleteUser() {
        try {
            logger.info("删除数据开始");
            QueryWrapper wrapper=new QueryWrapper();
            wrapper.eq("name","xiaozhu2");
            var tt= userMapper.delete(wrapper);
            Map<String,Object> maps=new HashMap<>();
            maps.put("name","xiaozhu2");
            userMapper.deleteByMap(maps);
            logger.info("删除数据结束");
            return tt;
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            return "Error: " + ex.getMessage();
        }
    }

    @GetMapping("search")
    public Object searchUser() {
        try {
            logger.info("查询数据开始");
            var t1=userMapper.selectById(1);
            QueryWrapper<User> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("name","xiaozhu");
            queryWrapper.select("id","name");
            var t2=userMapper.selectList(queryWrapper);

            Page<User> page=new Page<>(1,10);
            var t3=userMapper.selectPage(page,queryWrapper);
            logger.info("查询数据结束");
            return t3;
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            return "Error: " + ex.getMessage();
        }
    }


    @GetMapping("searchlianhe")
    public Object searchlianheUser() {
        try {
            logger.info("查询数据开始");
            var t3= userexMapper.selectOrders();
            logger.info("查询数据结束");
            return t3;
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            return "Error: " + ex.getMessage();
        }
    }

}
