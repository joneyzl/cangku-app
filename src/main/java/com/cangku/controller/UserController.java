package com.cangku.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    // 模拟用户数据
    private static List<Map<String, Object>> userList = new ArrayList<>();
    private static List<Map<String, Object>> roleList = new ArrayList<>();
    private static int nextId = 3;

    static {
        // 初始化用户数据
        Map<String, Object> user1 = new HashMap<>();
        user1.put("id", 1);
        user1.put("username", "admin");
        user1.put("realName", "管理员");
        user1.put("email", "admin@example.com");
        user1.put("phone", "13800138000");
        user1.put("roleId", 1);
        user1.put("roleName", "管理员");
        user1.put("status", 1);
        user1.put("createTime", "2023-04-01 10:00:00");
        userList.add(user1);

        Map<String, Object> user2 = new HashMap<>();
        user2.put("id", 2);
        user2.put("username", "user");
        user2.put("realName", "普通用户");
        user2.put("email", "user@example.com");
        user2.put("phone", "13900139000");
        user2.put("roleId", 2);
        user2.put("roleName", "用户");
        user2.put("status", 1);
        user2.put("createTime", "2023-04-01 11:00:00");
        userList.add(user2);

        // 初始化角色数据
        Map<String, Object> role1 = new HashMap<>();
        role1.put("id", 1);
        role1.put("roleName", "管理员");
        roleList.add(role1);

        Map<String, Object> role2 = new HashMap<>();
        role2.put("id", 2);
        role2.put("roleName", "用户");
        roleList.add(role2);
    }

    @GetMapping("/list")
    public Map<String, Object> getUserList(@RequestParam("page") Integer page, @RequestParam("limit") Integer limit, 
                                         @RequestParam(value = "username", required = false) String username, 
                                         @RequestParam(value = "roleId", required = false) Integer roleId) {
        Map<String, Object> result = new HashMap<>();

        // 模拟分页查询
        List<Map<String, Object>> filteredList = new ArrayList<>();
        for (Map<String, Object> user : userList) {
            boolean match = true;
            if (username != null && !username.isEmpty() && !user.get("username").toString().contains(username)) {
                match = false;
            }
            if (roleId != null && !user.get("roleId").equals(roleId)) {
                match = false;
            }
            if (match) {
                filteredList.add(user);
            }
        }

        // 计算分页
        int start = (page - 1) * limit;
        int end = Math.min(start + limit, filteredList.size());
        List<Map<String, Object>> pageList = filteredList.subList(start, end);

        result.put("code", 200);
        result.put("message", "获取用户列表成功");
        result.put("data", pageList);
        result.put("total", filteredList.size());

        return result;
    }

    @PostMapping("/add")
    public Map<String, Object> addUser(@RequestBody Map<String, Object> user) {
        Map<String, Object> result = new HashMap<>();

        // 生成新用户 ID
        user.put("id", nextId++);
        user.put("createTime", "2023-04-01 12:00:00");

        // 查找角色名称
        for (Map<String, Object> role : roleList) {
            if (role.get("id").equals(user.get("roleId"))) {
                user.put("roleName", role.get("roleName"));
                break;
            }
        }

        // 添加到用户列表
        userList.add(user);

        result.put("code", 200);
        result.put("message", "添加用户成功");
        result.put("data", user);

        return result;
    }

    @PutMapping("/update")
    public Map<String, Object> updateUser(@RequestBody Map<String, Object> user) {
        Map<String, Object> result = new HashMap<>();

        // 查找并更新用户
        for (Map<String, Object> existingUser : userList) {
            if (existingUser.get("id").equals(user.get("id"))) {
                existingUser.put("username", user.get("username"));
                existingUser.put("realName", user.get("realName"));
                existingUser.put("email", user.get("email"));
                existingUser.put("phone", user.get("phone"));
                existingUser.put("roleId", user.get("roleId"));
                existingUser.put("status", user.get("status"));

                // 查找角色名称
                for (Map<String, Object> role : roleList) {
                    if (role.get("id").equals(user.get("roleId"))) {
                        existingUser.put("roleName", role.get("roleName"));
                        break;
                    }
                }

                result.put("code", 200);
                result.put("message", "更新用户成功");
                result.put("data", existingUser);
                return result;
            }
        }

        result.put("code", 404);
        result.put("message", "用户不存在");
        return result;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteUser(@PathVariable("id") Integer id) {
        Map<String, Object> result = new HashMap<>();

        // 查找并删除用户
        for (Map<String, Object> user : userList) {
            if (user.get("id").equals(id)) {
                userList.remove(user);
                result.put("code", 200);
                result.put("message", "删除用户成功");
                return result;
            }
        }

        result.put("code", 404);
        result.put("message", "用户不存在");
        return result;
    }

    @GetMapping("/roles")
    public Map<String, Object> getRoles() {
        Map<String, Object> result = new HashMap<>();

        result.put("code", 200);
        result.put("message", "获取角色列表成功");
        result.put("data", roleList);

        return result;
    }
}
