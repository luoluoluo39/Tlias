package org.example.tlias.service;

import org.example.tlias.pojo.dept;

import java.util.List;

public interface DeptService {
//    查询所有部门
    List<dept> findAll();

    void deleteById(Integer id);

    void add(dept dept);


    dept getInfo(Integer id);

    void update(dept dept);
}
