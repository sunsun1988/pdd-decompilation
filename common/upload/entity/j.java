package com.xunmeng.pinduoduo.common.upload.entity;

import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    private int d;
    private JSONObject e;
    private String f;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f13833a;
        public JSONObject b;
        public String c;

        public j g() {
            return new j(this);
        }

        public a d(int i) {
            this.f13833a = i;
            return this;
        }

        public a e(JSONObject jSONObject) {
            this.b = jSONObject;
            return this;
        }

        public a f(String str) {
            this.c = str;
            return this;
        }
    }

    public String toString() {
        String jSONObject;
        StringBuilder sb = new StringBuilder();
        sb.append("PipelineExtraSplitInfo{originPartIndex=");
        sb.append(this.d);
        sb.append("extraParams=");
        JSONObject jSONObject2 = this.e;
        if (jSONObject2 == null) {
            jSONObject = com.pushsdk.a.d;
        } else {
            jSONObject = jSONObject2.toString();
        }
        sb.append(jSONObject);
        sb.append(", realPartListStr=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }

    private j(a aVar) {
        this.d = aVar.f13833a;
        this.e = aVar.b;
        this.f = aVar.c;
    }

    public int a() {
        return this.d;
    }

    public JSONObject b() {
        return this.e;
    }

    public String c() {
        return this.f;
    }
}
