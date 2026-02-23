package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnStopEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnStopEventProxy extends Proxy implements OnStopEvent {
    private static Method onStopProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnStopEvent
    public void onStop() {
        if (onStopProxy1 == null) {
            onStopProxy1 = a.c(OnStopEvent.class, "onStop");
        }
        a.a(((Proxy) this).h, this, onStopProxy1);
    }

    public OnStopEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
