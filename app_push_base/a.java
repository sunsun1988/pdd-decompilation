package com.xunmeng.pinduoduo.app_push_base;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.k;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7707a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_push_base.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static final class C0415a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f7708a = new a();
    }

    public boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7707a, false, 20777);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return e("substitution");
    }

    public boolean e(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f7707a, false, 20778);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Build.VERSION.SDK_INT < 26) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072dE", "0");
            return false;
        }
        NotificationManager notificationManager = (NotificationManager) l.P(NewBaseApplication.getContext(), "notification");
        return (notificationManager == null || notificationManager.getNotificationChannel(str) == null) ? false : true;
    }

    public String f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7707a, false, 20779);
        if (c.f1422a) {
            return (String) c.b;
        }
        return c(NewBaseApplication.getContext(), "silent_notification", "静默通知", 2);
    }

    public boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7707a, false, 20780);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        NotificationManager notificationManager = (NotificationManager) l.P(NewBaseApplication.getContext(), "notification");
        if (notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("quiet", "通知提醒", 4);
            notificationChannel.setSound(null, null);
            notificationChannel.setVibrationPattern(null);
            if (com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
                k.a(notificationManager, notificationChannel, "com.xunmeng.pinduoduo.app_push_base.CustomNotificationChannelHelper");
                return true;
            }
            return false;
        }
        return false;
    }

    public String h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7707a, false, 20781);
        if (c.f1422a) {
            return (String) c.b;
        }
        return c(NewBaseApplication.getContext(), "very_annoying", "常驻通知", 2);
    }

    public String i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7707a, false, 20791);
        if (c.f1422a) {
            return (String) c.b;
        }
        Context context = NewBaseApplication.getContext();
        int nextInt = RandomUtils.getInstance().nextInt();
        return c(context, "very_annoying" + nextInt, "常驻通知" + nextInt, 5);
    }

    public String j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7707a, false, 20793);
        if (c.f1422a) {
            return (String) c.b;
        }
        NotificationManager notificationManager = (NotificationManager) l.P(NewBaseApplication.getContext(), "notification");
        if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
            try {
                for (NotificationChannel notificationChannel : notificationManager.getNotificationChannels()) {
                    if (notificationChannel != null) {
                        String id = notificationChannel.getId();
                        if (!TextUtils.isEmpty(id) && id.startsWith("very_annoying") && notificationChannel.getImportance() > 2) {
                            return id;
                        }
                    }
                }
                return com.pushsdk.a.d;
            } catch (Exception e) {
                Logger.i("Pdd.PushBase.CustomNotificationChannelHelper", "Not get any channels for: ", e);
                return com.pushsdk.a.d;
            }
        }
        return com.pushsdk.a.d;
    }

    public String k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7707a, false, 20796);
        if (c.f1422a) {
            return (String) c.b;
        }
        NotificationManager notificationManager = (NotificationManager) l.P(NewBaseApplication.getContext(), "notification");
        if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
            try {
                for (NotificationChannel notificationChannel : notificationManager.getNotificationChannels()) {
                    if (notificationChannel != null) {
                        String charSequence = notificationChannel.getName().toString();
                        if (!TextUtils.isEmpty(charSequence) && charSequence.startsWith("常驻通知") && notificationChannel.getImportance() > 2) {
                            return charSequence;
                        }
                    }
                }
                return com.pushsdk.a.d;
            } catch (Exception e) {
                Logger.i("Pdd.PushBase.CustomNotificationChannelHelper", "Not get any channels for: ", e);
                return com.pushsdk.a.d;
            }
        }
        return com.pushsdk.a.d;
    }

    public boolean l(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f7707a, false, 20808);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !TextUtils.isEmpty(str) && (l.R(str, "notification") || l.R(str, "spike") || l.R(str, "chat") || l.R(str, "silent_notification"));
    }

    public boolean m(Notification notification) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{notification}, this, f7707a, false, 20809);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return Build.VERSION.SDK_INT >= 26 && TextUtils.equals(notification.getChannelId(), "silent_notification");
    }

    public String c(Context context, String str, String str2, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, str, str2, new Integer(i)}, this, f7707a, false, 20764);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
                if (notificationManager.getNotificationChannel(str) == null) {
                    Logger.logI("Pdd.PushBase.CustomNotificationChannelHelper", "create channel: " + str, "0");
                    NotificationChannel notificationChannel = new NotificationChannel(str, str2, i);
                    notificationChannel.setShowBadge(false);
                    notificationChannel.setSound(null, null);
                    notificationChannel.enableLights(false);
                    notificationChannel.enableVibration(false);
                    notificationChannel.setVibrationPattern(new long[]{0});
                    if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
                        return com.pushsdk.a.d;
                    }
                    k.a(notificationManager, notificationChannel, "com.xunmeng.pinduoduo.app_push_base.CustomNotificationChannelHelper");
                } else {
                    Logger.logI("Pdd.PushBase.CustomNotificationChannelHelper", "channel already exists, channelId:" + str, "0");
                }
            }
            return str;
        } catch (Throwable th) {
            Logger.e("Pdd.PushBase.CustomNotificationChannelHelper", "createChannel error", th);
            return com.pushsdk.a.d;
        }
    }

    private a() {
    }

    public static a b() {
        return C0415a.f7708a;
    }
}
