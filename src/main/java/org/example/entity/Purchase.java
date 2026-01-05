package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("v_purchase")//视图
public class Purchase {
    private Integer id;
    private double weight;
    private double UnitPrice;
    private double TotalPrice;
    private Integer isdel;

    private int warehouse_id;
    private String warehouse_name;

    private Integer fruit_id;
    private String fruit_name;

    private Integer originator_id;
    private String name;
}
