package com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private volatile int c;

    public void b(int i, JSONObject jSONObject, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar, int i2, String str) {
        if (bVar != null) {
            bVar.f(1, str);
        }
        t.a(90572, 39, 1);
        e(i2, jSONObject, str);
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("chat_tag_prefix:HttpNetworkService", "requestError->requestId:%s,params:%s,errorMessage:%s,error code:%s", Integer.valueOf(i), jSONObject.toString(), str, Integer.valueOf(i2));
    }

    private void d(final JSONObject jSONObject, final int i, final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar) {
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("chat_tag_prefix:HttpNetworkService", "requestId:" + i);
        String f = f(jSONObject.optString("cmd"));
        try {
            jSONObject.put("request_id", i);
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("chat_tag_prefix:HttpNetworkService", "sendRequest " + e.getMessage());
        }
        t.a(90465, 37, 1);
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("chat_tag_prefix:HttpNetworkService", "sendRequest->requestId:%s,params:%s", Integer.valueOf(i), jSONObject.toString());
        HttpCall.get().tag(Integer.valueOf(i)).params(jSONObject.toString()).url(f).method("post").header(c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i2, String str) {
                if (TextUtils.isEmpty(str)) {
                    a.this.b(i, jSONObject, bVar, -1, "response is null");
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(str).getJSONObject("result");
                    com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.g(jSONObject2);
                    }
                } catch (Exception e2) {
                    a.this.b(i, jSONObject, bVar, -2, Log.getStackTraceString(e2));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                a.this.b(i, jSONObject, bVar, -3, Log.getStackTraceString(exc));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                a.this.b(i, jSONObject, bVar, -4, httpError.getError_msg());
            }
        }).build().execute();
    }

    private void e(int i, JSONObject jSONObject, String str) {
        String jSONObject2;
        HashMap hashMap = new HashMap();
        if (jSONObject == null) {
            jSONObject2 = "params is null";
        } else {
            jSONObject2 = jSONObject.toString();
        }
        l.K(hashMap, "params", jSONObject2);
        l.K(hashMap, "errorMessage", str);
        com.xunmeng.pinduoduo.common.track.a.a().f("chat_http_request_error").e(h.c("30007")).d(i).g(hashMap).l();
    }

    private String f(String str) {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/rainbow/chat/" + str;
    }

    public int a(JSONObject jSONObject, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar) {
        if (jSONObject != null && jSONObject.has("cmd")) {
            this.c++;
            b.c(this.c);
            d(jSONObject, this.c, bVar);
            return this.c;
        }
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("chat_tag_prefix:HttpNetworkService", "SendMessage-> params or cmd is null");
        return -1;
    }

    public a() {
        this.c = b.b();
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("chat_tag_prefix:HttpNetworkService", "init requestId:" + this.c);
        if (this.c > 10000000) {
            this.c = 1;
        }
    }
}
