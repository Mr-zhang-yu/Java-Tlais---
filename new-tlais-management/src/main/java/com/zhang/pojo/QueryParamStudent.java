package com.zhang.pojo;

import lombok.Data;

/**
 * @author Mr.zhang
 * @date 2025/11/25 17:47
 */
@Data
public class QueryParamStudent {
    private String name;
    private Integer degree;
    private Integer clazzId;
    private Integer page = 1;
    private Integer pageSize = 10;
}
