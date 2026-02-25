package com.rbac.service;

import com.rbac.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {
    
    /**
     * 根据用户名查询用户
     */
    User getByUsername(String username);
    
    /**
     * 分配角色
     */
    void assignRoles(Long userId, List<Long> roleIds);
    
    /**
     * 获取用户角色编码列表
     */
    List<String> getUserRoleCodes(Long userId);
    
    /**
     * 获取用户权限编码列表
     */
    List<String> getUserPermissionCodes(Long userId);
    
    /**
     * 检查用户是否有权限
     */
    boolean hasPermission(Long userId, String permissionCode);
}