package com.xunmeng.pinduoduo.social.topic.component.c;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import com.xunmeng.pinduoduo.social.topic.a.h;
import com.xunmeng.pinduoduo.social.topic.base.BaseTopicFragment;
import com.xunmeng.pinduoduo.social.topic.component.b.c;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.social.common.component.a.a {

    /* renamed from: a  reason: collision with root package name */
    public transient c f22478a;
    public transient BaseTopicFragment<?, ?> b;
    public h c;
    public a d;
    public BaseTopicViewModel<?> e;
    public LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> f = new MutableLiveData();
    public boolean g;
    public Object h;

    public BaseTopicFragment<?, ?> i() {
        return this.b;
    }
}
