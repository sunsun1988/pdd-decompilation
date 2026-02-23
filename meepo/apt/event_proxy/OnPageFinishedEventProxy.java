package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnPageFinishedEventProxy extends Proxy implements OnPageFinishedEvent {
    private static Method onPageFinishedProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent
    public void onPageFinished(String str) {
        if (onPageFinishedProxy1 == null) {
            onPageFinishedProxy1 = a.d(OnPageFinishedEvent.class, "onPageFinished", new Class[]{String.class});
        }
        a.b(((Proxy) this).h, this, onPageFinishedProxy1, new Object[]{str});
    }

    public OnPageFinishedEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
