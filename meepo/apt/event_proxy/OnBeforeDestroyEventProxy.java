package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnBeforeDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnBeforeDestroyEventProxy extends Proxy implements OnBeforeDestroyEvent {
    private static Method onBeforeDestroyProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnBeforeDestroyEvent
    public void onBeforeDestroy() {
        if (onBeforeDestroyProxy1 == null) {
            onBeforeDestroyProxy1 = a.c(OnBeforeDestroyEvent.class, "onBeforeDestroy");
        }
        a.a(((Proxy) this).h, this, onBeforeDestroyProxy1);
    }

    public OnBeforeDestroyEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
