package com.branch.controller;

import com.branch.model.OperationSuccessEnum;
import com.branch.model.dto.UserAddressDTO;
import com.branch.model.vo.UserAddressVO;
import com.branch.service.UserAddressService;

import com.branch.response.ScrollParam;
import com.branch.response.Result;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.branch.framework.aop.OperationLogging;

import java.util.List;

@RestController
@RequestMapping("/user/address")
public class UserAddressController {
    @Autowired
    private UserAddressService userAddressService;


    @PreAuthorize("hasRole('USER')")
    @OperationLogging(operation = OperationSuccessEnum.CREATE)
    @PostMapping
    public Result createAddress(@RequestBody UserAddressDTO userAddressDTO) {
        UserAddressDTO dto = userAddressService.create(userAddressDTO);
        return Result.success(dto);
    }

    @PreAuthorize("hasRole('USER')")
    @OperationLogging(operation = OperationSuccessEnum.READ)
    @GetMapping("default")
    public Result readDefaultAddress() {
        UserAddressVO defaultAddressVO = userAddressService.readDefaultAddress();
        return Result.success(defaultAddressVO);
    }
    @PreAuthorize("hasRole('USER')")
    @OperationLogging(operation = OperationSuccessEnum.READ)
    @GetMapping("/all")
    public Result readAddress(Long offset, Long current) {
        ScrollParam<UserAddressVO> scrollParam = userAddressService.readPage(offset,current);
        return Result.success(scrollParam);
    }
    @PreAuthorize("hasRole('USER')")
    @OperationLogging(operation = OperationSuccessEnum.UPDATE)
    @PutMapping("/default/{id}")
    public Result updateDefaultAddress(@PathVariable Long id) {
        userAddressService.updateDefaultAddress(id);
        return Result.success();
    }
    @PreAuthorize("hasRole('USER')")
    @OperationLogging(operation = OperationSuccessEnum.UPDATE)
    @PutMapping
    public Result updateAddress(@RequestBody UserAddressDTO userAddressDTO) {
        userAddressService.updateAddress(userAddressDTO);
        return Result.success();
    }
    @PreAuthorize("hasRole('USER')")
    @OperationLogging(operation = OperationSuccessEnum.DELETE)
    @DeleteMapping
    public Result deleteAddress(List<Long> ids) {
        userAddressService.deleteAddress(ids);
        return Result.success();
    }

}
