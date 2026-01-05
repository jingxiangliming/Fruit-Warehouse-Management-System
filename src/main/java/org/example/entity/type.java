package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user_type")
public class type {
    private Integer id;
    private String name;
}
