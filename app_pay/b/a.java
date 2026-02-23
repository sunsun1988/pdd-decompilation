package com.xunmeng.pinduoduo.app_pay.b;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.app_pay.core.j;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.g;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends g<JSONObject> {
    public void a(com.xunmeng.pinduoduo.pay_core.entity.a.a aVar) {
        if (!TextUtils.isEmpty(aVar.f18897a) && !TextUtils.isEmpty(aVar.b)) {
            HttpCall.get().method("post").params(JSONFormatUtils.toJson(aVar)).url(j.m()).header(c.b()).callback(this).build().execute();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727n", "0");
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    /* renamed from: b */
    public void e(int i, JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727z", "0");
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    public void c(int i, HttpError httpError) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727A", "0");
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    public void d(Exception exc) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727B", "0");
    }
}
