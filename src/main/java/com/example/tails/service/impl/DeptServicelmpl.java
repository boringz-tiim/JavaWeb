package com.example.tails.service.impl;

import com.example.tails.mapper.DeptMapper;
import com.example.tails.mapper.EmpMapper;
import com.example.tails.pojo.Dept;
import com.example.tails.pojo.Result;
import com.example.tails.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServicelmpl implements DeptService
{
    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private EmpMapper empMapper;
    @Override
    public List<Dept> list() {
    return deptMapper.list();
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    //无返回值，void 有传递的参数id
    public void delete(Integer id) {

        deptMapper.deleteById(id);
        empMapper.deleteByDeptId(id);
    }

    @Override
    public void add(Dept dept) {
        //这里传递进来参数：name，要把其他字段构造出来
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        //调用Insert函数,无返回值
        deptMapper.insert(dept);
    }

    @Override
    public Dept getdept(Integer id) {
      return   deptMapper.getdeptById(id);
    }

    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
         deptMapper.update(dept);

    }
}
