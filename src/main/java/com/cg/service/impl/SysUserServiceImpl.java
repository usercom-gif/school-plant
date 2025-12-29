package com.cg.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cg.dto.AddUserDTO;
import com.cg.dto.GetUserListDTO;
import com.cg.entity.SysUser;
import com.cg.mapper.SysUserMapper;
import com.cg.service.ISysUserService;
import com.cg.vo.UserListVO;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 系统用户表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-28
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {

    private static final Logger log = LoggerFactory.getLogger(SysUserServiceImpl.class);

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public SysUser getByUsername(String username) {
        return sysUserMapper.selectByUsername(username);
    }

    //用户登陆
    @Override
    public SysUser login(String username, String passwordMd5) {
        // 1. 根据用户名查询用户
        SysUser sysUser = sysUserMapper.selectByUsername(username);
        if (sysUser == null) {
            throw new RuntimeException("用户不存在");
        }

        // 2. 检查用户状态
        if (sysUser.getStatus() == 0) {
            throw new RuntimeException("用户已被禁用");
        }

        // 3. 验证密码 (passwordMd5 is already MD5 hashed from frontend)
        // Compare directly with stored MD5 hash in database
        if (!passwordMd5.equals(sysUser.getPassword())) {
            throw new RuntimeException("登录账户或密码错误,请重新输入!");
        }

        return sysUser;
    }

    //用户查询
    @Override
    public Page<UserListVO> getUserList(GetUserListDTO dto) {
        // Debug: Log the input parameters
        System.out.println("getUserList called with: pageNum=" + dto.getPageNum() + ", pageSize=" + dto.getPageSize() +
                          ", username='" + dto.getUsername() + "', realName='" + dto.getRealName() +
                          "', roleType=" + dto.getRoleType() + ", status=" + dto.getStatus());

        // 验证分页参数
        if (dto.getPageNum() == null || dto.getPageNum() <= 0) {
            dto.setPageNum(1);
        }
        if (dto.getPageSize() == null || dto.getPageSize() <= 0) {
            dto.setPageSize(10);
        }

        // 构建查询条件
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();

        // 用户名模糊查询
        if (StringUtils.hasText(dto.getUsername())) {
            queryWrapper.like(SysUser::getUsername, dto.getUsername());
            System.out.println("Adding username filter: " + dto.getUsername());
        }

        // 真实姓名模糊查询
        if (StringUtils.hasText(dto.getRealName())) {
            queryWrapper.like(SysUser::getRealName, dto.getRealName());
            System.out.println("Adding realName filter: " + dto.getRealName());
        }

        // 角色类型查询
        if (dto.getRoleType() != null) {
            queryWrapper.eq(SysUser::getRoleType, dto.getRoleType());
            System.out.println("Adding roleType filter: " + dto.getRoleType());
        }

        // 状态查询
        if (dto.getStatus() != null) {
            queryWrapper.eq(SysUser::getStatus, dto.getStatus());
            System.out.println("Adding status filter: " + dto.getStatus());
        }

        // 按创建时间倒序排列
        queryWrapper.orderByDesc(SysUser::getCreateTime);

        try {
            // 执行分页查询
            Page<SysUser> page = new Page<>(dto.getPageNum(), dto.getPageSize());
            Page<SysUser> resultPage = this.page(page, queryWrapper);

            // Debug: Log the results
            System.out.println("Query returned " + resultPage.getRecords().size() + " records out of " + resultPage.getTotal() + " total");

            // 转换为VO对象
            List<UserListVO> voList = resultPage.getRecords().stream()
                    .map(this::convertToVO)
                    .collect(Collectors.toList());

            // 创建新的分页对象
            Page<UserListVO> voPage = new Page<>();
            voPage.setRecords(voList);
            voPage.setCurrent(resultPage.getCurrent());
            voPage.setSize(resultPage.getSize());
            voPage.setTotal(resultPage.getTotal());
            voPage.setPages(resultPage.getPages());

            return voPage;
        } catch (Exception e) {
            System.err.println("分页查询发生异常: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("分页查询失败: " + e.getMessage(), e);
        }
    }

    /**
     * 将SysUser转换为UserListVO
     */
    private UserListVO convertToVO(SysUser sysUser) {
        UserListVO vo = new UserListVO();
        BeanUtils.copyProperties(sysUser, vo);

        // 设置角色名称
        if (sysUser.getRoleType() != null) {
            switch (sysUser.getRoleType()) {
                case 0:
                    vo.setRoleName("超管");
                    break;
                case 1:
                    vo.setRoleName("学生");
                    break;
                case 2:
                    vo.setRoleName("教职工");
                    break;
                case 3:
                    vo.setRoleName("园艺社成员");
                    break;
                default:
                    vo.setRoleName("未知");
            }
        }

        // 设置状态名称
        if (sysUser.getStatus() != null) {
            vo.setStatusName(sysUser.getStatus() == 1 ? "正常" : "禁用/注销");
        }

        return vo;
    }


    //用户注册
    @Override
    public SysUser register(AddUserDTO dto) {
        // 1. 检查用户名是否已存在
        SysUser existingUser = this.getByUsername(dto.getUsername());
        if (existingUser != null) {
            throw new RuntimeException("用户名已存在");
        }

        // 2. 创建新用户
        SysUser sysUser = new SysUser();
        sysUser.setUsername(dto.getUsername());
        sysUser.setPassword(dto.getPassword()); // Password is already MD5 hashed from frontend
        sysUser.setRealName(dto.getRealName());
        sysUser.setPhone(dto.getPhone());
        sysUser.setRoleType(dto.getRoleType());
        sysUser.setClassId(dto.getClassId());
        sysUser.setStatus(1); // 默认正常状态

        // 3. 保存用户
        this.save(sysUser);
        return sysUser;
    }
}