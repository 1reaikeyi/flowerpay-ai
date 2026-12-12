package com.branch.service;

import com.branch.model.vo.HouseResultVo;
import com.branch.service.mapper.HouseSearchMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 地图找房搜索服务：数据来自 PostgreSQL 的 tb_district、tb_house 表
 */
@Service
public class HouseSearchService {

    @Autowired
    private HouseSearchMapper houseSearchMapper;

    /**
     * 地图找房：按行政区聚合房源套数和均价
     */
    public List<HouseResultVo> searchDistrict() {
        return this.houseSearchMapper.selectDistrictSummary();
    }
}
