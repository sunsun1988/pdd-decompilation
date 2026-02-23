package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnPauseEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnPauseEventProxy extends Proxy implements OnPauseEvent {
    private static Method onPauseProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPauseEvent
    public void onPause() {
        if (onPauseProxy1 == null) {
            onPauseProxy1 = a.c(OnPauseEvent.class, "onPause");
        }
        a.a(((Proxy) this).h, this, onPauseProxy1);
    }

    public OnPauseEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
