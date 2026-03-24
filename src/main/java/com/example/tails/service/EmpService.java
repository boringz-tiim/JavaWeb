package com.example.tails.service;

import com.example.tails.pojo.Emp;
import com.example.tails.pojo.PageBean;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface EmpService {
    PageBean page(Integer page, Integer pageSize, String name, Short gender,
                  LocalDate begin,LocalDate end);

    void delete(List<Integer> ids);

    void save(Emp emp);

    /**
     * 根据Id来查询员工信息
     * @param id
     * @return
     */
    Emp getById(Integer id);

    void update(Emp emp);

    Emp login(Emp emp);
}
