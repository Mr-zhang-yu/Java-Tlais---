package com.zhang.mapper;


import com.zhang.pojo.Emp;
import com.zhang.pojo.QueryParamEmp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;
/**
 * @author Mr.zhang
 * @date 2025/11/24 14:30
 */

/**
 * 员工管理EmpMapper的Mapper接口
 */
@Mapper
public interface EmpMapper {

    List<Emp> getList(QueryParamEmp queryParamEmp);

    void deleteByIds(List<Integer> ids);

    int add(Emp emp);

    Emp getById(Integer id);

    void UpdateEmpAndEmpExpr(Emp emp);

    List<Emp> getAllEmps();
}
