package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("originator")
public class Originator {
    private Integer id;
    private String name;
    private String phone;
    private String type;
    private String scale;
    private String address;
    private Integer isdel;
}
