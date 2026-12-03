package com.branch.service.impl;

import com.branch.model.entity.LoginLog;
import com.branch.service.mapper.LoginLogMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.branch.response.PageParam;
import com.branch.service.LoginLogService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 系统访问记录 服务实现类
 * </p>
 *
 * @author flower
 * @since 2026-10-25
 */
@Service
public class LoginLogServiceImpl extends ServiceImpl<LoginLogMapper, LoginLog> implements LoginLogService {

    @Override
    public PageParam<LoginLog> read() {
        return null;
    }

    @Override
    public void deleteRole(List<Long> ids) {

    }
}
