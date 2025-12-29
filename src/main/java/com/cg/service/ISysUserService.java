package com.cg.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cg.dto.AddUserDTO;
import com.cg.dto.GetUserListDTO;
import com.cg.entity.SysUser;
import com.cg.vo.UserListVO;

import java.util.List;

/**
 * <p>
 * 系统用户表 服务类
 * </p>
 *
 * @author author
 * @since 2025-12-28
 */
public interface ISysUserService extends IService<SysUser> {

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return SysUser
     */
    SysUser getByUsername(String username);

    /**
     * 用户登录
     * @param username 用户名
     * @param passwordMd5 MD5加密后的密码（来自前端）
     * @return SysUser
     */
    SysUser login(String username, String passwordMd5);

    /**
     * 用户注册
     * @param dto 注册参数
     * @return SysUser
     */
    SysUser register(AddUserDTO dto);

    /**
     * 分页查询用户列表
     * @param dto 查询参数
     * @return Page<UserListVO>
     */
    Page<UserListVO> getUserList(GetUserListDTO dto);
}