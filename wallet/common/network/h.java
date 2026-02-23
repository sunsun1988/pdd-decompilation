package com.xunmeng.pinduoduo.wallet.common.network;

import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public String f25579a;
    public Object b;
    public String c;
    public i d;
    public g e;
    public boolean f;
    private HashMap<String, String> n;
    private HashMap<String, String> o;

    public h g() {
        this.f25579a = "POST";
        return this;
    }

    public h j(Object obj) {
        if (obj != null) {
            this.b = obj;
        }
        return this;
    }

    public h l(g gVar) {
        this.o = new HashMap<>(1);
        com.xunmeng.pinduoduo.wallet.common.dc.a.a(gVar);
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.o, "biz_content", gVar.h());
        this.e = gVar;
        return this;
    }

    public h m(i iVar) {
        if (iVar != null) {
            this.d = iVar;
        }
        return this;
    }

    public h k(String str) {
        this.c = str;
        return this;
    }

    public HashMap<String, String> h() {
        return this.n;
    }

    public HashMap<String, String> i() {
        return this.o;
    }
}
