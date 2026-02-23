package com.xunmeng.pinduoduo.sensitive_api.i;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static Class<com.xunmeng.pinduoduo.sensitive_api.i.a> c;
    private static com.xunmeng.pinduoduo.sensitive_api.i.a d;

    private static com.xunmeng.pinduoduo.sensitive_api.i.a e() {
        if (d == null) {
            Class<com.xunmeng.pinduoduo.sensitive_api.i.a> cls = c;
            if (cls != null) {
                try {
                    d = cls.newInstance();
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            if (d == null) {
                d = new a();
            }
        }
        return d;
    }

    private static void f() {
        c = c.class;
    }

    public static void a(NotificationManager notificationManager, NotificationChannel notificationChannel, String str) {
        e().a(notificationManager, notificationChannel, str);
    }

    public static boolean b(NotificationManager notificationManager) {
        return e().b(notificationManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements com.xunmeng.pinduoduo.sensitive_api.i.a {
        @Override // com.xunmeng.pinduoduo.sensitive_api.i.a
        public void a(NotificationManager notificationManager, NotificationChannel notificationChannel, String str) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.i.a
        public boolean b(NotificationManager notificationManager) {
            return false;
        }

        private a() {
        }
    }

    static {
        f();
    }
}
