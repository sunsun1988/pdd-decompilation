package com.xunmeng.pinduoduo.chat.base.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.base.b.c;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T> extends c<T> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.base.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0513a<T> extends c.a<T> {
        void a(int i);
    }

    public void a(int i) {
        String c = c();
        PLog.logI(c, "identifier: " + d() + " postUnreadChangedEvent:  " + i, "0");
        Iterator V = l.V(this.b);
        while (V.hasNext()) {
            c.a aVar = (c.a) V.next();
            if (aVar instanceof InterfaceC0513a) {
                ((InterfaceC0513a) aVar).a(i);
            }
        }
    }
}
