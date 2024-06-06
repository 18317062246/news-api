package com.centanet.news.entity.vo;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
public class SpecialTopicVo implements Serializable {
    private String writer;
    private Integer id;
    private String specialTopicName;
    private String specialTopicType;
    private TopicTemplate topicTemplate;
    private List<String> houseList;
    private String cityen;
    private String otype;
    private String brokerSay;


}
