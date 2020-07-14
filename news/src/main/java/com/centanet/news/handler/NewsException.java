package com.centanet.news.handler;

/**
 * @author 邓天天
 * @date 2020/7/12 15:17
 * 自定义异常
 */

public class NewsException extends RuntimeException{
    private final Integer code;
    private final String msg;
    private final Exception exception;

    /**
     * Constructs a new runtime exception with {@code null} as its
     * detail message.  The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause}.
     */
    public NewsException(Integer code, String msg, Exception exception) {
        this.code = code;
        this.msg = msg;
        this.exception = exception;
    }

    public Integer getCode() {
        return code;
    }


    public String getMsg() {
        return msg;
    }


    public Exception getException() {
        return exception;
    }

}
