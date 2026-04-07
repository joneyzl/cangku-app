package com.cangku.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cangku.entity.User;

public interface UserService extends IService<User> {
    User findByUsername(String username);
    User login(String username, String password);
}