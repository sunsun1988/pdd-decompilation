package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import com.xunmeng.pinduoduo.web.meepo.event.OnWebViewInitEvent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnWebViewInitEventProxy extends Proxy implements OnWebViewInitEvent {
    private static Method onWebViewInitProxy1;

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnWebViewInitEvent
    public void onWebViewInit(Page page) {
        if (onWebViewInitProxy1 == null) {
            onWebViewInitProxy1 = a.d(OnWebViewInitEvent.class, "onWebViewInit", new Class[]{Page.class});
        }
        a.b(((Proxy) this).h, this, onWebViewInitProxy1, new Object[]{page});
    }

    public OnWebViewInitEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
