package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.meepo.core.event.OnWebMountedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnWebMountedEventProxy extends Proxy implements OnWebMountedEvent {
    private static Method onWebMountedProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnWebMountedEvent
    public boolean onWebMounted() {
        if (onWebMountedProxy1 == null) {
            onWebMountedProxy1 = a.c(OnWebMountedEvent.class, "onWebMounted");
        }
        return p.g((Boolean) a.a(((Proxy) this).h, this, onWebMountedProxy1));
    }

    public OnWebMountedEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
