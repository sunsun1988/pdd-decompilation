package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnHiddenChangedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnHiddenChangedEventProxy extends Proxy implements OnHiddenChangedEvent {
    private static Method onHiddenChangedProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnHiddenChangedEvent
    public void onHiddenChanged(boolean z) {
        if (onHiddenChangedProxy1 == null) {
            onHiddenChangedProxy1 = a.d(OnHiddenChangedEvent.class, "onHiddenChanged", new Class[]{Boolean.TYPE});
        }
        a.b(((Proxy) this).h, this, onHiddenChangedProxy1, new Object[]{Boolean.valueOf(z)});
    }

    public OnHiddenChangedEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
