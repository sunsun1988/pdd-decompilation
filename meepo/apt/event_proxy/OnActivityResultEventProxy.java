package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import android.content.Intent;
import com.xunmeng.pinduoduo.meepo.core.event.OnActivityResultEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnActivityResultEventProxy extends Proxy implements OnActivityResultEvent {
    private static Method onActivityResultProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnActivityResultEvent
    public void onActivityResult(int i, int i2, Intent intent) {
        if (onActivityResultProxy1 == null) {
            onActivityResultProxy1 = a.d(OnActivityResultEvent.class, "onActivityResult", new Class[]{Integer.TYPE, Integer.TYPE, Intent.class});
        }
        a.b(((Proxy) this).h, this, onActivityResultProxy1, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), intent});
    }

    public OnActivityResultEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
