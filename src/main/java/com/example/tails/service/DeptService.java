package com.example.tails.service;

import com.example.tails.pojo.Dept;
import com.example.tails.pojo.Result;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DeptService {

    /**
     * 查询全部部门数据
     *
     */
    List<Dept> list();
//无返回值，有一个id参数，根据id进行删除
    void delete(Integer id);

    void add(Dept dept);

    Dept getdept(Integer id);

    void update(Dept dept);
}
