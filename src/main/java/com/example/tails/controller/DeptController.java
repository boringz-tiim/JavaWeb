package com.example.tails.controller;

import com.example.tails.pojo.Dept;
import com.example.tails.pojo.Result;
import com.example.tails.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
//指定公共路径
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    /**
     * 查询部门数据
     * @return
     * 返回值就是放在result结构体里，返回数据List<Dept>
     */
    @GetMapping
    public Result list(){
        //调用service查询部门数据

    log.info("查询全部部门数据");
    //List<Dept>,调用有参构造
 List<Dept>deptList= deptService.list();
        return Result.success(deptList);
    }
    /**
     * 根据Id查询部门数据
     * 返回值就是成功或者是不成功
     */
    @GetMapping("/{id}")
    //用@PathVariable接收传递进来的路径参数
    public Result getdept(@PathVariable Integer id){
        log.info("根据id查询部门:{}",id);
        //getdept的返回值是dept
    Dept dept=    deptService.getdept(id);
        return Result.success(dept);
    }
/**
 * 根据部门id修改部门信息
 */
@PutMapping
public Result update(@RequestBody Dept dept){
    log.info("修改部门信息：{}",dept);
    deptService.update(dept);
     return Result.success();
}
    /**
     * 删除部门
     * @return
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        //调用result的无参构造函数，返回json格式的数据，传递参数@PathVariable id
    log.info("根据Id删除部门:{}",id);
    deptService.delete(id);//根据Id删除部门数据

    return Result.success();
    }

    /**
     * 新增部门，没有传递参数
     */
    @PostMapping
    //有请求参数dept,是Json格式，@RequestBody可以将json格式转化为java的dept对象
    public Result add(@RequestBody Dept dept){
        log.info("新增部门:{}",dept);
        //这里的add没有返回值
    deptService.add(dept);
    //最后的响应数据是Result格式
    return Result.success();
    }
}
