package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.JsonElement;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20131a;
    private String g;
    private String h;
    private String i;

    public void e(JsonElement jsonElement) {
        if (!com.android.efix.d.c(new Object[]{jsonElement}, this, f20131a, false, 11092).f1422a && jsonElement != null) {
            this.i = jsonElement.toString();
        }
    }

    public void d(String str) {
        this.h = str;
    }

    public String b() {
        return this.g;
    }

    public String c() {
        return this.h;
    }

    public String f() {
        return this.i;
    }
}
