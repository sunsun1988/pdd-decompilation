package com.xunmeng.pinduoduo.notificationbox.c;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.notificationbox.entity.DynamicLegoInfo;

/* loaded from: classes5.dex */
public final /* synthetic */ class v implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f18451a = new v();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonObject jsonObject;
        jsonObject = ((DynamicLegoInfo) obj).data;
        return jsonObject;
    }

    private v() {
    }
}
