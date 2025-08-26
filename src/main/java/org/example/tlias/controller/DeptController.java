package org.example.tlias.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.tlias.pojo.dept;
import org.example.tlias.service.impl.DeptServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController

public class DeptController {

    @Autowired
    private DeptServiceImpl deptService;
//    @RequestMapping(value="/depts" ,method= RequestMethod.GET)
 @GetMapping("/depts")
    public com.itheima.pojo.Result list(){
        log.info("查询所有部门数据");
        List<dept> deptList=deptService.findAll();
        return com.itheima.pojo.Result.success(deptList);
    }

@DeleteMapping("/depts")
    public com.itheima.pojo.Result delete(@RequestParam Integer id){
        log.info("删除部门数据：{}",id);
        deptService.deleteById(id);
        return com.itheima.pojo.Result.success();
    }

@PostMapping("/depts")
    public com.itheima.pojo.Result add(@RequestBody dept dept){
        log.info("保存部门数据：{}",dept);
        deptService.add(dept);
        return com.itheima.pojo.Result.success();

    }

@GetMapping("/depts/{id}")
    public com.itheima.pojo.Result findById(@PathVariable Integer id){
        log.info("根据Id查询部门数据：{}",id);
        dept dept=deptService.getInfo(id);
        return com.itheima.pojo.Result.success(dept);
    }

@PutMapping("/depts")
    public com.itheima.pojo.Result update(@RequestBody dept dept){
         log.info("修改部门数据：{}",dept);
         deptService.update(dept);
         return com.itheima.pojo.Result.success();
}




}
