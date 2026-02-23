package com.xunmeng.pinduoduo.social.topic.viewmodel;

import android.arch.lifecycle.MutableLiveData;
import com.xunmeng.pinduoduo.social.topic.base.BaseLoadMoreViewModel;
import com.xunmeng.pinduoduo.social.topic.base.j;
import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseTopicViewModel<DR extends j> extends BaseLoadMoreViewModel<DR> {
    protected String N;
    private final MutableLiveData<CommentReadyResource> R = new MutableLiveData<>();
    private final MutableLiveData<Boolean> S = new MutableLiveData<>();
    private final MutableLiveData<com.xunmeng.pinduoduo.social.topic.entity.a> T = new MutableLiveData<>();

    public void Q(String str) {
        this.N = str;
    }

    public MutableLiveData<CommentReadyResource> O() {
        return this.R;
    }

    public MutableLiveData<com.xunmeng.pinduoduo.social.topic.entity.a> P() {
        return this.T;
    }
}
