package com.xunmeng.pinduoduo.chat.datasdk.sdk.service;

import com.xunmeng.pinduoduo.chat.base.b.c;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class w<T> extends com.xunmeng.pinduoduo.chat.base.b.c<T> {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a<T> extends c.a<T> {
        void a(String str);
    }

    public void a(String str) {
        String c = c();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a(c, "identifier: " + d() + " postMessageAllDeletedEvent: uid " + str);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            c.a aVar = (c.a) V.next();
            if (aVar instanceof a) {
                ((a) aVar).a(str);
            }
        }
    }
}
