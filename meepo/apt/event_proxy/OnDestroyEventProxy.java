package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnDestroyEventProxy extends Proxy implements OnDestroyEvent {
    private static Method onDestroyProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        if (onDestroyProxy1 == null) {
            onDestroyProxy1 = a.c(OnDestroyEvent.class, "onDestroy");
        }
        a.a(((Proxy) this).h, this, onDestroyProxy1);
    }

    public OnDestroyEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
