package com.branch.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.branch.model.dto.RoleDTO;
import com.branch.model.dto.page.RolePageDTO;
import com.branch.model.entity.Role;
import com.branch.model.vo.RoleVO;
import com.branch.service.mapper.RoleMapper;
import com.branch.service.RoleService;
import com.branch.constant.ErrorConstant;
import com.branch.exception.ModelFailedException;
import org.springframework.stereotype.Service;
import com.branch.response.PageParam;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 角色表 服务实现类
 * </p>
 *
 * @author flower
 * @since 2026-10-16
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
    @Override
    public RoleDTO createRole(RoleDTO roleDTO) {
        Role role = BeanUtil.toBean(roleDTO, Role.class);
        this.save(role);
        RoleDTO dto = BeanUtil.toBean(role, RoleDTO.class);
        return dto;
    }
    @Override
    public PageParam<RoleVO> read(RolePageDTO rolePageDTO) {
        IPage page = new Page(rolePageDTO.getPage(),rolePageDTO.getPageSize());
        IPage<Role> roles = this.page(page);
        List<RoleVO> voList = roles.getRecords().stream()
                .map(role -> BeanUtil.copyProperties(role, RoleVO.class))
                .collect(Collectors.toList());
        PageParam<RoleVO> result = new PageParam<>();
        result.setTotal(roles.getTotal());
        result.setList(voList);                         // 当前页数据
        result.setPageNum(roles.getCurrent());  // 当前页码
        result.setPageSize(roles.getSize());    // 每页条数
        return result;
    }

    @Override
    public void updateRole(RoleDTO roleDTO) {
        if (roleDTO.getId() == null) {
            throw new ModelFailedException(ErrorConstant.OPERATION_ERROR);
        }
    }

    @Override
    public void deleteRole(List<Long> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            throw new ModelFailedException(ErrorConstant.OPERATION_ERROR);
        }
        this.removeByIds(ids);
    }
}
