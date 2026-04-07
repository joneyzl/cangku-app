package com.cangku.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cangku.entity.Role;
import com.cangku.mapper.RoleMapper;
import com.cangku.service.RoleService;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
}