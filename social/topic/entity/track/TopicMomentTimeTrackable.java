package com.xunmeng.pinduoduo.social.topic.entity.track;

import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicMomentTimeTrackable extends Trackable<TopicMoment> {
    public TopicMomentTimeTrackable(TopicMoment topicMoment) {
        super(topicMoment, String.valueOf(topicMoment.getIdentifyImpr()));
    }
}
