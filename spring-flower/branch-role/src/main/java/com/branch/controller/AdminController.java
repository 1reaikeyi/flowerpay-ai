package com.branch.controller;


import com.branch.model.dto.*;
import com.branch.model.dto.page.EmployeePageDTO;
import com.branch.model.vo.EmployeeVO;
import com.branch.service.*;
import com.branch.model.OperationSuccessEnum;
import com.branch.response.PageParam;
import com.branch.response.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.branch.framework.aop.OperationLogging;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Slf4j
public class AdminController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/register/admin")
    public Result registerAdmin(@Validated @RequestBody EmployeeDTO employeeDTO) {
        employeeService.registerAdmin(employeeDTO);
        return Result.success("register");
    }

    @PostMapping("/register/employee")
    public Result registerEmployee(@Validated @RequestBody EmployeeDTO employeeDTO) {
        employeeService.registerEmployee(employeeDTO);
        return Result.success("register");
    }

    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO) {
        String token = employeeService.login(loginDTO);
        return Result.success(token);
    }

    @OperationLogging(operation = OperationSuccessEnum.CREATE)
    @PostMapping("/logout")
    public Result logout() {
        employeeService.logout();
        return Result.success("logout");
    }
    @PreAuthorize("hasAnyAuthority('admin:post')")
    @OperationLogging(operation = OperationSuccessEnum.READ)
    @GetMapping("/employee")
    public Result readById(@RequestParam Long id) {
        EmployeeVO employeeVO = employeeService.readById(id);
        return Result.success(employeeVO);
    }
    @PreAuthorize("hasAnyAuthority('admin:get')")
    @OperationLogging(operation = OperationSuccessEnum.READ)
    @GetMapping("/all")
    public Result readPage( @Validated EmployeePageDTO employeePageDTO) {
        PageParam<EmployeeVO> employeeVOPageParam = employeeService.readPage(employeePageDTO);
        return Result.success(employeeVOPageParam);
    }
    @PreAuthorize("hasAnyAuthority('admin:delete')")
    @OperationLogging(operation = OperationSuccessEnum.DELETE)
    @DeleteMapping("/employee")
    public Result deleteById(@RequestParam List<Long> ids) {
        employeeService.deleteById(ids);
        return Result.success(ids);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @OperationLogging(operation = OperationSuccessEnum.UPDATE)
    @PutMapping("/password")
    public Result updatePassword(@Validated @RequestBody EditPasswordDTO editPasswordDTO) {
        employeeService.updatePassword(editPasswordDTO);
        return Result.success("layout");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @OperationLogging(operation = OperationSuccessEnum.UPDATE)
    @PutMapping("/employee")
    public Result updateBySelf(@Validated @RequestBody EmployeeDTO employeeDTO) {
        employeeService.updateBySelf(employeeDTO);
        return Result.success(employeeDTO.getId());
    }

    @PreAuthorize("hasAnyAuthority('admin:post')")
    @OperationLogging(operation = OperationSuccessEnum.CREATE)
    @PostMapping("/role/of/employee")
    public Result postRoleTOEmployee(@RequestBody EmployeeRoleDTO employeeRoleDTO) {
        employeeService.postRoleTOEmployee(employeeRoleDTO);
        return Result.success(employeeRoleDTO.getRoleId() + employeeRoleDTO.getUserId());
    }
    @PreAuthorize("hasAnyAuthority('admin:delete')")
    @OperationLogging(operation = OperationSuccessEnum.DELETE)
    @DeleteMapping("/role/of/employee")
    public Result deleteRoleTOEmployee(@RequestBody EmployeeRoleDTO employeeRoleDTO) {
        employeeService.deleteRoleTOEmployee(employeeRoleDTO);
        return Result.success(employeeRoleDTO.getRoleId() + employeeRoleDTO.getUserId());
    }
    @PreAuthorize("hasAnyAuthority('admin:post')")
    @OperationLogging(operation = OperationSuccessEnum.CREATE)
    @PostMapping("/role/of/permission")
    public Result postRoleTOPermission(@RequestBody RolePermissionDTO rolePermissionDTO) {
        employeeService.postRoleTOPermission(rolePermissionDTO);
        return Result.success(rolePermissionDTO.getRoleId() +rolePermissionDTO.getPermissionId());
    }
    @PreAuthorize("hasAnyAuthority('admin:delete')")
    @OperationLogging(operation = OperationSuccessEnum.DELETE)
    @DeleteMapping("/role/of/permission")
    public Result deleteRoleTOPermission(@RequestBody RolePermissionDTO rolePermissionDTO) {
        employeeService.deleteRoleTOPermission(rolePermissionDTO);
        return Result.success(rolePermissionDTO.getRoleId() +rolePermissionDTO.getPermissionId());
    }

}
