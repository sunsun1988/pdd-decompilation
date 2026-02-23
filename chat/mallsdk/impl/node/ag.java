package com.xunmeng.pinduoduo.chat.mallsdk.impl.node;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.httpcall.bean.ConvSyncBean;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag {
    private static com.xunmeng.pinduoduo.mmkv.a p = new MMKVCompat.a(MMKVModuleSource.Chat, "app_chat_mall_conversation_sync_node").f();
    private String o;

    public void a(String str) {
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("SyncConversationNode", "onConversationSync %s", str);
        List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(str, ConvSyncBean.class);
        if (g != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g) != 0) {
            final boolean c = com.xunmeng.pinduoduo.chat.mallsdk.g.a().c();
            m.b.i(g).o(ah.f11909a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, c) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.ai

                /* renamed from: a  reason: collision with root package name */
                private final ag f11910a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11910a.m(this.b, (ConvSyncBean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11910a = this;
                    this.b = c;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Conversation conversation, ConvSyncBean convSyncBean) {
        q(conversation, convSyncBean, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean n(ConvSyncBean convSyncBean) {
        if (convSyncBean.state_type != ConvSyncBean.StateType.TYPE_SELF_DELETE) {
            return true;
        }
        return false;
    }

    private void q(Conversation conversation, ConvSyncBean convSyncBean, boolean z) {
        if (convSyncBean.state_type != ConvSyncBean.StateType.TYPE_SELF_READ && convSyncBean.state_type != ConvSyncBean.StateType.TYPE_OTHER_READ) {
            if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_TOP) {
                conversation.setTop(convSyncBean.state_data.top);
                return;
            }
            return;
        }
        if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_SELF_READ) {
            if (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(com.pushsdk.a.d + convSyncBean.state_data.op_msg_id, conversation.getLastReadMsgId())) {
                conversation.setLastReadMsgId(com.pushsdk.a.d + convSyncBean.state_data.op_msg_id);
            }
        }
        if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_OTHER_READ) {
            if (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(com.pushsdk.a.d + convSyncBean.state_data.op_msg_id, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "last_Opposite_Read_MsgId"))) {
                Map<String, Object> ext = conversation.getExt();
                com.xunmeng.pinduoduo.aop_defensor.l.I(ext, "last_Opposite_Read_MsgId", com.pushsdk.a.d + convSyncBean.state_data.op_msg_id);
            }
        }
        if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_SELF_READ) {
            r(conversation, convSyncBean, z);
        }
    }

    private void s() {
        List k;
        List<Conversation> k2 = com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).c().k();
        new ArrayList();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_mmkv_failed_history_unread_6120", true)) {
            k = m.b.i(k2).o(ap.f11917a).o(aq.f11918a).k();
        } else {
            k = m.b.i(k2).o(ar.f11919a).k();
        }
        m.b.i(k).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.as

            /* renamed from: a  reason: collision with root package name */
            private final ag f11920a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11920a.c((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11920a = this;
            }
        });
    }

    private void t(ConvSyncBean convSyncBean) {
        List<ConvSyncBean> u = u(convSyncBean.conv_uid);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_save_all_conv_sync_6060", true) && u != null && com.xunmeng.pinduoduo.aop_defensor.l.u(u) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(u);
            while (V.hasNext()) {
                ConvSyncBean convSyncBean2 = (ConvSyncBean) V.next();
                if (convSyncBean2 != null && convSyncBean2.state_type == convSyncBean.state_type) {
                    V.remove();
                }
            }
        }
        u.add(convSyncBean);
        x(v(convSyncBean.conv_uid), com.xunmeng.pinduoduo.chat.api.foundation.f.e(u));
    }

    private String v(String str) {
        return "Conv_Sync_" + this.o + "_" + str;
    }

    private String w(String str) {
        return p.b(str);
    }

    private void x(String str, String str2) {
        p.putString(str, str2);
    }

    public void b() {
        m.b.i(com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).c().k()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.ao

            /* renamed from: a  reason: collision with root package name */
            private final ag f11916a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11916a.j((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11916a = this;
            }
        });
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_set_init_unread_6050", true)) {
            s();
        }
    }

    public void c(Conversation conversation) {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).d().s(conversation.getUid(), com.pushsdk.a.d)).o(at.f11921a).o(aj.f11911a).k());
        conversation.setUnreadCount(u);
        com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).c().s(conversation);
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("SyncConversationNode", "uid %s updateConvUnread no self read %s", conversation.getUid(), Integer.valueOf(u));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(boolean z, ConvSyncBean convSyncBean) {
        Conversation l = com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).c().l(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(convSyncBean.conv_uid, com.aimi.android.common.auth.b.g()));
        if (l != null) {
            q(l, convSyncBean, false);
            com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).c().s(l);
        } else if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_save_all_conv_sync_6060", true)) {
            t(convSyncBean);
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_save_all_conv_sync_6060", true) && !z && l != null) {
            t(convSyncBean);
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_save_all_conv_sync_6060", true)) {
            t(convSyncBean);
        }
    }

    public ag(String str) {
        this.o = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean f(Message message) {
        return !com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.c(message.getLstMessage());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean g(Conversation conversation) {
        if (conversation.getAllUnreadCount() == 0 && TextUtils.isEmpty(conversation.getLastReadMsgId())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(Conversation conversation) {
        if (conversation.getDisplayTime() > (TimeStamp.getRealLocalTimeV2() - 7776000000L) / 1000) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean i(Conversation conversation) {
        if (conversation.getAllUnreadCount() == 0 && TextUtils.isEmpty(conversation.getLastReadMsgId())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean l(Message message) {
        return !com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.c(message.getLstMessage());
    }

    private void r(Conversation conversation, ConvSyncBean convSyncBean, boolean z) {
        if (TextUtils.equals(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.b(conversation.getUid(), com.aimi.android.common.auth.b.g()), convSyncBean.conv_uid) && convSyncBean.state_data.op_msg_id > 0) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x d = com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).d();
            String uid = conversation.getUid();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(d.s(uid, convSyncBean.state_data.op_msg_id + com.pushsdk.a.d)).o(am.f11914a).o(an.f11915a).k());
            if (z || u < conversation.getUnreadCount()) {
                conversation.setUnreadCount(u);
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("SyncConversationNode", "uid " + conversation.getUid() + " updateConvUnread by readCursor " + u);
            }
        }
    }

    private List<ConvSyncBean> u(String str) {
        List<ConvSyncBean> g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(w(v(str)), ConvSyncBean.class);
        if (g == null) {
            return new ArrayList();
        }
        return g;
    }

    public void d(final Conversation conversation, final String str) {
        m.b.i(u(str)).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str, conversation) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.ak

            /* renamed from: a  reason: collision with root package name */
            private final ag f11912a;
            private final String b;
            private final Conversation c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11912a.e(this.b, this.c, (ConvSyncBean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11912a = this;
                this.b = str;
                this.c = conversation;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str, Conversation conversation, ConvSyncBean convSyncBean) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_save_all_conv_sync_6060", true)) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("SyncConversationNode", "convSyncFromLocalData uid %s item %s", str, convSyncBean.toString());
        }
        q(conversation, convSyncBean, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(final Conversation conversation) {
        List<ConvSyncBean> u = u(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.b(conversation.getUid(), com.aimi.android.common.auth.b.g()));
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(u) > 0) {
            m.b.i(u).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, conversation) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.al

                /* renamed from: a  reason: collision with root package name */
                private final ag f11913a;
                private final Conversation b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11913a.k(this.b, (ConvSyncBean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11913a = this;
                    this.b = conversation;
                }
            });
            com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).c().s(conversation);
        }
    }
}
