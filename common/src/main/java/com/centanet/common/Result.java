package com.centanet.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.net.InetAddress;

/**
 * @author wbdengtt
 * 定义返回格式
 */
@Data
public class Result {
    Logger logger = LoggerFactory.getLogger(getClass());
    /**
     * 这个字段用来判断当前返回的状态的。成功是true，失败是false
     */
    @JsonProperty("Success")
    private boolean success;
    @JsonProperty("Code")
    private Integer code;
    @JsonProperty("Msg")
    private String msg;
    @JsonProperty("Result")
    private Map<String,Object> data = new LinkedHashMap<>();
    @JsonProperty("Total")
    private Integer total;
    @JsonProperty("Machine")
    private String machineName;
    @JsonProperty("Elapsed")
    private Long elapsed;

    private Result(){}

    public static Result ok(){
        Result result = new Result();
        result.success(true);
        result.setCode(ResultCode.SUCCESS);
        result.setMsg("成功");
        return result;
    }
    public static Result error() {
        Result result = new Result();
        result.success(false);
        result.setCode(ResultCode.ERROR);
        result.setMsg("失败");
        return result;
    }

    // 链式编程

    public Result success(boolean success){
        this.success = success;
        return this;
    }
    public Result msg(String msg){
        this.msg = msg;
        return this;
    }
    public Result code(int code){
        this.code = code;
        return this;
    }
    public Result total(int total) {
        this.total = total;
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

    public Result machineName(){
        try {
            this.machineName = InetAddress.getLocalHost().getHostName();

        } catch (UnknownHostException e) {
            logger.error(e.getMessage());
        }
        return this;
    }

    public Result elapsed(Long elapsed) {
        this.elapsed = elapsed;
        return this;
    }


}
