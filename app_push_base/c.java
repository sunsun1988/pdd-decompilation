package com.xunmeng.pinduoduo.app_push_base;

import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    static String f7713a = "Pdd.PushBase.PddNotificationManager";

    public static List<StatusBarNotification> b() {
        StatusBarNotification[] a2 = com.xunmeng.pinduoduo.app_push_base.utils.c.a();
        if (a2 == null) {
            return new ArrayList();
        }
        return new ArrayList(Arrays.asList(a2));
    }
}
