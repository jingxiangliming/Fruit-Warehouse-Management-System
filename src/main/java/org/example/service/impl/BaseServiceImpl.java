package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.dto.ResultInfo;
import org.example.dto.SearchInfo;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;


public class BaseServiceImpl<T> {
    @Autowired
    BaseMapper<T> mapper;

    private  Class<T> getTClass(){
        Class<?> subclass = this.getClass();
        Type genericSuperclass = subclass.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) genericSuperclass;
            return (Class<T>) pt.getActualTypeArguments()[0];
        }
        return null;
    }

    public ResultInfo select(SearchInfo sea) {
        int isdel=1;
        try {
            getTClass().getDeclaredField("isdel");
        }catch (Exception e){
            isdel=0;
        }
        QueryWrapper<T> q=sea.getQuery(getTClass());
        if(isdel==1)q.eq("isdel",0);

        ResultInfo info=new ResultInfo();
        if(sea.getLimit()<10000){
            IPage<T> po=sea.getPageInfo(getTClass());
            po=  mapper.selectPage(po,q);
             info.setData(po.getRecords());
             info.setCount(po.getTotal());
        }else{
            info.setData(mapper.selectList(q));
        }
        info.setParams(sea.getSea_val());
            return info;
    }

    public List<T> SelectList(QueryWrapper<T> q){
        int isdel=1;
        try {
            getTClass().getDeclaredField("isdel");
        }catch (Exception e){
            isdel=0;
        }
        if(isdel==1)q.eq("isdel",0);
        return mapper.selectList(q);
    }
    public void insert(T u) {
        mapper.insert(u);
    }

    public void update(T u) {
        mapper.updateById(u);
    }

    public void delete(int id) {
        int isdel=1;
        try {
            getTClass().getDeclaredField("isdel");
        }catch (Exception e){
            isdel=0;
        }
        if(isdel==0)
            mapper.deleteById(id);
        else mapper.update(null,new UpdateWrapper<T>().eq("id",id).set("isdel",1));
    }

    public T getById(int id) {
        return mapper.selectById(id);
    }
}
