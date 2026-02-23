package com.xunmeng.pinduoduo.chat.messagebox.service.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.messagebox.service.b.o;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    private String g;
    private g j;
    private Map<String, Long> h = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public Map<String, Long> f11982a = new ConcurrentHashMap();
    private boolean i = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.messagebox.service.b.o$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements c.a<MsgboxConversation> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean c(MsgboxConversation msgboxConversation) {
            if (msgboxConversation != null) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean e(MsgboxConversation msgboxConversation) {
            if (msgboxConversation != null) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean g(MsgboxConversation msgboxConversation) {
            if (msgboxConversation != null) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(MsgboxConversation msgboxConversation) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(o.this.f11982a, msgboxConversation.getMsgGroup(), Long.valueOf(msgboxConversation.getAllUnreadCount()));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(MsgboxConversation msgboxConversation) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(o.this.f11982a, msgboxConversation.getMsgGroup(), 0L);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(MsgboxConversation msgboxConversation) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(o.this.f11982a, msgboxConversation.getMsgGroup(), Long.valueOf(msgboxConversation.getAllUnreadCount()));
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<MsgboxConversation> list) {
            m.b.i(list).o(q.f11985a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.r

                /* renamed from: a  reason: collision with root package name */
                private final o.AnonymousClass1 f11986a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11986a.f((MsgboxConversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11986a = this;
                }
            });
            o.this.e();
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<MsgboxConversation> list) {
            m.b.i(list).o(u.f11989a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.v

                /* renamed from: a  reason: collision with root package name */
                private final o.AnonymousClass1 f11990a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11990a.b((MsgboxConversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11990a = this;
                }
            });
            o.this.e();
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<MsgboxConversation> list) {
            m.b.i(list).o(s.f11987a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.t

                /* renamed from: a  reason: collision with root package name */
                private final o.AnonymousClass1 f11988a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11988a.d((MsgboxConversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11988a = this;
                }
            });
            o.this.e();
        }
    }

    public void b() {
        if (this.i) {
            return;
        }
        c();
        this.i = true;
        com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.g).c().h(new AnonymousClass1());
    }

    public void c() {
        this.f11982a.clear();
        m.b.i(this.j.a()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.p

            /* renamed from: a  reason: collision with root package name */
            private final o f11984a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11984a.f((MsgboxConversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11984a = this;
            }
        });
        e();
    }

    public void e() {
        long c;
        boolean z = false;
        int i = 0;
        for (String str : this.f11982a.keySet()) {
            Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f11982a, str);
            Long l2 = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, str);
            long j = 0;
            if (l == null) {
                c = 0;
            } else {
                c = com.xunmeng.pinduoduo.aop_defensor.p.c(l);
            }
            if (l2 != null) {
                j = com.xunmeng.pinduoduo.aop_defensor.p.c(l2);
            }
            if (j != c) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.h, str, Long.valueOf(c));
                z = true;
            }
            com.xunmeng.pinduoduo.p.a.b.z().putLong(str, c);
            i = (int) (i + c);
        }
        if (z || !this.i) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007309\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), this.f11982a.toString());
            com.xunmeng.pinduoduo.p.a.b.z().A(i);
            MessageCenter.getInstance().send(new Message0(BotMessageConstants.ON_PUSH_NOTIFICATION_UNREAD_COUNT_CHECKOUT));
            a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("badge_message_box");
            if (g != null) {
                g.c(i);
            }
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.g).c().a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(MsgboxConversation msgboxConversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f11982a, msgboxConversation.getMsgGroup(), Long.valueOf(msgboxConversation.getAllUnreadCount()));
    }

    public o(String str) {
        this.g = str;
        this.j = new g(str);
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.chat.messagebox.service.h.a().contains(str)) {
            List<String> r = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().r(str, this.g);
            com.xunmeng.pinduoduo.push.h.d().c();
            NotificationHelper.b(NewBaseApplication.getContext(), r);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f11982a, str, 0L);
            e();
            MsgboxConversation m = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.g).c().m(str);
            if (m != null) {
                m.setUnreadCount(0);
                m.setMarkUnread(false);
                com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.g).c().s(m);
            }
        }
    }
}
