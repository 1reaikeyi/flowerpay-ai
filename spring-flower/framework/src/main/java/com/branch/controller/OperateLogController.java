package com.branch.controller;

import com.branch.model.entity.OperateLog;
import com.branch.model.vo.OperateLogVO;
import com.branch.response.PageParam;
import com.branch.response.Result;
import com.branch.service.OperateLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 操作日志记录 前端控制器
 * </p>
 *
 * @author flower
 * @since 2026-10-25
 */
@RestController
@RequestMapping("/operate/log")
public class OperateLogController {

    @Autowired
    private OperateLogService operateLogService;
    @GetMapping
    public Result read(@RequestBody OperateLog operateLog) {
        PageParam<OperateLogVO> operateLogVOPageParam = operateLogService.readPage(operateLog);
        return Result.success(operateLogVOPageParam);
    }
    @DeleteMapping
    public Result delete(List<Long> ids) {
        operateLogService.deleteByIds(ids);
        return Result.success(ids);
    }
}
