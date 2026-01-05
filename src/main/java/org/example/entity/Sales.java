package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("v_sales")
public class Sales {
    private Integer id;
    private String name;
    private String phone;
    private double weight;
    private double Unit_price;
    private double Total_price;

    private Integer fruit_type;
    private String fruit_name;
    private Integer isdel;
}
