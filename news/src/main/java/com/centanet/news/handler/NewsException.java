package com.centanet.news.handler;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 邓天天
 * @date 2020/7/12 15:17
 * 自定义异常
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewsException extends RuntimeException{
    private Integer code;
    private String msg;
}
