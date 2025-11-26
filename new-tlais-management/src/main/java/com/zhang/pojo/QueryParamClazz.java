package com.zhang.pojo;

import lombok.Data;

import java.time.LocalDate;

/**
 * @author Mr.zhang
 * @date 2025/11/25 15:49
 */
@Data
public class QueryParamClazz {
    private String name;
    private LocalDate begin;
    private LocalDate end;
    private Integer page = 1;
    private Integer pageSize = 1;

}
