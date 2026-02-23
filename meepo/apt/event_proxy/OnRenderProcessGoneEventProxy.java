package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnRenderProcessGoneEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnRenderProcessGoneEventProxy extends Proxy implements OnRenderProcessGoneEvent {
    private static Method onRenderProcessGoneProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnRenderProcessGoneEvent
    public void onRenderProcessGone(Boolean bool) {
        if (onRenderProcessGoneProxy1 == null) {
            onRenderProcessGoneProxy1 = a.d(OnRenderProcessGoneEvent.class, "onRenderProcessGone", new Class[]{Boolean.class});
        }
        a.b(((Proxy) this).h, this, onRenderProcessGoneProxy1, new Object[]{bool});
    }

    public OnRenderProcessGoneEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
