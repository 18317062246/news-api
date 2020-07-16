package com.centanet.news.commom;

import com.centanet.news.handler.NewsException;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/10 12:53
 * 之前那个Result是K-V结构的格式，这个改成Object的格式
 */
@Data
public class ListResult {
    @JsonProperty("Success")
    private Boolean success;
    @JsonProperty("Code")
    private Integer code;
    @JsonProperty("Msg")
    private String msg;
    @JsonProperty("Result")
    private Object result;
    @JsonProperty("Total")
    private Integer total;
    @JsonProperty("Elapsed")
    private Long elapsed;
    @JsonProperty("Machine")
    private String machine;

    private ListResult() {}

    public static String getMachineName() {
        String machineName = null;
        try {
            machineName = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            throw new NewsException(413,"获取机器名字出现异常",e);
        }
        return machineName;
    }
    public static ListResult ok() {
        ListResult listResult = new ListResult();
        listResult.setSuccess(true);
        listResult.setCode(ResultCode.SUCCESS);
        listResult.setMsg("成功");
        listResult.setMachine(ListResult.getMachineName());
        return listResult;
    }
    public static ListResult error() {
        ListResult listResult = new ListResult();
        listResult.setSuccess(false);
        listResult.setCode(ResultCode.ERROR);
        listResult.setMsg("失败");
        listResult.setMachine(ListResult.getMachineName());
        return listResult;
    }

    /**
     * 链式接口
     */
    public ListResult success(boolean success) {
        this.success = success;
        return this;
    }
    public ListResult code(Integer code) {
        this.code = code;
        return this;
    }

    public ListResult msg(String msg) {
        this.msg = msg;
        return this;
    }

    public ListResult result(Object result) {
        this.result = result;
        return this;
    }

    public ListResult total(Integer total) {
        this.total = total;
        return this;
    }

    public ListResult elapsed(Long elapsed) {
        this.elapsed = elapsed;
        return this;
    }
    public ListResult machine() {
        this.machine = ListResult.getMachineName();
        return this;
    }


}
