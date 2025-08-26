package org.example.tlias.service;


import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.PageResult;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface EmpService {


    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);
}
