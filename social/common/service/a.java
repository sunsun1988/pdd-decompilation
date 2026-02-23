package com.xunmeng.pinduoduo.social.common.service;

import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a<T> extends CMTCallback<T> {
    public abstract void a(int i, JSONObject jSONObject);

    public abstract void b(String str);

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
    public void onResponseSuccess(int i, T t) {
        if (t instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) t;
            boolean optBoolean = jSONObject.optBoolean("success");
            String optString = jSONObject.optString(Consts.ERROR_MSG, com.pushsdk.a.d);
            if (optBoolean) {
                a(i, jSONObject);
                return;
            } else {
                b(optString);
                return;
            }
        }
        b(com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onFailure(Exception exc) {
        super.onFailure(exc);
        b(com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onResponseError(int i, HttpError httpError) {
        String str;
        super.onResponseError(i, httpError);
        if (httpError != null) {
            str = httpError.getError_msg();
        } else {
            str = com.pushsdk.a.d;
        }
        b(str);
    }
}
