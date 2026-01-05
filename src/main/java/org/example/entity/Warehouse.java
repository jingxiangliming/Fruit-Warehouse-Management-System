package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("v_warehouse")
public class Warehouse {
//    水果仓库（进行储存水果）warehouse
//      编号（主键）id
//      水果品种type
//      水果存储容量capacity
//       水果存储地点address
//      水果入库时间StorageDate
    private String name;
    private int id;
    private String capacity;
    private String address;
    private String StorageDate;

    private String fruit_name;
    private int fruit_type;
    private Integer isdel;
}
