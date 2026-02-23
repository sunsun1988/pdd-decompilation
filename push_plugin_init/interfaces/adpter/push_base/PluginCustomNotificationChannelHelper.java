package com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.push_base;

import android.app.Notification;
import android.content.Context;
import com.xunmeng.pinduoduo.app_push_base.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PluginCustomNotificationChannelHelper {
    public static boolean checkChannelExisted(String str) {
        return a.b().e(str);
    }

    public static String createAnnoyChannel() {
        return a.b().h();
    }

    public static String createChannel(Context context, String str, String str2, int i) {
        return a.b().c(context, str, str2, i);
    }

    public static boolean createQuietChannel() {
        return a.b().g();
    }

    public static String createRandomAnnoyChannel() {
        return a.b().i();
    }

    public static String createSilentChannel() {
        return a.b().f();
    }

    public static String getActiveAnnoyedChannel() {
        return a.b().j();
    }

    public static String getActiveAnnoyedChannelName() {
        return a.b().k();
    }

    public static boolean isSilentNotification(Notification notification) {
        return a.b().m(notification);
    }

    public static boolean isValidChannel(String str) {
        return a.b().l(str);
    }

    public static boolean substitutionExisted() {
        return a.b().d();
    }
}
