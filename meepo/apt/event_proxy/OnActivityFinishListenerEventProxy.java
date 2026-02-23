package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishListenerEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import com.xunmeng.pinduoduo.web.modules.listener.IActivityFinishListener;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnActivityFinishListenerEventProxy extends Proxy implements OnActivityFinishListenerEvent {
    private static Method onInitProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishListenerEvent
    public void onInit(IActivityFinishListener iActivityFinishListener) {
        if (onInitProxy1 == null) {
            onInitProxy1 = a.d(OnActivityFinishListenerEvent.class, "onInit", new Class[]{IActivityFinishListener.class});
        }
        a.b(((Proxy) this).h, this, onInitProxy1, new Object[]{iActivityFinishListener});
    }

    public OnActivityFinishListenerEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
