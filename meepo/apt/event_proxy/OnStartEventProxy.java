package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnStartEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnStartEventProxy extends Proxy implements OnStartEvent {
    private static Method onStartProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnStartEvent
    public void onStart() {
        if (onStartProxy1 == null) {
            onStartProxy1 = a.c(OnStartEvent.class, "onStart");
        }
        a.a(((Proxy) this).h, this, onStartProxy1);
    }

    public OnStartEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
