package com.example.pojo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OperateLog {
    private Integer id; //ID
    private Integer operateEmpId; //操作人ID
    private LocalDateTime operateTime; //操作时间
    private String className; //操作的类名
    private String methodName; //操作的方法名
    private String methodParams; //方法参数
    private String returnValue; //返回值
    private Long costTime; //耗时
    private String info; //详细信息
    
    // 关联查询字段
    private String operateEmpName; //操作人姓名
}
