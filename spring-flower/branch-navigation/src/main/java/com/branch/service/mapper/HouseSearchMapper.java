package com.branch.service.mapper;

import com.branch.model.vo.HouseResultVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 地图找房 Mapper：按行政区聚合房源套数和均价（对应 tb_district、tb_house 表）
 */
@Mapper
public interface HouseSearchMapper {

    /**
     * 以行政区为主表左连接房源，统计每个行政区的房源数量和均价
     */
    @Select("""
            SELECT d.code                                        AS code,
                   d.name                                        AS name,
                   COALESCE(ROUND(AVG(h.price), 2)::text, '0.00') AS price,
                   COUNT(h.id)                                   AS total,
                   d.longitude                                   AS longitude,
                   d.latitude                                    AS latitude
            FROM tb_district d
                     LEFT JOIN tb_house h ON h.district_code = d.code
            GROUP BY d.code, d.name, d.longitude, d.latitude
            ORDER BY d.code
            """)
    List<HouseResultVo> selectDistrictSummary();
}
