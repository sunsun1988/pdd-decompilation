package com.xunmeng.pinduoduo.apm.avoid;

import android.os.RemoteCallbackList;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void a() {
        try {
            Class<?> cls = Class.forName("android.view.ViewRootImpl");
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "cls is: " + cls);
            if (cls == null) {
                return;
            }
            Field declaredField = cls.getDeclaredField("sWindowLayoutObservers");
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "field is: " + declaredField);
            if (declaredField == null) {
                return;
            }
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "obj is: " + obj);
            if (obj == null || !(obj instanceof RemoteCallbackList)) {
                return;
            }
            ((RemoteCallbackList) obj).kill();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "remoteCallbackList kill success");
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Avoid", "avoidViewRootImplCrash fail.", th);
        }
    }
}
