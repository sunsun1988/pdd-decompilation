package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.InstructMessageSyncNode;
import com.xunmeng.pinduoduo.chat.datasdk.sync.MsgSyncItem;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class InstructMessageSyncNode {
    private String u;
    private Map<String, String> v = new ConcurrentHashMap();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ModifyMsgInfo {
        public List<String> delete_context_field_list;
        public JsonObject merge_context_field;
        public JsonObject merge_info_field;
        public String msg_id;
        public Operator operator;
        public String update_content;
        public JsonObject update_info;
        public String update_sub_state;
        public int update_type;

        public String toString() {
            return "ModifyMsgInfo{msg_id='" + this.msg_id + "', update_type=" + this.update_type + ", update_content='" + this.update_content + "', update_info=" + this.update_info + ", update_sub_state='" + this.update_sub_state + "', operator=" + this.operator + '}';
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Operator {
        public String name;
        public String user_id;
        public int user_type;

        public String toString() {
            return "Operator{user_id='" + this.user_id + "', user_type=" + this.user_type + ", name='" + this.name + "'}";
        }
    }

    private boolean A(MsgSyncItem msgSyncItem) {
        if (this.v.containsKey(msgSyncItem.message.getTo().getUid())) {
            boolean d = com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(msgSyncItem.message.getMsg_id(), (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.v, msgSyncItem.message.getTo().getUid()));
            if (d) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("InstructMessageSyncNode", "msgIdLargerThanQuitConvMsgId groupId " + msgSyncItem.message.getTo().getUid() + " msgId " + msgSyncItem.message.getMsg_id());
            }
            return d;
        }
        return true;
    }

    private void B(MsgSyncItem msgSyncItem) {
        ModifyMsgInfo modifyMsgInfo;
        JsonObject info = msgSyncItem.message.getInfo();
        if (info == null || (modifyMsgInfo = (ModifyMsgInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(info, ModifyMsgInfo.class)) == null) {
            return;
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("InstructMessageSyncNode", "InstructMessageSyncNode exeInstructMsg infoBean: %s,  anchorMsgId: %s", modifyMsgInfo.toString(), msgSyncItem.message.getMsg_id());
        if (modifyMsgInfo.update_type == 1) {
            C(modifyMsgInfo);
        } else if (modifyMsgInfo.update_type == 2) {
            D(modifyMsgInfo);
        } else if (modifyMsgInfo.update_type == 3) {
            E(modifyMsgInfo);
        }
    }

    private void C(final ModifyMsgInfo modifyMsgInfo) {
        JsonObject context;
        final Message m = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).c().m(modifyMsgInfo.msg_id, null);
        if (m != null) {
            final LstMessage lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(m.getMessageBody(), LstMessage.class);
            if (modifyMsgInfo.update_content != null) {
                lstMessage.setContent(modifyMsgInfo.update_content);
            }
            if (modifyMsgInfo.update_info != null) {
                lstMessage.setInfo(modifyMsgInfo.update_info);
            }
            if (modifyMsgInfo.update_sub_state != null) {
                lstMessage.setSubState(modifyMsgInfo.update_sub_state);
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_clear_image_video_cache_6340", true)) {
                m.clearCache();
                if (1 == m.getType() || 14 == m.getType()) {
                    ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InstructMessageSyncNode#sdk_msg_modify", new Runnable(this, m, modifyMsgInfo) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.o

                        /* renamed from: a  reason: collision with root package name */
                        private final InstructMessageSyncNode f10982a;
                        private final Message b;
                        private final InstructMessageSyncNode.ModifyMsgInfo c;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f10982a.m(this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10982a = this;
                            this.b = m;
                            this.c = modifyMsgInfo;
                        }
                    });
                }
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_modify_message_context_field_5830", true) && modifyMsgInfo.delete_context_field_list != null) {
                m.b.i(modifyMsgInfo.delete_context_field_list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.p

                    /* renamed from: a  reason: collision with root package name */
                    private final LstMessage f10983a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        InstructMessageSyncNode.l(this.f10983a, (String) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10983a = lstMessage;
                    }
                });
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_merge_message_context_field_6170", true) && modifyMsgInfo.merge_context_field != null) {
                if (lstMessage.getContext() == null) {
                    context = new JsonObject();
                } else {
                    context = lstMessage.getContext();
                }
                for (Map.Entry<String, JsonElement> entry : modifyMsgInfo.merge_context_field.entrySet()) {
                    context.add(entry.getKey(), entry.getValue());
                }
                lstMessage.setContext(context);
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_modify_message_info_field_5830", true) && modifyMsgInfo.merge_info_field != null && lstMessage.getInfo() != null) {
                for (Map.Entry<String, JsonElement> entry2 : modifyMsgInfo.merge_info_field.entrySet()) {
                    lstMessage.getInfo().add(entry2.getKey(), entry2.getValue());
                }
            }
            m.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage));
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).c().t(m);
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("InstructMessageSyncNode", "InstructMessageSyncNode modifyMsg msg  " + m.getId() + " info " + modifyMsgInfo);
        }
    }

    private void D(ModifyMsgInfo modifyMsgInfo) {
        final Message m = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).c().m(modifyMsgInfo.msg_id, null);
        if (m != null) {
            new s(this.u).b(m);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_datasdk_modify_all_msg_contains_delete_6340", true)) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InstructMessageSyncNode#sdk_msg_delete", new Runnable(this, m) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.c

                    /* renamed from: a  reason: collision with root package name */
                    private final InstructMessageSyncNode f10970a;
                    private final Message b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f10970a.i(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10970a = this;
                        this.b = m;
                    }
                });
            }
        }
    }

    private void E(final ModifyMsgInfo modifyMsgInfo) {
        List list;
        Message m = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).c().m(modifyMsgInfo.msg_id, null);
        if (m != null) {
            if (modifyMsgInfo.operator != null && (list = (List) m.b.a(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u)).g(d.f10971a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.e

                /* renamed from: a  reason: collision with root package name */
                private final InstructMessageSyncNode f10972a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f10972a.h((ISDKOpenPoint) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10972a = this;
                }
            }).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(modifyMsgInfo) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.f

                /* renamed from: a  reason: collision with root package name */
                private final InstructMessageSyncNode.ModifyMsgInfo f10973a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    List a2;
                    a2 = ((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa) obj).a(Arrays.asList(this.f10973a.operator.user_id));
                    return a2;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10973a = modifyMsgInfo;
                }
            }).c(new ArrayList())) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                modifyMsgInfo.operator.name = ((UserInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getRemarkName();
            }
            new t(this.u).b(m, !com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.b(this.u, m), modifyMsgInfo.operator);
            m.clearCache();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean p(MsgSyncItem msgSyncItem) {
        if (msgSyncItem.message.getType() == 1004) {
            return true;
        }
        return false;
    }

    private void w(String str, GroupInstructInfo groupInstructInfo) {
        Group o;
        if ((groupInstructInfo.state_type == 4 || groupInstructInfo.state_type == 11) && (o = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).d().o(str)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(o.getGroupMembers()).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.b

            /* renamed from: a  reason: collision with root package name */
            private final InstructMessageSyncNode f10969a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f10969a.s((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10969a = this;
            }
        }).k()) == 0) {
            List k = m.b.i(groupInstructInfo.operated_users).n(j.f10977a).k();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                List<String> groupMembers = o.getGroupMembers();
                groupMembers.addAll(k);
                o.setGroupMembers(groupMembers);
                com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).d().r(o);
            }
        }
    }

    private void x(String str, GroupInstructInfo groupInstructInfo) {
        if (groupInstructInfo.state_type == 7) {
            new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.e(NewBaseApplication.getContext(), this.u).e(str, groupInstructInfo);
        }
    }

    private void y(String str, GroupInstructInfo groupInstructInfo) {
        if (groupInstructInfo.state_type == 19) {
            new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.e(NewBaseApplication.getContext(), this.u).f(str, groupInstructInfo);
        }
    }

    private void z(LstMessage lstMessage) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("InstructMessageSyncNode", "deleteGroupConversation groupId " + lstMessage.getTo().getUid() + "  msgId " + lstMessage.getMsg_id());
        Conversation l = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).b().l(lstMessage.getTo().getUid());
        if (l != null) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).b().q(l);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.v, lstMessage.getTo().getUid(), lstMessage.getMsg_id());
    }

    /* renamed from: c */
    public void t(MsgSyncItem msgSyncItem) {
        if (msgSyncItem.message.getType() == 1002) {
            B(msgSyncItem);
        }
    }

    public boolean d(MsgSyncItem msgSyncItem) {
        JsonObject info;
        GroupInstructInfo groupInstructInfo;
        if (msgSyncItem.message.getType() != 1004 || (info = msgSyncItem.message.getInfo()) == null || (groupInstructInfo = (GroupInstructInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(info, GroupInstructInfo.class)) == null) {
            return false;
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("InstructMessageSyncNode", "InstructMessageSyncNode isGroupInstructMsg infoBean " + groupInstructInfo.toString());
        if (groupInstructInfo.need_show != 0) {
            return false;
        }
        return true;
    }

    public void f(String str, final Message message, final JsonObject jsonObject) {
        m.b.i(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).c().r(str, message, 1000)).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, message, jsonObject) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.q

            /* renamed from: a  reason: collision with root package name */
            private final InstructMessageSyncNode f10984a;
            private final Message b;
            private final JsonObject c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10984a.j(this.b, this.c, (Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10984a = this;
                this.b = message;
                this.c = jsonObject;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa h(ISDKOpenPoint iSDKOpenPoint) {
        return iSDKOpenPoint.getUserService(this.u);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Message message) {
        new t(this.u).c(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.c(this.u, message), message, "2");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(Message message, ModifyMsgInfo modifyMsgInfo) {
        f(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.c(this.u, message), message, modifyMsgInfo.update_info);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(Set set) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).d().n(new ArrayList(set));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(MsgSyncItem msgSyncItem) {
        JsonObject info;
        GroupInstructInfo groupInstructInfo;
        if (msgSyncItem.message.getType() == 1004 && (info = msgSyncItem.message.getInfo()) != null && (groupInstructInfo = (GroupInstructInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(info, GroupInstructInfo.class)) != null) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("InstructMessageSyncNode", "doOnGroupInstructEvent groupId %s, infoBean %s", msgSyncItem.message.getTo().getUid(), groupInstructInfo.toString());
            w(msgSyncItem.message.getTo().getUid(), groupInstructInfo);
            x(msgSyncItem.message.getTo().getUid(), groupInstructInfo);
            y(msgSyncItem.message.getTo().getUid(), groupInstructInfo);
            if (groupInstructInfo.state_type == 5) {
                z(msgSyncItem.message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean s(String str) {
        return TextUtils.equals(str, com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).f().getSelfUserId(this.u));
    }

    public InstructMessageSyncNode(String str) {
        this.u = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(LstMessage lstMessage, String str) {
        JsonObject context = lstMessage.getContext();
        if (context != null && context.has(str)) {
            context.remove(str);
        }
    }

    public boolean a(MsgSyncItem msgSyncItem) {
        return A(msgSyncItem);
    }

    public void b(List<MsgSyncItem> list) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.a

            /* renamed from: a  reason: collision with root package name */
            private final InstructMessageSyncNode f10947a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10947a.t((MsgSyncItem) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10947a = this;
            }
        });
    }

    public void e(List<MsgSyncItem> list) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.k

            /* renamed from: a  reason: collision with root package name */
            private final InstructMessageSyncNode f10978a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10978a.q((MsgSyncItem) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10978a = this;
            }
        });
        final HashSet hashSet = new HashSet();
        m.b.i(list).o(l.f10979a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashSet) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.m

            /* renamed from: a  reason: collision with root package name */
            private final Set f10980a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10980a.add(((MsgSyncItem) obj).message.getTo().getUid());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10980a = hashSet;
            }
        });
        if (hashSet.size() > 0) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InstructMessageSyncNode#doOnGroupInstructEvent", new Runnable(this, hashSet) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.n

                /* renamed from: a  reason: collision with root package name */
                private final InstructMessageSyncNode f10981a;
                private final Set b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10981a.n(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10981a = this;
                    this.b = hashSet;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Message message, JsonObject jsonObject, Message message2) {
        if ((message2.getLstMessage() == null || message2.getLstMessage().getQuoteMsg() != null) && TextUtils.equals((String) m.b.a(message2.getLstMessage()).g(g.f10974a).g(h.f10975a).g(i.f10976a).c(com.pushsdk.a.d), message.getMsgId())) {
            JsonObject quoteMsg = message2.getLstMessage().getQuoteMsg();
            quoteMsg.add("info", jsonObject);
            message2.getLstMessage().setQuoteMsg(quoteMsg);
            message2.setLstMessage(message2.getLstMessage());
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.u).c().t(message2);
        }
    }
}
