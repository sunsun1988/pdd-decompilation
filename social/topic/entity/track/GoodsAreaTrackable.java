package com.xunmeng.pinduoduo.social.topic.entity.track;

import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class GoodsAreaTrackable extends Trackable<Moment.Goods> {
    private TopicMoment topicMoment;

    public GoodsAreaTrackable(TopicMoment topicMoment, Moment.Goods goods) {
        super(goods);
        this.topicMoment = topicMoment;
    }

    public GoodsAreaTrackable(Moment.Goods goods) {
        super(goods);
    }

    public TopicMoment getTopicMoment() {
        return this.topicMoment;
    }
}
