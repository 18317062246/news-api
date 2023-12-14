package com.centanet.news.entity.vo;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;


@Data
@ToString
@Accessors(chain = true)
public class TopicTemplate implements Serializable {
    private String color;
    private String iconurl;
}
