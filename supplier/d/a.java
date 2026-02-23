package com.xunmeng.pinduoduo.supplier.d;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    String f22743a;
    int b;
    long c = System.currentTimeMillis() + 86400000;

    public String toString() {
        return "ValueData{value='" + this.f22743a + "', code=" + this.b + ", expired=" + this.c + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, int i) {
        this.f22743a = str;
        this.b = i;
    }
}
