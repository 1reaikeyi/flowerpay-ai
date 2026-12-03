package com.branch.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.branch.model.dto.ArticleDetailDTO;
import com.branch.model.dto.ArticleDetailPageDTO;
import com.branch.model.entity.ArticleDetail;
import com.branch.model.vo.ArticleDetailVO;
import com.branch.response.PageParam;

import java.util.List;

/**
 * 文章服务接口 - 定义文章相关业务操作
 */
public interface ArticleDetailService extends IService<ArticleDetail> {

    ArticleDetailDTO create(ArticleDetailDTO articleDetailDTO);
    ArticleDetailVO readCache(Long id);
    void updateCache(ArticleDetailDTO articleDetail);
    void deleteCache(List<Long> ids);

    PageParam<ArticleDetailVO> queryPublishedPage(ArticleDetailPageDTO articleDetailPageDTO);
}