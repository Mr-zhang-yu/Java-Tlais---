package com.zhang.pojo;

import lombok.Data;

import java.time.LocalDate;

/**
 * @author Mr.zhang
 * @date 2025/11/24 14:37
 */
@Data
public class QueryParamEmp {
    private String name;
    private Integer gender;
    private LocalDate begin;
    private LocalDate end;
    private Integer page = 1;
    private Integer pageSize = 10;
}
