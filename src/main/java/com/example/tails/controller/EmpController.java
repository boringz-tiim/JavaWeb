package com.example.tails.controller;

import com.example.tails.pojo.Emp;
import com.example.tails.pojo.PageBean;
import com.example.tails.pojo.Result;
import com.example.tails.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
    @GetMapping("/emps")
    public Result page(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Short gender , @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin, @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate end){
        log.info("分页查询，参数：{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
//        if(page==null) page=1;
//        if(pageSize==null) pageSize=10;
//
       PageBean pageBean= empService.page(page,pageSize,name,gender,begin,end);
       return Result.success(pageBean);
    }
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("批量删除操作，ids:{}",ids);
        empService.delete(ids);
        return Result.success();
    }
@PostMapping
//RequestBody将Http请求的主体内容body绑定到Java对象的参数上
    public Result save(@RequestBody Emp emp ){
        log.info("新增员工,emp{}",emp);
        empService.save(emp);
        return Result.success();
}
@GetMapping("/{id}")
public Result getById(@PathVariable Integer id){
        log.info("根据id查询员工信息,id:{}",id);
        Emp emp=empService.getById(id);
        return Result.success(emp);

}
//json格式封装到实体类中需要的注释 @RequestBody
@PutMapping
public Result update(@RequestBody  Emp emp){
        log.info("更新员工信息:{}",emp);
        empService.update(emp);
        return Result.success();
}

}
