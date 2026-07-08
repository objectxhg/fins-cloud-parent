package com.fins.cloud.common.base;

import com.fins.cloud.common.constant.CommonConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.Min;

/**
 * 分页查询 DTO 基类。
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PageDTO extends BaseDTO {

    private static final long serialVersionUID = 1L;

    @Min(value = 1, message = "页码不能小于1")
    private Integer pageNum = CommonConstants.DEFAULT_PAGE_NUM;

    @Min(value = 1, message = "每页大小不能小于1")
    private Integer pageSize = CommonConstants.DEFAULT_PAGE_SIZE;
}
