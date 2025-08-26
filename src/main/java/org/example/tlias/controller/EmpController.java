package org.example.tlias.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.service.EmpService;
import org.example.tlias.service.impl.EmpServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import javax.naming.spi.DirStateFactory;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpServiceImpl empService;
    @GetMapping

    public com.itheima.pojo.Result list(EmpQueryParam empQueryParam){
        log.info("分页查询所有员工数据:{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return com.itheima.pojo.Result.success(pageResult);
    }

    @PostMapping

    public com.itheima.pojo.Result save(@RequestBody Emp emp){
        log.info("保存员工数据:{}",emp);
        empService.save(emp);
        return com.itheima.pojo.Result.success();
    }

    /**
     * 批量删除员工
     */
    @DeleteMapping
    public com.itheima.pojo.Result delete(List<Integer> ids){
        log.info("批量删除部门: ids={} ", Arrays.asList(ids));
        empService.delete(ids);
        return com.itheima.pojo.Result.success();
    }

    @GetMapping("/{id}")
    public com.itheima.pojo.Result getInfo(@PathVariable Integer id){
        log.info("查询员工信息:{}",id);
        Emp emp=empService.getInfo(id);
        return com.itheima.pojo.Result.success(emp);
    }


    @PutMapping
    public com.itheima.pojo.Result update(@RequestBody  Emp emp){
        log.info("更新员工信息:{}",emp);
        empService.update(emp);
        return com.itheima.pojo.Result.success();
    }



}
