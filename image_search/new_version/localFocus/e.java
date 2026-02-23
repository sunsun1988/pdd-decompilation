package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f16561a = new e();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString(PayChannel.IconContentVO.TYPE_TEXT);
        return optString;
    }

    private e() {
    }
}
