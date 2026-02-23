package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.GroupMember;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.InputPanelAtControl;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class InputPanelAtControl {
    private List<AtMemberInfo> o = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(int[] iArr, String str, StringBuilder sb, GroupMember groupMember) {
        if (l.b(iArr, 0) < 20 && TextUtils.equals(str, groupMember.getUid())) {
            iArr[0] = l.b(iArr, 0) + 1;
            sb.append("@");
            sb.append(groupMember.getUserNick());
            sb.append(" ");
            a(groupMember.getUserNick(), str);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class AtMemberInfo {
        public String nickName;
        public String uid;

        public AtMemberInfo(String str, String str2) {
            this.nickName = str;
            this.uid = str2;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class TextAndSelection {
        public int selection;
        public String text;

        public TextAndSelection(String str, int i) {
            this.text = str;
            this.selection = i;
        }
    }

    public static com.google.gson.g f(List<AtMemberInfo> list) {
        final com.google.gson.g gVar = new com.google.gson.g();
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(gVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.e

            /* renamed from: a  reason: collision with root package name */
            private final com.google.gson.g f12285a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                InputPanelAtControl.h(this.f12285a, (InputPanelAtControl.AtMemberInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12285a = gVar;
            }
        });
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(com.google.gson.g gVar, AtMemberInfo atMemberInfo) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("user_type", (Number) 1);
        jsonObject.addProperty(GroupMemberFTSPO.UID, atMemberInfo.uid);
        gVar.d(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(Set set, List list, AtMemberInfo atMemberInfo) {
        if (!set.contains(atMemberInfo.uid)) {
            set.add(atMemberInfo.uid);
            list.add(atMemberInfo);
        }
    }

    public void a(String str, String str2) {
        this.o.add(new AtMemberInfo(str, str2));
    }

    public List<AtMemberInfo> b() {
        final HashSet hashSet = new HashSet();
        final ArrayList arrayList = new ArrayList();
        m.b.i(this.o).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashSet, arrayList) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.a

            /* renamed from: a  reason: collision with root package name */
            private final Set f12281a;
            private final List b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                InputPanelAtControl.n(this.f12281a, this.b, (InputPanelAtControl.AtMemberInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12281a = hashSet;
                this.b = arrayList;
            }
        });
        return arrayList;
    }

    public void g() {
        this.o.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(MsgPageProps msgPageProps, List list, com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
        Group o = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(msgPageProps.identifier).o(msgPageProps.uid);
        if (o != null) {
            final List<GroupMember> a2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.d(msgPageProps.identifier).a(msgPageProps.uid, o.getGroupMembers());
            final StringBuilder sb = new StringBuilder();
            final int[] iArr = new int[1];
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, a2, iArr, sb) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.f

                /* renamed from: a  reason: collision with root package name */
                private final InputPanelAtControl f12286a;
                private final List b;
                private final int[] c;
                private final StringBuilder d;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12286a.j(this.b, this.c, this.d, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12286a = this;
                    this.b = a2;
                    this.c = iArr;
                    this.d = sb;
                }
            });
            cVar.accept(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(String str, GroupMember groupMember) {
        if (str.contains("@" + groupMember.getUserNick() + " ")) {
            a(groupMember.getUserNick(), groupMember.getUid());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean m(MsgPageProps msgPageProps, GroupMember groupMember) {
        return !TextUtils.equals(groupMember.getUid(), msgPageProps.selfUserId);
    }

    public String c(final String str, final MsgPageProps msgPageProps, boolean z) {
        Group o;
        List k;
        if (!TextUtils.isEmpty(str) && z && str.contains("@") && (o = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(msgPageProps.identifier).o(msgPageProps.uid)) != null && (k = m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.d(msgPageProps.identifier).a(msgPageProps.uid, o.getGroupMembers())).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(msgPageProps) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.b

            /* renamed from: a  reason: collision with root package name */
            private final MsgPageProps f12282a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return InputPanelAtControl.m(this.f12282a, (GroupMember) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12282a = msgPageProps;
            }
        }).k()) != null && l.u(k) > 0) {
            m.b.i(k).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.c

                /* renamed from: a  reason: collision with root package name */
                private final InputPanelAtControl f12283a;
                private final String b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12283a.l(this.b, (GroupMember) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12283a = this;
                    this.b = str;
                }
            });
            for (int i = 0; i < l.u(k); i++) {
                if (str.endsWith("@" + ((GroupMember) l.y(k, i)).getUserNick())) {
                    a(((GroupMember) l.y(k, i)).getUserNick(), ((GroupMember) l.y(k, i)).getUid());
                    return str + " ";
                }
            }
        }
        return str;
    }

    public void d(final MsgPageProps msgPageProps, final List<String> list, final com.xunmeng.pinduoduo.chat.api.foundation.c<String> cVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InputPanelAtControl#appendAtMemberByscidList", new Runnable(this, msgPageProps, list, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.d

            /* renamed from: a  reason: collision with root package name */
            private final InputPanelAtControl f12284a;
            private final MsgPageProps b;
            private final List c;
            private final com.xunmeng.pinduoduo.chat.api.foundation.c d;

            @Override // java.lang.Runnable
            public void run() {
                this.f12284a.i(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12284a = this;
                this.b = msgPageProps;
                this.c = list;
                this.d = cVar;
            }
        });
    }

    public TextAndSelection e(String str, int i) {
        if (!TextUtils.isEmpty(str) && i > 0 && i <= l.m(str)) {
            String b = i.b(str, 0, i);
            String a2 = i.a(str, i);
            Iterator V = l.V(this.o);
            while (V.hasNext()) {
                String str2 = "@" + ((AtMemberInfo) V.next()).nickName + " ";
                if (b.endsWith(str2)) {
                    int o = l.o(b, str2);
                    V.remove();
                    return new TextAndSelection(i.b(b, 0, o) + a2, i - l.m(str2));
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(List list, final int[] iArr, final StringBuilder sb, final String str) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, iArr, str, sb) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.g

            /* renamed from: a  reason: collision with root package name */
            private final InputPanelAtControl f12287a;
            private final int[] b;
            private final String c;
            private final StringBuilder d;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12287a.k(this.b, this.c, this.d, (GroupMember) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12287a = this;
                this.b = iArr;
                this.c = str;
                this.d = sb;
            }
        });
    }
}
