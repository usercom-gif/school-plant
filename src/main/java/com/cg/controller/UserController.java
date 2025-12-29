package com.cg.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cg.base.R;
import com.cg.base.ResultCodeEnum;
import com.cg.dto.AddUserDTO;
import com.cg.dto.GetUserListDTO;
import com.cg.dto.LoginDTO;
import com.cg.entity.SysUser;
import com.cg.service.ISysUserService;
import com.cg.vo.UserListVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 用户控制器
 * </p>
 *
 * @author author
 * @since 2025-12-28
 */
@RestController
@RequestMapping("/user")
@Api(tags = "用户管理")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private ISysUserService sysUserService;

    @PostMapping("/login")
    @ApiOperation("用户登录")
    public R<String> login(@Validated @RequestBody LoginDTO loginDTO) {
        try {
            // 1. 验证用户登录 (password is already MD5 hashed from frontend)
            SysUser sysUser = sysUserService.login(loginDTO.getUsername(), loginDTO.getPassword());

            // 2. 生成Token
            StpUtil.login(sysUser.getId());
            String token = StpUtil.getTokenValue();

            log.info("用户 {} 登录成功，token: {}", sysUser.getUsername(), token);
            return R.Success(token);
        } catch (Exception e) {
            log.error("用户登录失败: {}", e.getMessage());
            String message = e.getMessage();
            if ("用户不存在".equals(message)) {
                return R.Failed(ResultCodeEnum.USER_DOES_NOT_EXIST.getCode(), ResultCodeEnum.USER_DOES_NOT_EXIST.getMessage());
            } else if ("登录账户或密码错误,请重新输入!".equals(message)) {
                return R.Failed(ResultCodeEnum.PASSWORD_FAIL.getCode(), ResultCodeEnum.PASSWORD_FAIL.getMessage());
            } else {
                return R.Failed(message);
            }
        }
    }

    @PostMapping("/logout")
    @ApiOperation("用户登出")
    public R<String> logout() {
        StpUtil.logout();
        return R.Success("登出成功");
    }

    @PostMapping("/test-count")
    @ApiOperation("测试用户总数")
    public R<Long> testUserCount() {
        try {
            long count = sysUserService.count();
            return R.Success(Long.valueOf(count));
        } catch (Exception e) {
            log.error("测试用户总数失败: {}", e.getMessage());
            return R.Failed("测试用户总数失败");
        }
    }

    @PostMapping("/list")
    @ApiOperation("分页查询用户列表")
    public R<Page<UserListVO>> getUserList(@RequestBody GetUserListDTO dto) {
        try {
            Page<UserListVO> page = sysUserService.getUserList(dto);
            log.info("查询用户列表成功，返回 {} 条记录", page.getRecords().size());
            return R.Success(page);
        } catch (Exception e) {
            log.error("查询用户列表失败: {}", e.getMessage(), e);
            return R.Failed("查询用户列表失败: " + e.getMessage());
        }
    }

    @PostMapping("/register")
    @ApiOperation("用户注册")
    public R<String> register(@Validated @RequestBody AddUserDTO dto) {
        try {
            // 前端应该已经将密码MD5加密，直接使用
            SysUser sysUser = sysUserService.register(dto);
            return R.Success("注册成功");
        } catch (Exception e) {
            log.error("用户注册失败: {}", e.getMessage());
            return R.Failed(e.getMessage());
        }
    }
}