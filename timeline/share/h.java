package com.xunmeng.pinduoduo.timeline.share;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* loaded from: classes6.dex */
public final /* synthetic */ class h implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24879a = new h();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        List fromJson2List;
        fromJson2List = JSONFormatUtils.fromJson2List((String) obj, String.class);
        return fromJson2List;
    }

    private h() {
    }
}
