package com.xunmeng.pinduoduo.timeline.share.c;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class l implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24870a = new l();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("goods_name");
        return optString;
    }

    private l() {
    }
}
