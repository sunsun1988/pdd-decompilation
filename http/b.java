package com.xunmeng.pinduoduo.http;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public int f16387a;
    public String b;
    public Map<String, String> c;

    public String toString() {
        return "DnsDetail{ipType=" + this.f16387a + ", ipTypeUniqueMark='" + this.b + "', extraInfo=" + this.c + '}';
    }

    public b(int i, String str) {
        this.b = com.pushsdk.a.d;
        this.f16387a = i;
        this.b = str;
    }

    public b(int i, String str, Map<String, String> map) {
        this.b = com.pushsdk.a.d;
        this.f16387a = i;
        this.b = str;
        this.c = map;
    }
}
