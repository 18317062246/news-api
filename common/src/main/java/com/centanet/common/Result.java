package com.centanet.common;

import lombok.Data;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author wbdengtt
 * 定义返回格式
 */
@Data
public class Result {
    /**
     * 这个字段用来判断当前返回的状态的。成功是true，失败是false
     */
    private boolean success;
    private Integer resultCode;
    private String message;
    private Map<String,Object> data = new LinkedHashMap<>();

    private Result(){}

    public static Result ok(){
        Result result = new Result();
        result.success(true);
        result.setResultCode(ResultCode.SUCCESS);
        result.setMessage("操作成功");
        return result;
    }
    public static Result error() {
        Result result = new Result();
        result.success(false);
        result.setResultCode(ResultCode.ERROR);
        result.setMessage("操作失败");
        return result;
    }

    // 链式编程

    public Result success(boolean success){
        this.success = success;
        return this;
    }
    public Result message(String message){
        this.message = message;
        return this;
    }
    public Result code(int resultCode){
        this.resultCode = resultCode;
        return this;
    }
    public Result data(String key, Object value){
        this.data.put(key, value);
        return this;
    }
    public Result data(Map<String,Object> map){
        this.setData(map);
        return this;
    }

}
