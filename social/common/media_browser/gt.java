package com.xunmeng.pinduoduo.social.common.media_browser;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.common.entity.Review;

/* loaded from: classes5.dex */
public final /* synthetic */ class gt implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f22032a = new gt();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        Review.ReviewVideo reviewVideo = (Review.ReviewVideo) obj;
        valueOf = Boolean.valueOf(!TextUtils.isEmpty(reviewVideo.getUrl()));
        return valueOf;
    }

    private gt() {
    }
}
