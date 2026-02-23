package com.xunmeng.pinduoduo.popup.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements c {
    private com.xunmeng.pinduoduo.popup.p.a.c d = new com.xunmeng.pinduoduo.popup.p.a.c();
    private com.xunmeng.pinduoduo.popup.p.a.a e = new com.xunmeng.pinduoduo.popup.p.a.a();

    @Override // 
    /* renamed from: a */
    public c clone() {
        a aVar = new a();
        aVar.d = this.d.clone();
        aVar.e = this.e.clone();
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.p.c
    public com.xunmeng.pinduoduo.popup.p.a.c b() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.popup.p.c
    public com.xunmeng.pinduoduo.popup.p.a.a c() {
        return this.e;
    }
}
