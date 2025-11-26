package com.zhang.service;

/**
 * @author Mr.zhang
 * @date 2025/11/24 14:31
 */

import com.zhang.pojo.Emp;
import com.zhang.pojo.PageResult;
import com.zhang.pojo.QueryParamEmp;

import java.util.List;

/**
 * 员工管理的EmpService层
 */
public interface EmpService {
    /**
     * 实现分页查询
     * @param queryParamEmp 封装了对应的请求参数
     * @return 返回一个PageResult结果实体类，该类中封装了total员工总数，rows查询的员工信息
     */
    PageResult getPageList(QueryParamEmp queryParamEmp);

    /**
     * 实现批量删除员工数据
     * @param ids 请求参数为一个List数组使用了@RequestParam注解
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 添加员工信息及其工作经历
     * @param emp 封装到Emp实体类中，工作经历封装到其中的exprList集合中
     */
    void addEmpAndEmpExpr(Emp emp);

    /**
     * 根据id查询员工数据信息
     * @return 返回一个员工包装类
     */
    Emp getById(Integer id);

    /**
     * 修改员工数据信息
     * @param emp 封装的员工数据
     */
    void UpdateEmpAndEmpExpr(Emp emp);

    /**
     * 查询全部员工
     * @return
     */
    List<Emp> getAllEmps();
}
