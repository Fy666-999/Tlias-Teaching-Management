package com.example.mapper;

import com.example.pojo.Clazz;
import com.example.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface ClazzMapper {
    @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,update_time,create_time) values (#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{updateTime},#{createTime})")
    void addClazz(Clazz clazz);

    @Select("select * from clazz ORDER BY update_time DESC")
    List<Clazz> list();

    List<Clazz> page(ClazzQueryParam param);

    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);

    @Select("select * from clazz where id=#{id}")
    Clazz getById(Integer id);

    @Update("update clazz set name=#{name},room=#{room},begin_date=#{beginDate},end_date=#{endDate},master_id=#{masterId},subject=#{subject},update_time=#{updateTime} where id=#{id}")
    void update(Clazz clazz);

    @Select("select count(*) from student where clazz_id=#{clazzId}")
    long countStudentByClazzId(Integer clazzId);
    @MapKey("name")
    List<Map<String, Object>> countStudentCountData();
}
