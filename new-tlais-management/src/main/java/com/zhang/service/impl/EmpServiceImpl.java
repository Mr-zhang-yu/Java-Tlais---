package com.zhang.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zhang.mapper.EmpExprMapper;
import com.zhang.mapper.EmpMapper;
import com.zhang.pojo.Emp;
import com.zhang.pojo.EmpExpr;
import com.zhang.pojo.PageResult;
import com.zhang.pojo.QueryParamEmp;
import com.zhang.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * @author Mr.zhang
 * @date 2025/11/24 14:31
 */

/**
 * 员工管理的EmpServiceImpl层
 */
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    /**
     *
     * @param queryParamEmp 封装了对应的请求参数
     * @return 返回结果实体类
     */
    @Override
    public PageResult getPageList(QueryParamEmp queryParamEmp) {
        //1.使用分页插件，规定分页的参数
        PageHelper.startPage(queryParamEmp.getPage(), queryParamEmp.getPageSize());
        //2.得到查询结果
        List<Emp> empList = empMapper.getList(queryParamEmp);
        //3.使用PageHelper插件中的Page方法，将emplist强转为Page<Emp>
        Page<Emp> page = (Page<Emp>) empList;
        //4.返回PageResult结果类
        return new PageResult(page.getTotal(), page.getResult());
    }

    /**
     * @param ids 请求参数为一个List数组使用了@RequestParam注解
     */
    @Override
    public void deleteByIds(List<Integer> ids) {
        empMapper.deleteByIds(ids);
    }

    /**
     *
     * @param emp 封装到Emp实体类中，工作经历封装到其中的exprList集合中
     * @Transactional(rollbackFor = {Exception.class}) 数据库事务连携机制，若出现异常事务回滚
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void addEmpAndEmpExpr(Emp emp) {
        //1.添加员工的基本信息
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.add(emp);
        Integer empId = emp.getId();
        //2.添加员工的工作经历信息
        List<EmpExpr> empList = emp.getExprList();
        if (!CollectionUtils.isEmpty(empList)) {
            //遍历exprList集合为其中的empId赋值
            empList.forEach(empExpr -> {
                empExpr.setEmpId(empId);
            });
            empExprMapper.addExpr(empList);
        }
    }

    /**
     * 根据id查询员工数据信息
     * @param id 查询条件
     * @return 返回一个对象的包装类
     */
    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id);
    }

    /**
     *
     * @param emp 封装的员工数据
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void UpdateEmpAndEmpExpr(Emp emp) {
        //1.根据id修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.UpdateEmpAndEmpExpr(emp);
        //2.根据id修改员工工作经历信息
        //2.1现根据id删除对应员工的工作经历信息
        empExprMapper.deleteByIds(Arrays.asList(emp.getId()));
        //2.2再添加这个员工新的工作经历
        //2.2.1先获取该员工的工作经历列表
        List<EmpExpr> exprList = emp.getExprList();
        //2.2.2再判断员工是否有工作经历
        if (!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            //2.2.3插入新的员工数据
            empExprMapper.addExpr(exprList);
        }
    }

    /**
     *
     * @return 返回一个封装了全部Emp信息的集合
     */
    @Override
    public List<Emp> getAllEmps() {
        List<Emp> empList = empMapper.getAllEmps();
        return empList;
    }
}
