package com.xunmeng.pinduoduo.chat.messagebox.sync.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(int[] iArr, MsgboxConversation msgboxConversation) {
        iArr[0] = l.b(iArr, 0) + msgboxConversation.getAllUnreadCount();
    }

    public static void a(String str, final String str2) {
        final String g = com.aimi.android.common.auth.b.g();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageBoxSyncNode#onNotificationClick", new Runnable(g, str2) { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.a.b

            /* renamed from: a  reason: collision with root package name */
            private final String f12008a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                a.e(this.f12008a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12008a = g;
                this.b = str2;
            }
        });
        t.b(90465, 56);
    }

    public static void b() {
        c();
        MessageCenter.getInstance().send(new Message0(BotMessageConstants.ON_PUSH_NOTIFICATION_STATUS_CHANGED));
    }

    public static void c() {
        int s;
        String g = com.aimi.android.common.auth.b.g();
        if (TextUtils.isEmpty(g)) {
            g = com.aimi.android.common.auth.b.o();
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_get_unread_from_conv_5660", true)) {
            final int[] iArr = new int[1];
            m.b.i(new com.xunmeng.pinduoduo.chat.messagebox.service.b.g(com.aimi.android.common.auth.b.g()).a()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(iArr) { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.a.c

                /* renamed from: a  reason: collision with root package name */
                private final int[] f12009a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    a.d(this.f12009a, (MsgboxConversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12009a = iArr;
                }
            });
            s = l.b(iArr, 0);
        } else {
            s = (int) com.xunmeng.pinduoduo.chat.messagebox.service.a.b().s(g);
        }
        com.xunmeng.pinduoduo.p.a.b.z().A(s);
        a.C0390a g2 = com.xunmeng.pinduoduo.app_badge.a.g("badge_message_box");
        if (g2 != null) {
            g2.c(s);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730I\u0005\u0007%s", "0", Integer.valueOf(s));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(String str, String str2) {
        com.xunmeng.pinduoduo.chat.messagebox.service.g.a(str).b().p(str2);
        b();
        d.b(str2);
    }
}
