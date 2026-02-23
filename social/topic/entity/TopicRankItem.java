package com.xunmeng.pinduoduo.social.topic.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicRankItem {
    private String desc;
    @SerializedName("post")
    private TopicMoment topicMoment;

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setTopicMoment(TopicMoment topicMoment) {
        this.topicMoment = topicMoment;
    }

    public String getDesc() {
        return this.desc;
    }

    public TopicMoment getTopicMoment() {
        return this.topicMoment;
    }
}
