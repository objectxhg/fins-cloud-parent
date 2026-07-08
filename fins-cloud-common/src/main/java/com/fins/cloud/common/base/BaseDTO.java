package com.fins.cloud.common.base;

import lombok.Data;

import java.io.Serializable;

/**
 * 请求 DTO 基类。所有入参 DTO 建议继承,统一序列化契约。
 */
@Data
public class BaseDTO implements Serializable {

    private static final long serialVersionUID = 1L;
}
