package com.xunmeng.pinduoduo.sensitive_api.i;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.xunmeng.pinduoduo.sensitive_api.k;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements a {
    @Override // com.xunmeng.pinduoduo.sensitive_api.i.a
    public boolean b(NotificationManager notificationManager) {
        return k.c(notificationManager);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.i.a
    public void a(NotificationManager notificationManager, NotificationChannel notificationChannel, String str) {
        k.a(notificationManager, notificationChannel, str);
    }
}
