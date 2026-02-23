package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification;

import android.content.Intent;
import android.os.Build;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sa.aop.c;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a() {
        String string;
        i c = p.b().c();
        if (c.f10654a != 4 && c.n) {
            if (c.t()) {
                string = "邀请你视频通话";
            } else {
                string = "邀请你语音通话";
            }
        } else if (c.t()) {
            string = ImString.getString((int) R.string.app_chat_voip_video_notice_msg);
        } else {
            string = ImString.getString((int) R.string.app_chat_voip_voice_notice_msg);
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_voip_notification_5960", true) && Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent(NewBaseApplication.getContext(), NotificationForegroundService.class);
            intent.putExtra("title", p.b().c().c);
            intent.putExtra("msg", string);
            c.b(NewBaseApplication.getContext(), intent, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification.NotificationWrapper#showNotification");
            return;
        }
        b.a(p.b().c().c, string, true);
    }

    public static void b() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_voip_notification_5960", true)) {
            NewBaseApplication.getContext().stopService(new Intent(NewBaseApplication.getContext(), NotificationForegroundService.class));
        }
    }
}
