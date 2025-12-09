package com.example.demo.Test.Entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("userex")
public class userex {
    @TableId(type = IdType.AUTO)
    public Integer id;
    public String age;
    public String address;
}
