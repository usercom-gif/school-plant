package com.cg.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 用户列表查询DTO
 * </p>
 *
 * @author author
 * @since 2025-12-28
 */
@Data
@ApiModel(value = "GetUserListDTO", description = "用户列表查询参数")
public class GetUserListDTO {

    @ApiModelProperty(value = "当前页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页条数", example = "10")
    private Integer pageSize = 10;

    @ApiModelProperty(value = "用户名（模糊查询）")
    private String username;

    @ApiModelProperty(value = "真实姓名（模糊查询）")
    private String realName;

    @ApiModelProperty(value = "角色类型: 0-超管, 1-学生, 2-教职工, 3-园艺社成员")
    private Integer roleType;

    @ApiModelProperty(value = "用户状态: 1-正常, 0-禁用/注销")
    private Integer status;

    public Integer getPageNum() {
        return pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public String getUsername() {
        return username;
    }

    public String getRealName() {
        return realName;
    }

    public Integer getRoleType() {
        return roleType;
    }

    public Integer getStatus() {
        return status;
    }
}