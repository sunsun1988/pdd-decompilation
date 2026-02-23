package com.xunmeng.pinduoduo.meepo.apt.event_proxy;

import android.net.http.SslError;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent;
import com.xunmeng.pinduoduo.meepo.core.event.a.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import mecox.webkit.SslErrorHandler;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnReceivedSslErrorEventProxy extends Proxy implements OnReceivedSslErrorEvent {
    private static Method onReceivedSslErrorProxy1;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent
    public boolean onReceivedSslError(SslErrorHandler sslErrorHandler, SslError sslError, String str) {
        if (onReceivedSslErrorProxy1 == null) {
            onReceivedSslErrorProxy1 = a.d(OnReceivedSslErrorEvent.class, "onReceivedSslError", new Class[]{SslErrorHandler.class, SslError.class, String.class});
        }
        return p.g((Boolean) a.b(((Proxy) this).h, this, onReceivedSslErrorProxy1, new Object[]{sslErrorHandler, sslError, str}));
    }

    public OnReceivedSslErrorEventProxy(InvocationHandler invocationHandler) {
        super(invocationHandler);
    }
}
