package com.example.mapper;

import com.example.pojo.Emp;
import com.example.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    /*@Select("select e.*, d.name as deptName from emp e left join dept d on e.dept_id = d.id LIMIT #{start},#{pageSize}")
     List<Emp> list(Integer start, Integer pageSize);//按照查询页码和每页记录数查询
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id ")//统计记录数
    Long count();*/

    /*@Select("select e.*, d.name deptName from emp as e left join dept as d on e.dept_id = d.id")
    //使用pagehelper，这句SQL语句不能加分号，否则拼接LIMIT语句会出错
    public List<Emp> list();//用于pagehelper的分页方法*/

     List<Emp> list(EmpQueryParam  param);

    @Select("select * from emp")
     List<Emp> listAll();

    /**
     * 新增员工数据
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")//设置主键回填,把在数据库中生成的id值返回给对象
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    void delete(Integer[] ids);


    Emp getInfo(Integer id);

    //跟据id更新员工基本信息

    void update(Emp emp);

    @MapKey("pos")
    List<Map<String,Object>> countEmpJobData();

    @MapKey("name")
    List<Map> countEmpGenderData();

    @Select("select count(*) from emp where id=#{id} and job=1")
    long countHeadTeacherById(Integer id);

    @Select("select * from emp where username = #{username} and password = #{password}")
    Emp getUsernameAndPassword(Emp emp);
}
