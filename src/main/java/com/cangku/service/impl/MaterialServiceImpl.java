package com.cangku.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cangku.entity.Material;
import com.cangku.mapper.MaterialMapper;
import com.cangku.service.MaterialService;
import org.springframework.stereotype.Service;

@Service
public class MaterialServiceImpl extends ServiceImpl<MaterialMapper, Material> implements MaterialService {
}