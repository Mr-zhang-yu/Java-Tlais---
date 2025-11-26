package com.zhang.mapper;

import com.zhang.pojo.Emp;
import com.zhang.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/25 11:54
 */
@Mapper
public interface EmpExprMapper {
    /**
     * 批量保存员工的工作经历信息
     */
    /**
     * MyBatis注解，用于配置INSERT操作返回主键值
     *
     * useGeneratedKeys = true 表示使用数据库自动生成的主键
     * keyProperty = "id" 表示将生成的主键值设置到参数对象的id属性中
     */
    void addExpr(List<EmpExpr> exprList);

    /**
     * 删除员工对应的工作经历
     * @param list
     */
    void deleteByIds(List<Integer> empIds);
}
