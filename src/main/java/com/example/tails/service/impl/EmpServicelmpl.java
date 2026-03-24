package com.example.tails.service.impl;

import com.example.tails.mapper.EmpMapper;
import com.example.tails.pojo.Emp;
import com.example.tails.pojo.PageBean;
import com.example.tails.service.EmpService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ListResourceBundle;

@Service
public class EmpServicelmpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageBean page(Integer page, Integer pageSize, String name, Short gender,
                         LocalDate begin, LocalDate end){
      //1.设置分页参数
        PageHelper.startPage(page,pageSize);

        //2.执行查询
     List<Emp>empList=   empMapper.list(name,gender,begin,end);
        Page<Emp> p=(Page<Emp>)empList;

        //3.获取pagebean对象
        PageBean pageBean=new PageBean(p.getTotal(),p.getResult());
        return pageBean;

    }

    @Override
    public void delete(List<Integer> ids) {
        empMapper.delete(ids);
    }

    @Override
    public void save(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
    }

    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id);
    }

    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
    }

    @Override
    public Emp login(Emp emp) {
        return empMapper.getByUsernameAndPassword(emp);
    }
}
