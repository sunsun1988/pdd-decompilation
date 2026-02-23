package com.xunmeng.pinduoduo.clipboard.manager.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a {
    protected abstract boolean a(com.xunmeng.pinduoduo.clipboard.a aVar);

    protected abstract com.xunmeng.pinduoduo.clipboard.a b(com.xunmeng.pinduoduo.clipboard.a aVar);

    public com.xunmeng.pinduoduo.clipboard.a c(com.xunmeng.pinduoduo.clipboard.a aVar) {
        if (a(aVar)) {
            return b(aVar);
        }
        return aVar;
    }
}
