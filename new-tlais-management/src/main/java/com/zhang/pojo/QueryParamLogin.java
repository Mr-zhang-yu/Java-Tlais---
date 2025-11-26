package com.zhang.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Mr.zhang
 * @date 2025/11/26 12:18
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QueryParamLogin {
    private Integer id;
    private String username;
    private String name;
    private String token;
}
