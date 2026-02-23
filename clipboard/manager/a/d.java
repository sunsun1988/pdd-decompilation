package com.xunmeng.pinduoduo.clipboard.manager.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d extends a {
    private final boolean d;
    private final boolean e;

    @Override // com.xunmeng.pinduoduo.clipboard.manager.a.a
    protected com.xunmeng.pinduoduo.clipboard.a b(com.xunmeng.pinduoduo.clipboard.a aVar) {
        if (aVar != null) {
            if (!this.d) {
                aVar.f13330a = null;
            }
            if (!this.e) {
                aVar.j(com.pushsdk.a.d);
            }
        }
        return aVar;
    }

    public d(com.xunmeng.pinduoduo.clipboard.d dVar) {
        this.d = dVar.b;
        this.e = dVar.c;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.a.a
    protected boolean a(com.xunmeng.pinduoduo.clipboard.a aVar) {
        return true;
    }
}
