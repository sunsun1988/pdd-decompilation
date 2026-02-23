package com.xunmeng.pinduoduo.chat.messagebox.service.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11991a;
    private String o;
    private Map<String, Long> p = new ConcurrentHashMap();
    private int q = -1;

    private void r() {
        long c;
        if (com.android.efix.d.c(new Object[0], this, f11991a, false, 21633).f1422a) {
            return;
        }
        int i = 0;
        for (String str : this.p.keySet()) {
            Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, str);
            if (l == null) {
                c = 0;
            } else {
                c = com.xunmeng.pinduoduo.aop_defensor.p.c(l);
            }
            com.xunmeng.pinduoduo.p.a.b.z().putLong(str, c);
            i = (int) (i + c);
        }
        if (i != this.q) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Rt\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(this.q), this.p.toString());
            this.q = i;
            com.xunmeng.pinduoduo.p.a.b.z().A(i);
            MessageCenter.getInstance().send(new Message0(BotMessageConstants.ON_PUSH_NOTIFICATION_UNREAD_COUNT_CHECKOUT));
            a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("badge_message_box");
            if (g != null) {
                g.c(i);
            }
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.o).c().a(i);
        }
    }

    public void b(List<MsgboxConversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f11991a, false, 21619).f1422a) {
            return;
        }
        this.p.clear();
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.y

            /* renamed from: a  reason: collision with root package name */
            private final w f11993a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11993a.m((MsgboxConversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11993a = this;
            }
        });
        r();
    }

    public void c(List<MsgboxConversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f11991a, false, 21625).f1422a) {
            return;
        }
        m.b.i(list).o(z.f11994a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.aa

            /* renamed from: a  reason: collision with root package name */
            private final w f11964a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11964a.k((MsgboxConversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11964a = this;
            }
        });
        r();
    }

    public void d(List<MsgboxConversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f11991a, false, 21626).f1422a) {
            return;
        }
        m.b.i(list).o(ab.f11965a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.ac

            /* renamed from: a  reason: collision with root package name */
            private final w f11966a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11966a.i((MsgboxConversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11966a = this;
            }
        });
        r();
    }

    public void e(List<MsgboxConversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f11991a, false, 21627).f1422a) {
            return;
        }
        m.b.i(list).o(ad.f11967a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.ae

            /* renamed from: a  reason: collision with root package name */
            private final w f11968a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11968a.g((MsgboxConversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11968a = this;
            }
        });
        r();
    }

    public void f(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f11991a, false, 21631).f1422a && !TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.chat.messagebox.service.h.a().contains(str)) {
            List<String> r = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().r(str, this.o);
            com.xunmeng.pinduoduo.push.h.d().c();
            NotificationHelper.b(NewBaseApplication.getContext(), r);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, str, 0L);
            r();
            MsgboxConversation m = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.o).c().m(str);
            if (m != null) {
                m.setUnreadCount(0);
                m.setMarkUnread(false);
                com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.o).c().s(m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(MsgboxConversation msgboxConversation) {
        if (msgboxConversation != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean j(MsgboxConversation msgboxConversation) {
        if (msgboxConversation != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean l(MsgboxConversation msgboxConversation) {
        if (msgboxConversation != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(MsgboxConversation msgboxConversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, msgboxConversation.getMsgGroup(), Long.valueOf(msgboxConversation.getAllUnreadCount()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(MsgboxConversation msgboxConversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, msgboxConversation.getMsgGroup(), 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(MsgboxConversation msgboxConversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, msgboxConversation.getMsgGroup(), Long.valueOf(msgboxConversation.getAllUnreadCount()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(MsgboxConversation msgboxConversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, msgboxConversation.getMsgGroup(), Long.valueOf(msgboxConversation.getAllUnreadCount()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(String str) {
        b(new g(str).a());
    }

    public w(final String str) {
        this.o = str;
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "PConversationUnreadNodeV2#initUnreadMap", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.x

            /* renamed from: a  reason: collision with root package name */
            private final w f11992a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f11992a.n(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11992a = this;
                this.b = str;
            }
        });
    }
}
