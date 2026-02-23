package com.xunmeng.pinduoduo.arch.foundation.internal;

import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements com.xunmeng.pinduoduo.arch.foundation.a.b {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.b f8322a = new o();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("channel", EBizType.UNKNOWN_BIZCODE);
        return optString;
    }

    private o() {
    }
}
