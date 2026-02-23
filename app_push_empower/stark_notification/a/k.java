package com.xunmeng.pinduoduo.app_push_empower.stark_notification.a;

import android.app.Notification;
import android.os.Build;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k extends a {
    private int f;

    public static k e(int i) {
        return new k(i);
    }

    public k(int i) {
        this.f = i;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.stark_notification.a.a
    public void b(Notification notification, b bVar) {
        com.xunmeng.pinduoduo.device_compat.shortcut.b f;
        if (RomOsUtil.b() && Build.VERSION.SDK_INT >= 23 && (f = com.xunmeng.pinduoduo.device_compat.a.c().f()) != null) {
            f.a(notification, this.f);
        }
    }
}
