package com.example.pojo;

import lombok.Data;

@Data
public class EmpLogQueryParam {
    private Integer page = 1;
    private Integer pageSize = 10;
}
