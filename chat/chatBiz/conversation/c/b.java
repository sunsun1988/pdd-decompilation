package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_badge.enitity.BadgeResult;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsGroupConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.chat.api.foundation.a implements MessageReceiver {
    private static com.xunmeng.pinduoduo.mmkv.a k;
    public a b;
    private Boolean q;
    private com.xunmeng.pinduoduo.app_badge.c r;

    /* renamed from: a  reason: collision with root package name */
    public int f10242a = -1;
    private Boolean s = null;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.app_badge.c {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ int d(Conversation conversation, Conversation conversation2) {
            if (conversation == null && conversation2 == null) {
                return 0;
            }
            if (conversation == null) {
                return -1;
            }
            if (conversation2 == null) {
                return 1;
            }
            long mills = DateUtil.getMills(conversation2.getUpdateTime()) - DateUtil.getMills(conversation.getUpdateTime());
            if (mills == 0) {
                if (conversation.getUid() == null) {
                    return -1;
                }
                if (conversation2.getUid() == null) {
                    return 1;
                }
                return conversation2.getUid().compareTo(conversation.getUid());
            } else if (mills <= 0) {
                return -1;
            } else {
                return 1;
            }
        }

        @Override // com.xunmeng.pinduoduo.app_badge.c
        public void a(final BadgeResult badgeResult) {
            if (badgeResult == null || b.this.f10242a == badgeResult.count) {
                return;
            }
            b.this.f10242a = badgeResult.count;
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatTabUnreadTip#unread_count_tip", new Runnable(this, badgeResult) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.c

                /* renamed from: a  reason: collision with root package name */
                private final b.AnonymousClass1 f10243a;
                private final BadgeResult b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10243a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10243a = this;
                    this.b = badgeResult;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(BadgeResult badgeResult) {
            List<Conversation> k;
            String str;
            int i;
            if (b.this.f10242a <= 0) {
                b.this.f();
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_unread_conv_query_opt_6370", true)) {
                k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.b.a().e(Arrays.asList(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2), com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1), com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6)));
            } else {
                arrayList.addAll(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2)).k());
                arrayList.addAll(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1)).k());
                arrayList.addAll(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6)).k());
                k = m.b.i(arrayList).o(d.f10244a).k();
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_unread_tip_conv_sort_5630", true)) {
                Collections.sort(k, e.f10245a);
            }
            JsonObject jsonObject = new JsonObject();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                com.google.gson.g gVar = new com.google.gson.g();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
                boolean z = false;
                while (V.hasNext()) {
                    Conversation conversation = (Conversation) V.next();
                    if (z) {
                        break;
                    }
                    if ((conversation instanceof MConversation) && !(z & true)) {
                        MConversation mConversation = (MConversation) conversation;
                        if (!(z & true) && TextUtils.equals(com.xunmeng.pinduoduo.chat.base.c.r.a(), mConversation.getMallId(com.aimi.android.common.auth.b.g()))) {
                            z |= true;
                            i = 2;
                        } else if (!(z & true)) {
                            i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).e();
                            z |= true;
                        } else {
                            i = 0;
                        }
                        str = mConversation.getMallId(com.aimi.android.common.auth.b.g());
                    } else if ((conversation instanceof MomentsConversation) && !(z & true)) {
                        i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(1).e();
                        z |= true;
                        str = conversation.getUid();
                    } else if ((conversation instanceof MomentsGroupConversation) && !(z & true)) {
                        i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(6).e();
                        z |= true;
                        str = conversation.getUid();
                    } else {
                        str = com.pushsdk.a.d;
                        i = 0;
                    }
                    if (i > 0) {
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("conv_uid", str);
                        jsonObject2.addProperty("chat_type_id", Integer.valueOf(i));
                        gVar.d(jsonObject2);
                    }
                }
                jsonObject.add("unread_conversations", gVar);
            }
            jsonObject.addProperty("unread_count", Integer.valueOf(badgeResult.count));
            PLog.logI("ChatTabUnreadTip", "data: %s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            b.this.g().putString("chat_tab_tip_unread_data", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean e(Conversation conversation) {
            if (conversation.getAllUnreadCount() > 0) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void p();
    }

    public void d() {
        this.q = false;
    }

    public void j() {
        this.b = null;
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072VM\u0005\u0007%s\u0005\u0007%s", "0", message0.name, message0.payload);
        if (this.q == null) {
            this.q = true;
            a aVar = this.b;
            if (aVar != null) {
                aVar.p();
            }
        }
    }

    public static b c() {
        return (b) com.xunmeng.pinduoduo.chat.api.foundation.o.a(b.class);
    }

    private boolean t() {
        if (this.s == null) {
            this.s = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_tab_unread_tip_5620", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.s);
    }

    public boolean e() {
        Boolean bool = this.q;
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            return true;
        }
        return false;
    }

    public com.xunmeng.pinduoduo.mmkv.a g() {
        if (k == null) {
            k = new MMKVCompat.a(MMKVModuleSource.Chat, "chat_tab_tip").f();
        }
        return k;
    }

    public com.xunmeng.pinduoduo.app_badge.c h() {
        if (this.r == null) {
            this.r = new AnonymousClass1();
        }
        return this.r;
    }

    public void f() {
        g().putString("chat_tab_tip_unread_data", com.pushsdk.a.d);
    }

    public void i() {
        if (t() && com.aimi.android.common.auth.b.K() && com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1)) && com.xunmeng.pinduoduo.chat.mallsdk.g.a().c()) {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.d.a(h(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        super.l();
        PLog.logI("ChatTabUnreadTip", "init", "0");
        if (t()) {
            MessageCenter.getInstance().register(this, "chat_tab_unread_hint_showed");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void m() {
        super.m();
        this.q = false;
        f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void n() {
        super.n();
    }
}
