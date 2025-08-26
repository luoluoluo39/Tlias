package org.example.tlias.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.tlias.mapper.EmpExprMapper;
import org.example.tlias.mapper.EmpMapper;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpExpr;
import org.example.tlias.pojo.EmpQueryParam;
import org.example.tlias.pojo.PageResult;
import org.example.tlias.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;


    /// 删除操作

    @Transactional
    @Override
    public void delete(List<Integer> ids) {
        empMapper.deleteByIds(ids);
        empExprMapper.deleteByEmpIds(ids);

    }

    /// 更新操作前置查询

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    /// 更新操作
    @Transactional
    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);

        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));///引入删除操作删除旧数据
        Integer empId = emp.getId();
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empExprMapper.insertBatch(exprList);
        }


    }

/// -------分页查询
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
    PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
    List<Emp> empList = empMapper.list(empQueryParam);
    Page<Emp> empPage = (Page<Emp>) empList;
    return new PageResult<Emp>(empPage.getTotal(),empPage.getResult());
}



/// ---------新增员工----------
    @Transactional
    @Override
    public void save(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);

    Integer empId =emp.getId();
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empExprMapper.insertBatch(exprList);
        }

    return ;
}
}
