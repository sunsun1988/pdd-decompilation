package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnPageCommitVisibleEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnPageCommitVisibleEventProxy extends Proxy implements OnPageCommitVisibleEvent {
    private static Method onPageCommitVisibleProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageCommitVisibleEvent
    public void onPageCommitVisible(String str) {
        if (onPageCommitVisibleProxy1 == null) {
            onPageCommitVisibleProxy1 = a.d(OnPageCommitVisibleEvent.class, "onPageCommitVisible", new Class[]{String.class});
        }
        a.b(((Proxy) this).h, this, onPageCommitVisibleProxy1, new Object[]{str});
    }

    public OnPageCommitVisibleEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
