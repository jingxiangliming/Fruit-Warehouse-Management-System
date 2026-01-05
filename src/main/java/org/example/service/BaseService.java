package org.example.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.dto.ResultInfo;
import org.example.dto.SearchInfo;

import java.util.List;

public interface BaseService<T> {

    public ResultInfo select(SearchInfo sea);
    public void insert(T u);
    public void update(T u);
    public void delete(int id);
    public T getById(int id);
    public List<T> SelectList(QueryWrapper<T> q);
}
