package com.cangku.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cangku.entity.Permission;

import java.util.List;

public interface PermissionMapper extends BaseMapper<Permission> {
    List<Permission> findByRoleId(Long roleId);
    List<Permission> findByUserId(Long userId);
}