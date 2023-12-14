package com.centanet.news.constant;

public enum SpecialTopicEnum {
    CGJZT("cgjzt", "c管家专题标识"),
    CGJZTHJ("cgjzthj","C管家专题合集"),
    TOPICLIST("topicList","用于返回查询"),
    TOPICCOLLECTIONLIST("topicCollectionList","用于返回专题合集查询");
    private String value;
    private String desc;

    SpecialTopicEnum(String value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    public String getValue() {
        return value;
    }
}
