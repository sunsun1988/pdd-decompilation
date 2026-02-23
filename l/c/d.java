package com.xunmeng.pinduoduo.l.c;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes2.dex */
public class d implements f {
    private void e(Message message) {
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField("arg1");
            declaredField.setAccessible(true);
            f((IBinder) declaredField.get(obj));
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.l.c.d(th);
        }
    }

    private void f(IBinder iBinder) throws Exception {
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
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField("token");
            declaredField.setAccessible(true);
            f((IBinder) declaredField.get(obj));
        } catch (Exception e) {
            com.xunmeng.pinduoduo.l.c.d(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void b(Message message) {
        e(message);
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void c(Message message) {
        e(message);
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void d(Message message) {
        e(message);
    }
}
