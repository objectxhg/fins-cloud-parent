# fins-cloud 开发与编码规范 (CONVENTIONS.md)

## 1. 统一响应与异常规范 (Unified Response & Exception)

所有业务接口必须返回结构化实体 `Result<T>`。禁止在 Controller 层直接返回裸数据或 Map。

### 1.1 统一返回体 `Result.java`
```java
package com.fins.cloud.common.api;

import lombok.Data;
import java.io.Serializable;

@Data
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private int code;
    private String message;
    private T data;
    private String traceId;

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("操作成功");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> failed(int code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}