package com.fins.cloud.common.base;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 响应 VO 基类。承载审计字段(MyBatis-Plus 自动填充 createBy/updateBy)。
 */
@Data
public class BaseVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 创建时间。 */
    private Date createTime;
    /** 更新时间。 */
    private Date updateTime;
    /** 创建人(网关透传的 X-User-Id,由 MetaObjectHandler 填充)。 */
    private String createBy;
    /** 更新人。 */
    private String updateBy;
    /** 备注。 */
    private String remark;
}
