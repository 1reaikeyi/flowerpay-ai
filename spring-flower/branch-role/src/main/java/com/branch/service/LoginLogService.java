package com.branch.service;

import com.branch.model.entity.LoginLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.branch.response.PageParam;

import java.util.List;

/**
 * <p>
 * 系统访问记录 服务类
 * </p>
 *
 * @author flower
 * @since 2026-10-25
 */
public interface LoginLogService extends IService<LoginLog> {

    PageParam<LoginLog> read();

    void deleteRole(List<Long> ids);
}
