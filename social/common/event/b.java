package com.xunmeng.pinduoduo.social.common.event;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public a f21820a;
    public JSONObject b;
    public boolean c;
    private List<JSONObject> h = new ArrayList();
    private List<a> i = new ArrayList();

    public int d() {
        a aVar = this.f21820a;
        if (aVar != null) {
            return aVar.d;
        }
        return -1;
    }

    public String f() {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            return com.pushsdk.a.d;
        }
        return jSONObject.optString("scid");
    }

    public b(a aVar, JSONObject jSONObject) {
        this.f21820a = aVar;
        this.b = jSONObject;
        this.h.add(jSONObject);
        this.i.add(aVar);
    }

    public List<JSONObject> e() {
        return this.h;
    }

    public List<a> g() {
        return this.i;
    }
}
