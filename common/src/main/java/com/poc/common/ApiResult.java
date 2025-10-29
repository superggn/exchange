package com.poc.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResult<T> {

    // 常量定义
    public static final String SUCCESS_CODE = "200";
    public static final String ERROR_CODE = "500";
    public static final String DEFAULT_SUCCESS_MESSAGE = "操作成功";

    private boolean success;
    private String msg;
    private T data;
    private String code;


    private ApiResult(boolean success, String message, T data, String code) {
        this.success = success;
        this.msg = message;
        this.data = data;
        this.code = code;
    }

    public static <T> ApiResult<T> success() {
        return new ApiResult<>(true, DEFAULT_SUCCESS_MESSAGE, null, SUCCESS_CODE);
    }

    public static <T> ApiResult<T> success(String message) {
        return new ApiResult<>(true, message, null, SUCCESS_CODE);
    }

    public static <T> ApiResult<T> success(T data) {
        return new ApiResult<>(true, null, data, null);
    }

    public static <T> ApiResult<T> success(String message, T data) {
        return new ApiResult<>(true, message, data, SUCCESS_CODE);
    }

    public static <T> ApiResult<T> error(String message) {
        return new ApiResult<>(false, message, null, ERROR_CODE);
    }

    public static <T> ApiResult<T> error(String message, String code) {
        return new ApiResult<>(false, message, null, code);
    }

    public static <T> ApiResult<T> error(String message, T data, String code) {
        return new ApiResult<>(false, message, data, code);
    }
}
