package com.example.mapper;

import com.example.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Select("select * from dept ORDER BY update_time DESC")
    List<Dept> findallDept();

    @Delete("delete from dept where id=#{id}")
    void deleteById(Integer id);

    @Insert("insert into dept(name,update_time,create_time) values (#{name},#{updateTime},#{createTime})")
    void addDept(Dept dept);

    @Select("select * from dept where id=#{id}")
    Dept getById(Integer id);

    @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);

    @Select("select count(*) from emp where dept_id=#{deptId}")
    long countEmpByDeptId(Integer deptId);
}
