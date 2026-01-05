package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("v_user")
public class user {
    private Integer id;
    private String name;

    private String pass;
    private Integer status;
    private Integer type_id;

    private String createdate;

    private String work;
    private String type_name;
    private Integer isdel;

    public static String[] STATUS={"在职","离职"};

    public String getStatusname(){
        return STATUS[status];
    }
}