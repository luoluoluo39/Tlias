package org.example.tlias.mapper;

import org.apache.ibatis.annotations.*;
import org.example.tlias.pojo.dept;

import java.util.List;

@Mapper
public interface DeptMapper {


    @Select("select id,name,create_time,update_time from dept order by update_time desc ")
    List<dept> findAll();

    @Delete("delete from dept where id=#{id}")
    void deleteById(Integer id);

    @Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void add(dept dept);

    @Select("select id,name,create_time,update_time from dept where id=#{id}")
    dept getInfo(Integer id);

    @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(dept dept);
}
