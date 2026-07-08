package com.fins.cloud.common.api;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一返回体(CONVENTIONS §1)。
 * <p>所有业务 Controller 接口必须返回本类型,禁止返回裸数据或 Map。
 * success(data)/failed(code,message) 为规范钦定工厂方法,其余为便捷重载,语义保持一致。</p>
 */
@Data
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务状态码,200 表示成功。 */
    private int code;
    /** 提示信息,成功为 "操作成功"。 */
    private String message;
    /** 业务数据。 */
    private T data;
    /** 链路追踪 ID,由 Sleuth MDC 注入(SPEC §4)。 */
    private String traceId;

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<T>();
        result.setCode(200);
        result.setMessage("操作成功");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success() {
        return success(null);
    }

    public static <T> Result<T> failed(int code, String message) {
        Result<T> result = new Result<T>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }

    public static <T> Result<T> failed(String message) {
        return failed(ResultCode.FAILED.getCode(), message);
    }

    public static <T> Result<T> failed(ResultCode resultCode) {
        return failed(resultCode.getCode(), resultCode.getMessage());
    }
}
