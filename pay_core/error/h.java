package com.xunmeng.pinduoduo.pay_core.error;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class h<T> extends CMTCallback<T> {
    public abstract void e(int i, HttpError httpError, ErrorPayload errorPayload);

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public final void onResponseError(int i, HttpError httpError) {
        g(i, httpError, null, null);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
        JSONObject jSONObject;
        String c;
        ErrorPayload errorPayload = null;
        if (str != null) {
            try {
                c = com.xunmeng.pinduoduo.pay_core.f.c("PayloadCallback", k.a(str), "error_payload", com.pushsdk.a.d, true);
            } catch (JSONException e) {
                e = e;
                jSONObject = null;
            }
            if (!TextUtils.isEmpty(c)) {
                jSONObject = k.a(c);
                try {
                    errorPayload = (ErrorPayload) JSONFormatUtils.fromJson(c, ErrorPayload.class);
                } catch (JSONException e2) {
                    e = e2;
                    Logger.e("PayloadCallback", e);
                    g(i, httpError, errorPayload, jSONObject);
                }
                g(i, httpError, errorPayload, jSONObject);
            }
        }
        jSONObject = null;
        g(i, httpError, errorPayload, jSONObject);
    }

    public void g(int i, HttpError httpError, ErrorPayload errorPayload, JSONObject jSONObject) {
        e(i, httpError, errorPayload);
    }
}
