package com.xunmeng.pinduoduo.chat.biz.selectFile;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.sensitive_api.storage.i f9692a;
    public int b;
    public String c;
    public boolean d;
    private long j;

    public String f() {
        return this.f9692a.h();
    }

    public long g() {
        return this.f9692a.e();
    }

    public a h() {
        com.xunmeng.pinduoduo.sensitive_api.storage.i c = this.f9692a.c();
        if (c == null) {
            return null;
        }
        return new a(c);
    }

    public a[] i() {
        com.xunmeng.pinduoduo.sensitive_api.storage.i[] b = this.f9692a.b();
        if (b == null) {
            return null;
        }
        a[] aVarArr = new a[b.length];
        for (int i = 0; i < b.length; i++) {
            aVarArr[i] = new a(b[i]);
        }
        return aVarArr;
    }

    public a(com.xunmeng.pinduoduo.sensitive_api.storage.i iVar) {
        com.xunmeng.pinduoduo.sensitive_api.storage.i[] b;
        this.f9692a = iVar;
        boolean d = iVar.d();
        this.d = d;
        if (d && (b = iVar.b()) != null) {
            this.b = b.length;
        }
        this.j = iVar.g();
        this.c = iVar.a();
    }

    public long e() {
        return this.j;
    }
}
