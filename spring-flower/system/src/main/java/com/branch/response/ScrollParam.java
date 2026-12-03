package com.branch.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 *
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ScrollParam<T> {
    /**
     * 数据列表
     */
    private List<T> list;

    /**
     * 本次查询最后一条数据的时间戳（也就是下一次查询的 max）
     */
    private Long minTime;

    /**
     * 偏移量（也就是下一次查询的 offset）
     */
    private Long offset;
}
