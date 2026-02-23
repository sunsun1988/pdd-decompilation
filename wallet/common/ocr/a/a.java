package com.xunmeng.pinduoduo.wallet.common.ocr.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f25591a;
    public final int b;
    public String c;
    public String d;
    public String e;
    public String f;
    private boolean n = false;

    public boolean l() {
        if (!this.f25591a && this.n) {
            return true;
        }
        return false;
    }

    public a(int i) {
        this.b = i;
    }

    public a g(boolean z) {
        this.f25591a = z;
        return this;
    }

    public a h(String str) {
        this.c = str;
        return this;
    }

    public a i(String str) {
        this.d = str;
        return this;
    }

    public a j(String str) {
        this.e = str;
        return this;
    }

    public a k(String str) {
        this.f = str;
        return this;
    }

    public a m(boolean z) {
        this.n = z;
        return this;
    }
}
