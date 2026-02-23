package com.xunmeng.pinduoduo.timeline.new_moments.section;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class r implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24374a = new r();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("comment_sn");
        return optString;
    }

    private r() {
    }
}
