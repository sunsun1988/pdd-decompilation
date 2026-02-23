package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnMultiWindowModeChangedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnMultiWindowModeChangedEventProxy extends Proxy implements OnMultiWindowModeChangedEvent {
    private static Method onMultiWindowModeChangedProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnMultiWindowModeChangedEvent
    public void onMultiWindowModeChanged(boolean z) {
        if (onMultiWindowModeChangedProxy1 == null) {
            onMultiWindowModeChangedProxy1 = a.d(OnMultiWindowModeChangedEvent.class, "onMultiWindowModeChanged", new Class[]{Boolean.TYPE});
        }
        a.b(((Proxy) this).h, this, onMultiWindowModeChangedProxy1, new Object[]{Boolean.valueOf(z)});
    }

    public OnMultiWindowModeChangedEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
