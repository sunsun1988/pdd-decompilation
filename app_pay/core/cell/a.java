package com.xunmeng.pinduoduo.app_pay.core.cell;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a {
    abstract a next();

    public void dispatch() {
        a next = next();
        if (next != null) {
            next.dispatch();
        }
    }
}
