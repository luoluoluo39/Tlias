package org.example.tlias.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.example.tlias.pojo.Emp;
import org.example.tlias.pojo.EmpQueryParam;

import java.time.LocalDate;
import java.util.List;

//员工接口


@Mapper
public interface EmpMapper {

//---------原始分页查询--------------

//    @Select("select count(*) from emp e left join dept d on e.dept_id=d.id")
//    public Long count();
//
//    @Select("select e.*,d.name from emp e left join dept d on e.dept_id=d.id order by e.update_time desc limit  #{start},#{pageSize}")
//    public List<Emp> list(Integer start, Integer pageSize);


//        @Select("select e.*,d.name from emp e left join dept d on e.dept_id=d.id order by e.update_time desc")
        public List<Emp> list(EmpQueryParam empQueryParam);

    @Options(useGeneratedKeys = true, keyColumn = "id", keyProperty = "id")
    @Insert("insert into emp(username,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time) " +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);



    void deleteByIds(List<Integer> ids);


    Emp getById(Integer id);

    void update(Emp emp);
}
