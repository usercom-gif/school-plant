package com.cg.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * <p>
 * 用户注册DTO
 * </p>
 *
 * @author author
 * @since 2025-12-28
 */
@Data
@ApiModel(value = "AddUserDTO", description = "用户注册参数")
public class AddUserDTO {

    @ApiModelProperty(value = "登录账号", required = true)
    @NotBlank(message = "登录账号不能为空")
    @Size(max = 50, message = "登录账号长度不能超过50个字符")
    private String username;

    @ApiModelProperty(value = "密码", required = true)
    @NotBlank(message = "密码不能为空")
    @Size(max = 100, message = "密码长度不能超过100个字符")
    private String password;

    @ApiModelProperty(value = "真实姓名", required = true)
    @NotBlank(message = "真实姓名不能为空")
    @Size(max = 50, message = "真实姓名长度不能超过50个字符")
    private String realName;

    @ApiModelProperty(value = "联系方式")
    @Size(max = 20, message = "联系方式长度不能超过20个字符")
    private String phone;

    @ApiModelProperty(value = "角色类型: 0-超管, 1-学生, 2-教职工, 3-园艺社成员", required = true)
    @NotNull(message = "角色类型不能为空")
    private Integer roleType;

    @ApiModelProperty(value = "关联班级ID (仅学生)")
    private Long classId;

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRealName() {
        return realName;
    }

    public String getPhone() {
        return phone;
    }

    public Integer getRoleType() {
        return roleType;
    }

    public Long getClassId() {
        return classId;
    }
}