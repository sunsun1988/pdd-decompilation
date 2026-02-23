package com.xunmeng.pinduoduo.timeline.media_browser.component;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.common.entity.Review;

/* loaded from: classes6.dex */
public final /* synthetic */ class bl implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f23564a = new bl();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        Review.ReviewVideo reviewVideo = (Review.ReviewVideo) obj;
        valueOf = Boolean.valueOf(!TextUtils.isEmpty(reviewVideo.getUrl()));
        return valueOf;
    }

    private bl() {
    }
}
