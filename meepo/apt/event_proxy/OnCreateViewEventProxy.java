package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateViewEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnCreateViewEventProxy extends Proxy implements OnCreateViewEvent {
    private static Method onCreateViewProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnCreateViewEvent
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (onCreateViewProxy1 == null) {
            onCreateViewProxy1 = a.d(OnCreateViewEvent.class, "onCreateView", new Class[]{LayoutInflater.class, ViewGroup.class, Bundle.class});
        }
        return (View) a.b(((Proxy) this).h, this, onCreateViewProxy1, new Object[]{layoutInflater, viewGroup, bundle});
    }

    public OnCreateViewEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
