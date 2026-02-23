package com.xunmeng.pinduoduo.wallet.common.auth.status.bean;

import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public String f25448a;
    public String b;
    public JSONObject c;

    public String d() {
        JSONObject jSONObject;
        if (this.f25448a == null && (jSONObject = this.c) != null) {
            this.f25448a = jSONObject.optString("biz_type");
        }
        return this.f25448a;
    }

    public String e() {
        JSONObject jSONObject;
        if (this.b == null && (jSONObject = this.c) != null) {
            this.b = jSONObject.optString("trade_id");
        }
        return this.b;
    }
}
