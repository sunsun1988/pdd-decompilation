package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import com.xunmeng.pinduoduo.web.meepo.event.OnBeforeLoadUrlEvent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnBeforeLoadUrlEventProxy extends Proxy implements OnBeforeLoadUrlEvent {
    private static Method onBeforeLoadUrlProxy1;

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnBeforeLoadUrlEvent
    public void onBeforeLoadUrl(String str) {
        if (onBeforeLoadUrlProxy1 == null) {
            onBeforeLoadUrlProxy1 = a.d(OnBeforeLoadUrlEvent.class, "onBeforeLoadUrl", new Class[]{String.class});
        }
        a.b(((Proxy) this).h, this, onBeforeLoadUrlProxy1, new Object[]{str});
    }

    public OnBeforeLoadUrlEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
