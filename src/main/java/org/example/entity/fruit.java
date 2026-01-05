package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("fruit")
public class fruit {
    private Integer id;
    private String name;
}
