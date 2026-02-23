package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.MessagePO;
import com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.httpcall.bean.ConvSyncBean;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    private String s;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a t;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g u;
    private com.xunmeng.pinduoduo.mmkv.a v = new MMKVCompat.a(MMKVModuleSource.Chat, "app_chat_datasdk_conv_read_cursor").f();
    private com.xunmeng.pinduoduo.mmkv.a w = new MMKVCompat.a(MMKVModuleSource.Chat, "app_chat_datasdk_conv_sync_bean").f();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(String str, Conversation conversation, ConvSyncBean convSyncBean) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("SyncConversationNode", "convSyncFromLocalData uid %s item %s", str, convSyncBean.toString());
        x(conversation, convSyncBean, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Conversation conversation, ConvSyncBean convSyncBean) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("SyncConversationNode", "exeOnceAfterSync item %s", convSyncBean.toString());
        x(conversation, convSyncBean, true);
    }

    private void A(ConvSyncBean convSyncBean) {
        List<ConvSyncBean> B = B(convSyncBean.conv_uid);
        if (B != null && com.xunmeng.pinduoduo.aop_defensor.l.u(B) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(B);
            while (V.hasNext()) {
                ConvSyncBean convSyncBean2 = (ConvSyncBean) V.next();
                if (convSyncBean2 != null && convSyncBean2.state_type == convSyncBean.state_type) {
                    V.remove();
                }
            }
        }
        B.add(convSyncBean);
        E(C(convSyncBean.conv_uid), com.xunmeng.pinduoduo.chat.api.foundation.f.e(B));
    }

    private String C(String str) {
        return "Conv_Sync_" + this.s + "_" + str;
    }

    private String D(String str) {
        return this.w.b(str);
    }

    private void E(String str, String str2) {
        this.w.putString(str, str2);
    }

    private String G(String str) {
        return "Conv_Read_Cursor_" + this.s + "_" + str;
    }

    private long H(String str) {
        return this.v.getLong(str, 0L);
    }

    private void I(String str, long j) {
        this.v.putLong(str, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean p(ConvSyncBean convSyncBean) {
        if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_SELF_DELETE) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean r(ConvSyncBean convSyncBean) {
        if (convSyncBean.state_type != ConvSyncBean.StateType.TYPE_SELF_DELETE) {
            return true;
        }
        return false;
    }

    private void x(Conversation conversation, ConvSyncBean convSyncBean, boolean z) {
        String str;
        int i;
        if (convSyncBean.state_type != ConvSyncBean.StateType.TYPE_SELF_READ && convSyncBean.state_type != ConvSyncBean.StateType.TYPE_OTHER_READ) {
            if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_SHIELD) {
                if (convSyncBean.state_data.shield) {
                    i = Conversation.RemindTypeConstant.type_shield;
                } else {
                    i = Conversation.RemindTypeConstant.type_no_shield;
                }
                conversation.setRemindType(i);
                return;
            } else if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_TOP) {
                conversation.setTop(convSyncBean.state_data.top);
                return;
            } else if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_GROUP_FREQUENCE) {
                Map<String, Object> ext = conversation.getExt();
                if (convSyncBean.state_data.freq) {
                    str = "1";
                } else {
                    str = "0";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(ext, "group_message_frequence_control", str);
                return;
            } else {
                return;
            }
        }
        F(Arrays.asList(convSyncBean));
        if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_SELF_READ && TextUtils.equals(conversation.getUid(), convSyncBean.conv_uid) && convSyncBean.state_data.op_msg_id > 0) {
            if (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(com.pushsdk.a.d + convSyncBean.state_data.op_msg_id, conversation.getLastReadMsgId())) {
                conversation.setLastReadMsgId(com.pushsdk.a.d + convSyncBean.state_data.op_msg_id);
            }
        }
        if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_OTHER_READ) {
            if (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(com.pushsdk.a.d + convSyncBean.state_data.op_msg_id, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "last_Opposite_Read_MsgId"))) {
                Map<String, Object> ext2 = conversation.getExt();
                com.xunmeng.pinduoduo.aop_defensor.l.I(ext2, "last_Opposite_Read_MsgId", com.pushsdk.a.d + convSyncBean.state_data.op_msg_id);
            }
        }
        if (convSyncBean.state_type == ConvSyncBean.StateType.TYPE_SELF_READ) {
            y(Arrays.asList(conversation), Arrays.asList(convSyncBean), z);
        }
    }

    private void z() {
        m.b.i(m.b.i(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.s).b().k()).o(z.f11001a).k()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.aa

            /* renamed from: a  reason: collision with root package name */
            private final o f10892a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10892a.g((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10892a = this;
            }
        });
    }

    public void a(List<ConvSyncBean> list, final boolean z) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            m.b.i(list).o(p.f10991a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, z) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.q

                /* renamed from: a  reason: collision with root package name */
                private final o f10992a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10992a.q(this.b, (ConvSyncBean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10992a = this;
                    this.b = z;
                }
            });
            m.b.i(list).o(v.f10997a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.w

                /* renamed from: a  reason: collision with root package name */
                private final o f10998a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10998a.o((ConvSyncBean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10998a = this;
                }
            });
        }
    }

    public void b() {
        m.b.i(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.s).b().k()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.y

            /* renamed from: a  reason: collision with root package name */
            private final o f11000a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11000a.i((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11000a = this;
            }
        });
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(ConvSyncBean convSyncBean) {
        if (!TextUtils.isEmpty(convSyncBean.conv_uid) && convSyncBean.state_data.op_msg_id > 0) {
            I(G(convSyncBean.conv_uid), convSyncBean.state_data.op_msg_id);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Conversation conversation) {
        new com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.a(this.s).a(conversation.getUid(), 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean m(MessagePO messagePO) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.c(this.s, messagePO).showUnread();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean n(MessagePO messagePO) {
        String str = this.s;
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.b(str, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.c(str, messagePO));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(ConvSyncBean convSyncBean) {
        if (convSyncBean.state_data != null && convSyncBean.state_data.keep_conv) {
            new com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.a(this.s).b(convSyncBean.conv_uid, convSyncBean.state_data.op_msg_id, true);
        } else {
            new com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.a(this.s).b(convSyncBean.conv_uid, convSyncBean.state_data.op_msg_id, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(boolean z, ConvSyncBean convSyncBean) {
        Conversation l = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.s).b().l(convSyncBean.conv_uid);
        if (l != null) {
            x(l, convSyncBean, z);
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.s).b().s(l);
        }
        A(convSyncBean);
    }

    public o(String str) {
        this.s = str;
        this.t = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a(str);
        this.u = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g(str);
    }

    private List<ConvSyncBean> B(String str) {
        List<ConvSyncBean> g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(D(C(str)), ConvSyncBean.class);
        if (g == null) {
            return new ArrayList();
        }
        return g;
    }

    private void F(List<ConvSyncBean> list) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.ac

            /* renamed from: a  reason: collision with root package name */
            private final o f10894a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10894a.e((ConvSyncBean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10894a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(Conversation conversation) {
        if (conversation.getAllUnreadCount() == 0 && TextUtils.isEmpty(conversation.getLastReadMsgId())) {
            return true;
        }
        return false;
    }

    private void y(List<Conversation> list, final List<ConvSyncBean> list2, final boolean z) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, list2, z) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.x

            /* renamed from: a  reason: collision with root package name */
            private final o f10999a;
            private final List b;
            private final boolean c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10999a.k(this.b, this.c, (Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10999a = this;
                this.b = list2;
                this.c = z;
            }
        });
    }

    public void c(final Conversation conversation, final String str) {
        m.b.i(B(str)).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str, conversation) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.ab

            /* renamed from: a  reason: collision with root package name */
            private final o f10893a;
            private final String b;
            private final Conversation c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10893a.f(this.b, this.c, (ConvSyncBean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10893a = this;
                this.b = str;
                this.c = conversation;
            }
        });
    }

    public long d(String str) {
        return H(G(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(final Conversation conversation) {
        List<ConvSyncBean> B = B(conversation.getUid());
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(B) > 0) {
            m.b.i(B).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, conversation) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.r

                /* renamed from: a  reason: collision with root package name */
                private final o f10993a;
                private final Conversation b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10993a.j(this.b, (ConvSyncBean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10993a = this;
                    this.b = conversation;
                }
            });
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.s).b().s(conversation);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(List list, final boolean z, final Conversation conversation) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, conversation, z) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.s

            /* renamed from: a  reason: collision with root package name */
            private final o f10994a;
            private final Conversation b;
            private final boolean c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10994a.l(this.b, this.c, (ConvSyncBean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10994a = this;
                this.b = conversation;
                this.c = z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Conversation conversation, boolean z, ConvSyncBean convSyncBean) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(conversation.getUid(), convSyncBean.conv_uid) && convSyncBean.state_data.op_msg_id > 0) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g gVar = this.u;
            String uid = conversation.getUid();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(gVar.r(uid, convSyncBean.state_data.op_msg_id + com.pushsdk.a.d)).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.t

                /* renamed from: a  reason: collision with root package name */
                private final o f10995a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f10995a.n((MessagePO) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10995a = this;
                }
            }).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.u

                /* renamed from: a  reason: collision with root package name */
                private final o f10996a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f10996a.m((MessagePO) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10996a = this;
                }
            }).k());
            if (z || u < conversation.getUnreadCount()) {
                conversation.setUnreadCount(u);
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("SyncConversationNode", "uid " + conversation.getUid() + " updateConvUnread by readCursor " + u);
            }
        }
    }
}
