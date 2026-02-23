package com.xunmeng.pinduoduo.l.c;

import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes2.dex */
public class b implements f {
    private void e(IBinder iBinder) throws Exception {
        Object invoke = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", new Class[0]).invoke(null, new Object[0]);
        if (invoke == null) {
            return;
        }
        invoke.getClass().getDeclaredMethod("finishActivity", IBinder.class, Integer.TYPE, Intent.class, Boolean.TYPE).invoke(invoke, iBinder, 0, null, false);
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void a(Message message) {
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField("token");
            declaredField.setAccessible(true);
            e((IBinder) declaredField.get(obj));
        } catch (Exception e) {
            com.xunmeng.pinduoduo.l.c.d(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void b(Message message) {
        try {
            e((IBinder) message.obj);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.l.c.d(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void c(Message message) {
        try {
            e((IBinder) message.obj);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.l.c.d(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.l.c.f
    public void d(Message message) {
        try {
            e((IBinder) message.obj);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.l.c.d(e);
        }
    }
}
