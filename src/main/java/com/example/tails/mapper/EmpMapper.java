package com.example.tails.mapper;

import com.example.tails.pojo.Emp;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {
    /**
//     * 查询总记录数
//      * @return
//     */
//@Select("select count(*) from emp")
//    public Long cont();
//
//    /**
//     * 分页查询获取列表数据
//     * @param start
//     * @param pageSize
//     * @return
//     */
//    @Select("select * from emp limit #{start},#{pageSize}")
//public List<Emp> page(Integer start, Integer pageSize);

//查询全部员工
//@Select("select * from emp")
public List<Emp> list(String name, Short gender, LocalDate begin, LocalDate end);


    void delete(List<Integer> ids);
@Insert("insert into emp (username, name, gender, image, job, entrydate, " +
        "dept_id, create_time, update_time)values(#{username},#{name},#{gender},#{image},#{job}," +
        "#{entrydate},#{deptId},#{createTime},#{updateTime}) ")
    void insert(Emp emp);

    /**
     * 根据Id来查询员工
     * @param id
     * @return
     */
    @Select("select * from emp where id=#{id}")
    Emp getById(Integer id);

    /**
     * 更新员工
     * @param emp
     */
    void update(Emp emp);

    /**
     * 根据用户名和密码来查询员工
     * @param emp
     * @return
     */
    @Select("select * from emp where username=#{username} and password = #{password};")
    Emp getByUsernameAndPassword(Emp emp);
    /**
     * 根据部门id删除该部门下的员工数据
     */
    @Delete("delete  from emp where dept_id=#{deptId}")
    void deleteByDeptId(Integer deptId);
}
