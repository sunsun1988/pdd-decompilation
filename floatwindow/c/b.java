package com.xunmeng.pinduoduo.floatwindow.c;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements com.xunmeng.pinduoduo.floatwindow.b.b {
    private static volatile b c;
    private com.xunmeng.pinduoduo.floatwindow.b.b d;
    private Class<? extends com.xunmeng.pinduoduo.floatwindow.b.b> e;

    public static b b() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    private com.xunmeng.pinduoduo.floatwindow.b.b f() {
        com.xunmeng.pinduoduo.floatwindow.b.b bVar = this.d;
        if (bVar == null) {
            bVar = g();
            this.d = bVar;
        }
        if (bVar == null) {
            return new com.xunmeng.pinduoduo.floatwindow.a.b();
        }
        return bVar;
    }

    private com.xunmeng.pinduoduo.floatwindow.b.b g() {
        Class<? extends com.xunmeng.pinduoduo.floatwindow.b.b> cls = this.e;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                Logger.e("NotificationReminderService", e);
                return null;
            }
        }
        return null;
    }

    private void i() {
        this.e = com.xunmeng.pinduoduo.notification_reminder.a.class;
    }

    public b() {
        i();
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.b
    public void a(String str) {
        f().a(str);
    }

    static {
        h();
    }

    private static void h() {
    }
}
