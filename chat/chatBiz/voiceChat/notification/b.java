package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import android.widget.RemoteViews;
import com.aimi.android.common.util.RandomUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.m;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.VoiceCallActivity;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sa.e.c;
import com.xunmeng.pinduoduo.sensitive_api.k;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static int e = -1;
    private static int f = -1;

    public static void b() {
        if (e == -1) {
            return;
        }
        ((NotificationManager) l.P(NewBaseApplication.getContext(), "notification")).cancel(e);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072X6\u0005\u0007%s", "0", Integer.valueOf(e));
        e = -1;
    }

    public static void c(Context context, String str, String str2) {
        if (f != -1) {
            return;
        }
        RemoteViews remoteViews = new RemoteViews(l.F(context), (int) R.layout.pdd_res_0x7f0c012d);
        remoteViews.setTextViewText(R.id.tv_title, str);
        remoteViews.setTextViewText(R.id.tv_content, str2);
        remoteViews.setImageViewResource(R.id.pdd_res_0x7f09268c, R.drawable.pdd_res_0x7f07056a);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("pdd_voip_call_note", "拼多多来电提醒", 4);
            notificationChannel.setLockscreenVisibility(1);
            notificationChannel.setDescription("拼多多来电提醒");
            notificationChannel.enableVibration(true);
            if (!g(context, notificationChannel)) {
                return;
            }
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "pdd_voip_call_note");
        PendingIntent pendingIntent = null;
        try {
            pendingIntent = m.a(context, 0, new Intent(context, VoiceCallActivity.class), 0);
        } catch (Exception unused) {
        }
        builder.setBadgeIconType(0).setSmallIcon(R.drawable.pdd_res_0x7f07056a).setContentIntent(pendingIntent).setChannelId("pdd_voip_call_note").setContent(remoteViews).setVibrate(new long[]{100, 1000, 1000}).setDefaults(1).setFullScreenIntent(pendingIntent, true).setCustomHeadsUpContentView(remoteViews);
        Notification build = builder.build();
        build.flags = 160;
        if (f == -1) {
            f = RandomUtils.getInstance().nextInt();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072X9\u0005\u0007%s", "0", Integer.valueOf(f));
        NotificationHelper.e(context, f, build);
    }

    public static void d() {
        if (f == -1) {
            return;
        }
        ((NotificationManager) l.P(NewBaseApplication.getContext(), "notification")).cancel(f);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Xa\u0005\u0007%s", "0", Integer.valueOf(f));
        f = -1;
    }

    private static boolean g(Context context, NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) c.b(context, NotificationManager.class, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification.VoipNotificationUtil");
            if (k.c(notificationManager)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072X7", "0");
                return false;
            }
            k.a(notificationManager, notificationChannel, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification.VoipNotificationUtil");
            return true;
        }
        return true;
    }

    public static Notification a(String str, String str2, boolean z) {
        PendingIntent pendingIntent;
        Context context = NewBaseApplication.getContext();
        if (str2 == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("pdd_voip_call", "拼多多通话", 2);
            notificationChannel.setDescription("拼多多通话");
            if (Build.VERSION.SDK_INT >= 29) {
                notificationChannel.setAllowBubbles(false);
            }
            if (!g(context, notificationChannel)) {
                return null;
            }
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "pdd_voip_call");
        try {
            pendingIntent = m.a(context, 0, new Intent(context, VoiceCallActivity.class), 0);
        } catch (Exception unused) {
            pendingIntent = null;
        }
        builder.setBadgeIconType(0).setSmallIcon(R.drawable.pdd_res_0x7f07056a).setContentIntent(pendingIntent).setChannelId("pdd_voip_call").setContentTitle(str).setFullScreenIntent(null, false).setSound(null).setOngoing(true).setVibrate(new long[0]).setContentText(str2);
        Notification build = builder.build();
        build.flags = 32;
        build.sound = null;
        if (Build.VERSION.SDK_INT >= 21) {
            build.headsUpContentView = null;
        }
        if (z) {
            if (e == -1) {
                e = RandomUtils.getInstance().nextInt();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072WG\u0005\u0007%s", "0", Integer.valueOf(e));
            NotificationHelper.e(context, e, build);
        }
        return build;
    }
}
