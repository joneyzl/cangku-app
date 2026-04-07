package com.cangku.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cangku.entity.QualityInspection;
import com.cangku.mapper.QualityInspectionMapper;
import com.cangku.service.QualityInspectionService;
import org.springframework.stereotype.Service;

@Service
public class QualityInspectionServiceImpl extends ServiceImpl<QualityInspectionMapper, QualityInspection> implements QualityInspectionService {
}