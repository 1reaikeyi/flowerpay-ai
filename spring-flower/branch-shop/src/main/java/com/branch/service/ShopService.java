package com.branch.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.branch.model.dto.ShopDTO;
import com.branch.model.entity.Shop;
import com.branch.response.ScrollParam;

public interface ShopService extends IService<Shop> {


    ShopDTO createShop(ShopDTO shopDTO);

    ScrollParam queryByType(Long typeId, Long lastId, Long offset, Double x, Double y);
}
