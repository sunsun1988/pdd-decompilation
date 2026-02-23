package com.xunmeng.pinduoduo.l.c;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes2.dex */
public class e implements f {
    private void e(Message message) throws Throwable {
        h(((android.app.a.a) message.obj).a());
    }

    private void f(Message message) throws Throwable {
        Object obj = message.obj;
        h((IBinder) obj.getClass().getDeclaredField("mActivityToken").get(obj));
    }

    private void g(Message message) throws Throwable {
        Object obj = message.obj;
        h((IBinder) obj.getClass().getDeclaredMethod("getActivityToken", new Class[0]).invoke(obj, new Object[0]));
    }

    private void h(IBinder iBinder) throws Exception {
        Object invoke = ActivityManager.class.getDeclaredMethod("getService", new Class[0]).invoke(null, new Object[0]);
        if (invoke == null) {
            return;
        }
        Method declaredMethod = invoke.getClass().getDeclaredMethod("finishActivity", IBinder.class, Integer.TYPE, Intent.class, Integer.TYPE);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(invoke, iBinder, 0, null, 0);
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void a(Message message) {
        try {
            e(message);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.l.c.d(th);
            try {
                g(message);
            } catch (Throwable th2) {
                com.xunmeng.pinduoduo.l.c.d(th2);
                try {
                    f(message);
                } catch (Throwable th3) {
                    com.xunmeng.pinduoduo.l.c.d(th3);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void b(Message message) {
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void c(Message message) {
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void d(Message message) {
    }
}
