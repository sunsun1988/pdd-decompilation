package com.xunmeng.pinduoduo.wallet.jsapi;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public int f25723a = 60000;
    public String b;
    public String c;

    @Deprecated
    public void d(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 60000;
        }
        this.f25723a = i;
    }

    public String toString() {
        return "WalletJSApiServiceResult{errorCode=" + this.f25723a + ", data=" + this.b + ", requestTag=" + this.c + "}";
    }

    public d(String str) {
        this.c = str;
    }
}
