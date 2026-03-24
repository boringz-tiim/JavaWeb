package com.example.tails.mapper;

import com.example.tails.pojo.Dept;
import org.apache.ibatis.annotations.*;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@Mapper
public interface DeptMapper {
    /**
     * 查询全部的部门操作
     * @return
     */
    @Select("select * from dept")
    List<Dept> list();
@Delete("delete from dept where id=#{id}")
//根据传递的参数id进行删除，没有返回值
    void deleteById(Integer id);
@Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);
@Select("select * from dept where id=#{id}")
    Dept getdeptById(@Param("id")Integer id);
@Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);
}
