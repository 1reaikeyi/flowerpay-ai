package com.branch.service.Impl;

import com.branch.model.entity.OperateLog;
import com.branch.model.vo.OperateLogVO;
import com.branch.service.mapper.OperateLogMapper;
import com.branch.service.OperateLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.branch.response.PageParam;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 操作日志记录 服务实现类
 * </p>
 *
 * @author flower
 * @since 2026-10-25
 */
@Service
public class OperateLogServiceImpl extends ServiceImpl<OperateLogMapper, OperateLog> implements OperateLogService {

    @Override
    public void deleteByIds(List<Long> ids) {
        this.removeByIds(ids);
    }

    @Override
    public PageParam<OperateLogVO> readPage(OperateLog operateLog) {
        return null;
    }
}
