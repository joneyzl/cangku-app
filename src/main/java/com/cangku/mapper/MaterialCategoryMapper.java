package com.cangku.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cangku.entity.MaterialCategory;

import java.util.List;

public interface MaterialCategoryMapper extends BaseMapper<MaterialCategory> {
    List<MaterialCategory> findAll();
}