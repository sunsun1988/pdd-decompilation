package com.xunmeng.pinduoduo.app_toast.utils;

import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static Field b;
    private static Field c;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private Handler f7984a;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f7984a.handleMessage(message);
        }

        public a(Handler handler) {
            this.f7984a = handler;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            try {
                super.dispatchMessage(message);
            } catch (Exception unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072iD", "0");
            }
        }
    }

    static {
        try {
            Field declaredField = Toast.class.getDeclaredField("mTN");
            b = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = b.getType().getDeclaredField("mHandler");
            c = declaredField2;
            declaredField2.setAccessible(true);
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072iF", "0");
            com.xunmeng.pinduoduo.app_toast.a.a.f("reflect get Toast mTN，mHandler failed", e);
        }
    }

    public static void a(Toast toast) {
        try {
            Object obj = b.get(toast);
            c.set(obj, new a((Handler) c.get(obj)));
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072iE", "0");
            com.xunmeng.pinduoduo.app_toast.a.a.f("hook Toast mHandler failed", e);
        }
    }
}
