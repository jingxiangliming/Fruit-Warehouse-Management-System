package org.example.controller;

import org.example.dto.ResultData;
import org.example.dto.ResultInfo;
import org.example.dto.SearchInfo;
import org.example.service.BaseService;
import org.springframework.web.bind.annotation.RequestMapping;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

public class BaseController<T> {



    private BaseService<T> getService() throws NoSuchFieldException, IllegalAccessException {
        Field f=this.getClass().getDeclaredField("service");
        f.setAccessible(true);//跳过安全检验
        return (BaseService)f.get(this);
    }

    private  Class<T> getTClass(){
        Class<?> subclass = this.getClass();
        Type genericSuperclass = subclass.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) genericSuperclass;
            return (Class<T>) pt.getActualTypeArguments()[0];
        }
        return null;
    }
    @RequestMapping("getArray")
    public String[]   getArray(String name) throws Exception {
        Class cls=getTClass();
       Field f= cls.getField(name);
       return (String[])f.get(null);
    }
    @RequestMapping("getAll")
    public List<T> getAll() throws  Exception{
        SearchInfo info=new SearchInfo();
        info.setLimit(100000l);
        ResultInfo result= getService().select(info);
        return result.getData();
    }

    @RequestMapping("select")
    public ResultInfo select(SearchInfo sea) throws  Exception{
        return getService().select(sea);
    }

    @RequestMapping("insert")
    public ResultData insert(T t)throws Exception{
        getService().insert(t);
        return new ResultData(1);
    }

    @RequestMapping("update")
    public ResultData update(T t)throws Exception{
        getService().update(t);
        return new ResultData(1);
    }

    @RequestMapping("delete")
    public ResultData delete(int id)throws Exception{
        getService().delete(id);
        return new ResultData(1);
    }

    @RequestMapping("get")
    public T get(int id)throws Exception{
       return getService().getById(id);
    }

}
