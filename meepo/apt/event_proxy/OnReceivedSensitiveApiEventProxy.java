package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import com.xunmeng.pinduoduo.web.meepo.event.OnReceivedSensitiveApiEvent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnReceivedSensitiveApiEventProxy extends Proxy implements OnReceivedSensitiveApiEvent {
    private static Method onReceivedDataProxy1;

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnReceivedSensitiveApiEvent
    public void onReceivedData(String str) {
        if (onReceivedDataProxy1 == null) {
            onReceivedDataProxy1 = a.d(OnReceivedSensitiveApiEvent.class, "onReceivedData", new Class[]{String.class});
        }
        a.b(((Proxy) this).h, this, onReceivedDataProxy1, new Object[]{str});
    }

    public OnReceivedSensitiveApiEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
