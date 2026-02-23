package com.xunmeng.pinduoduo.sensitive_api_impl.k;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.pinduoduo.sensitive_api.l.b {
    private volatile com.xunmeng.pinduoduo.sensitive_api.l.c b;

    @Override // com.xunmeng.pinduoduo.sensitive_api.l.b
    public com.xunmeng.pinduoduo.sensitive_api.l.c a() {
        if (this.b == null) {
            synchronized (com.xunmeng.pinduoduo.sensitive_api.l.c.class) {
                if (this.b == null) {
                    this.b = new com.xunmeng.pinduoduo.sensitive_api_impl.i.b();
                }
            }
        }
        return this.b;
    }
}
