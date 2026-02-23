package com.xunmeng.pinduoduo.p.a;

import com.aimi.android.common.e.d;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a {
    protected static b y;

    public static b z() {
        if (y == null) {
            synchronized (b.class) {
                if (y == null) {
                    y = new b();
                }
            }
        }
        return y;
    }

    private boolean C() {
        return AbTest.instance().isFlowControl("app_base_notification_sp_to_mmkv_switch_4750", true);
    }

    public void A(int i) {
        if (C()) {
            Logger.logI("mmkv-migrate_NotificationMmkv", "setPushNotificationCount:" + i, "0");
            putInt("push_notification_count", i);
            return;
        }
        Logger.logI("mmkv-migrate_NotificationMmkv", "setPushNotificationCount to sp:" + i, "0");
        d.a().ax(i);
    }

    public int B() {
        if (C()) {
            int i = getInt("push_notification_count", 0);
            Logger.logI("mmkv-migrate_NotificationMmkv", "getPushNotificationCount:" + i, "0");
            return i;
        }
        int aw = d.a().aw();
        Logger.logI("mmkv-migrate_NotificationMmkv", "getPushNotificationCount from sp:" + aw, "0");
        return aw;
    }

    private b() {
    }
}
