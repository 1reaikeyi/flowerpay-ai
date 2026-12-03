package com.branch.service;




import com.baomidou.mybatisplus.extension.service.IService;
import com.branch.model.dto.*;
import com.branch.model.dto.page.EmployeePageDTO;
import com.branch.model.entity.Employee;
import com.branch.model.vo.EmployeeVO;
import com.branch.response.PageParam;

import java.util.List;

/**
 * 员工 Service（对应 employee 表）
 */

public interface EmployeeService extends IService<Employee> {

    Employee findEmployeename(String username);

    void registerAdmin(EmployeeDTO employeeDTO);
    void registerEmployee(EmployeeDTO employeeDTO);
    String login(LoginDTO loginDTO);
    void logout();

    EmployeeVO readById(Long id);
    PageParam<EmployeeVO> readPage(EmployeePageDTO employeePageDTO);
    void updateBySelf(EmployeeDTO employeeDTO);
    void deleteById(List<Long> ids);
    void updatePassword(EditPasswordDTO editPasswordDTO);

    void postRoleTOEmployee(EmployeeRoleDTO employeeRoleDTO);

    void deleteRoleTOEmployee(EmployeeRoleDTO employeeRoleDTO);

    void postRoleTOPermission(RolePermissionDTO rolePermissionDTO);

    void deleteRoleTOPermission(RolePermissionDTO rolePermissionDTO);
}
