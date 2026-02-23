package com.xunmeng.pinduoduo.chat.api.foundation;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o implements MessageReceiver {
    private ConcurrentHashMap<Class, com.xunmeng.pinduoduo.chat.api.foundation.a> f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final o f8967a = new o();
    }

    private void h(String str, Runnable runnable) {
        PLog.logI("ServiceCenter", "%s", "0", str);
        long currentTimeMillis = System.currentTimeMillis();
        runnable.run();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 50) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072QV\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(currentTimeMillis2));
        }
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Object, com.xunmeng.pinduoduo.chat.api.foundation.a] */
    public static <T> T a(Class<T> cls) {
        if (cls != null && com.xunmeng.pinduoduo.chat.api.foundation.a.class.isAssignableFrom(cls)) {
            o g = g();
            if (!g.f.containsKey(cls)) {
                synchronized (cls) {
                    if (g.f.containsKey(cls)) {
                        return (T) com.xunmeng.pinduoduo.aop_defensor.l.g(g.f, cls);
                    }
                    try {
                        try {
                            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                            declaredConstructor.setAccessible(true);
                            ?? r1 = (T) ((com.xunmeng.pinduoduo.chat.api.foundation.a) declaredConstructor.newInstance(new Object[0]));
                            r1.l();
                            com.xunmeng.pinduoduo.aop_defensor.l.J(g.f, cls, r1);
                            return r1;
                        } catch (IllegalAccessException e) {
                            PLog.logE("ServiceCenter", Log.getStackTraceString(e), "0");
                            return (T) com.xunmeng.pinduoduo.aop_defensor.l.g(g.f, cls);
                        } catch (NoSuchMethodException e2) {
                            PLog.logE("ServiceCenter", Log.getStackTraceString(e2), "0");
                            return (T) com.xunmeng.pinduoduo.aop_defensor.l.g(g.f, cls);
                        }
                    } catch (InstantiationException e3) {
                        PLog.logE("ServiceCenter", Log.getStackTraceString(e3), "0");
                        return (T) com.xunmeng.pinduoduo.aop_defensor.l.g(g.f, cls);
                    } catch (InvocationTargetException e4) {
                        PLog.logE("ServiceCenter", Log.getStackTraceString(e4), "0");
                        return (T) com.xunmeng.pinduoduo.aop_defensor.l.g(g.f, cls);
                    }
                }
            }
            return (T) com.xunmeng.pinduoduo.aop_defensor.l.g(g.f, cls);
        }
        return null;
    }

    private void i() {
        for (final Map.Entry<Class, com.xunmeng.pinduoduo.chat.api.foundation.a> entry : this.f.entrySet()) {
            h(entry.getValue().getClass().getName() + " onEnterForeground", new Runnable(entry) { // from class: com.xunmeng.pinduoduo.chat.api.foundation.p

                /* renamed from: a  reason: collision with root package name */
                private final Map.Entry f8968a;

                @Override // java.lang.Runnable
                public void run() {
                    ((a) this.f8968a.getValue()).o();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8968a = entry;
                }
            });
        }
    }

    private void j() {
        for (final Map.Entry<Class, com.xunmeng.pinduoduo.chat.api.foundation.a> entry : this.f.entrySet()) {
            h(entry.getValue().getClass().getName() + " onEnterBackground", new Runnable(entry) { // from class: com.xunmeng.pinduoduo.chat.api.foundation.q

                /* renamed from: a  reason: collision with root package name */
                private final Map.Entry f8969a;

                @Override // java.lang.Runnable
                public void run() {
                    ((a) this.f8969a.getValue()).p();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8969a = entry;
                }
            });
        }
    }

    private void k() {
        for (final Map.Entry<Class, com.xunmeng.pinduoduo.chat.api.foundation.a> entry : this.f.entrySet()) {
            h(entry.getValue().getClass().getName() + " onUserLogin", new Runnable(entry) { // from class: com.xunmeng.pinduoduo.chat.api.foundation.r

                /* renamed from: a  reason: collision with root package name */
                private final Map.Entry f8970a;

                @Override // java.lang.Runnable
                public void run() {
                    ((a) this.f8970a.getValue()).n();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8970a = entry;
                }
            });
        }
    }

    private void l() {
        for (final Map.Entry<Class, com.xunmeng.pinduoduo.chat.api.foundation.a> entry : this.f.entrySet()) {
            h(entry.getValue().getClass().getName() + " onUserLogout", new Runnable(entry) { // from class: com.xunmeng.pinduoduo.chat.api.foundation.s

                /* renamed from: a  reason: collision with root package name */
                private final Map.Entry f8971a;

                @Override // java.lang.Runnable
                public void run() {
                    ((a) this.f8971a.getValue()).m();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8971a = entry;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -2008640565) {
            if (i != -844089281) {
                if (i == 997811965 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                    c = 0;
                }
                c = 65535;
            }
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c == 2) {
                    int optInt = message0.payload.optInt("type");
                    if (optInt == 0) {
                        k();
                        return;
                    } else if (1 == optInt) {
                        l();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            j();
            return;
        }
        i();
    }

    private o() {
        this.f = new ConcurrentHashMap<>();
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK, BotMessageConstants.LOGIN_STATUS_CHANGED));
    }

    private static o g() {
        return a.f8967a;
    }
}
