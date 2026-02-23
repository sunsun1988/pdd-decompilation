package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnResumeEventProxy extends Proxy implements OnResumeEvent {
    private static Method onResumeProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent
    public void onResume() {
        if (onResumeProxy1 == null) {
            onResumeProxy1 = a.c(OnResumeEvent.class, "onResume");
        }
        a.a(((Proxy) this).h, this, onResumeProxy1);
    }

    public OnResumeEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
