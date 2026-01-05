package org.example.utile;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUitils
{
    public static  String getNowTime(){
        return new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss")
                .format(new Date());
    }
}
