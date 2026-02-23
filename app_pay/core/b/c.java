package com.xunmeng.pinduoduo.app_pay.core.b;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface c {
    void a(JSONObject jSONObject);

    void b(JSONObject jSONObject);

    void c(JSONObject jSONObject);

    void d(int i, HttpError httpError);

    void e(int i, HttpError httpError, ErrorPayload errorPayload);

    void f(int i, HttpError httpError, ErrorPayload errorPayload, int i2, String str);

    void g();

    void h();

    void i();
}
