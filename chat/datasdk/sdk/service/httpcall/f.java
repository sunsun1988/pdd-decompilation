package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public void b(JsonObject jsonObject, String str, HashMap<String, String> hashMap, final com.xunmeng.pinduoduo.chat.api.foundation.g<String> gVar) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.c("HttpRemoteService", "url: " + str + " params " + jsonObject.toString());
        HttpCall.get().tag(null).params(jsonObject.toString()).url(str).method("post").header(hashMap).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.f.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str2) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("HttpRemoteService", "sendRequest code +" + i + " response " + str2);
                if (TextUtils.isEmpty(str2)) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("HttpRemoteService", "http response is null");
                    com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                    if (gVar2 != null) {
                        gVar2.b("response empty ", null);
                        return;
                    }
                    return;
                }
                com.xunmeng.pinduoduo.chat.api.foundation.g gVar3 = gVar;
                if (gVar3 != null) {
                    gVar3.a(str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("HttpRemoteService", "sendRequest onFailure +" + l.s(exc));
                com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                if (gVar2 != null) {
                    gVar2.b("Exception " + l.s(exc), 1);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("HttpRemoteService", "sendRequest onResponseError  code " + i + " httpError " + httpError.toString());
                com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                if (gVar2 != null) {
                    gVar2.b("httpError " + httpError.getError_msg(), 2);
                }
                t.b(90572, 58);
            }
        }).build().execute();
    }

    public void a(JsonObject jsonObject, String str, com.xunmeng.pinduoduo.chat.api.foundation.g<String> gVar) {
        b(jsonObject, str, com.xunmeng.pinduoduo.aj.c.b(), gVar);
    }
}
