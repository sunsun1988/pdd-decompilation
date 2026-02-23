package com.xunmeng.pinduoduo.popup.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a {
    private d d = new d();
    private com.xunmeng.pinduoduo.popup.p.a.a e = new com.xunmeng.pinduoduo.popup.p.a.a();

    @Override // com.xunmeng.pinduoduo.popup.p.a
    /* renamed from: a */
    public c clone() {
        b bVar = new b();
        bVar.d = this.d.f();
        bVar.e = this.e.clone();
        return bVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.p.a, com.xunmeng.pinduoduo.popup.p.c
    public com.xunmeng.pinduoduo.popup.p.a.c b() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.popup.p.a, com.xunmeng.pinduoduo.popup.p.c
    public com.xunmeng.pinduoduo.popup.p.a.a c() {
        return this.e;
    }
}
