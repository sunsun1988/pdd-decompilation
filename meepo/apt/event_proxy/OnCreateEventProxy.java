package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import android.os.Bundle;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnCreateEventProxy extends Proxy implements OnCreateEvent {
    private static Method onCreateProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent
    public void onCreate(Bundle bundle) {
        if (onCreateProxy1 == null) {
            onCreateProxy1 = a.d(OnCreateEvent.class, "onCreate", new Class[]{Bundle.class});
        }
        a.b(((Proxy) this).h, this, onCreateProxy1, new Object[]{bundle});
    }

    public OnCreateEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
