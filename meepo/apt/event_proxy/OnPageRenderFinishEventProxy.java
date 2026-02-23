package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import com.xunmeng.pinduoduo.web.meepo.event.OnPageRenderFinishEvent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnPageRenderFinishEventProxy extends Proxy implements OnPageRenderFinishEvent {
    private static Method onPageRenderFinishProxy1;

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnPageRenderFinishEvent
    public void onPageRenderFinish() {
        if (onPageRenderFinishProxy1 == null) {
            onPageRenderFinishProxy1 = a.c(OnPageRenderFinishEvent.class, "onPageRenderFinish");
        }
        a.a(((Proxy) this).h, this, onPageRenderFinishProxy1);
    }

    public OnPageRenderFinishEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
