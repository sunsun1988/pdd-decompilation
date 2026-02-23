package com.xunmeng.pinduoduo.chat.datasdk.sdk.service;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.GroupMember;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.GroupMemberServiceImpl;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class GroupMemberServiceImpl extends u {
    private Context B;
    private String C;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.b D;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search.a E;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class FTSData {
        public String groupId;
        public String remarkName;
        public List<String> remarkPinYinList;
        public String uid;
        public String userNick;
        public List<String> userNickPinYinList;

        public FTSData() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class SearchResult {
        public Conversation conversation;
        public List<Pair<Integer, Integer>> matchPosition = new ArrayList();
        public String name;
        public String uid;
    }

    private List<GroupMember> F(List<String> list, final List<GroupMember> list2) {
        if (list != null && list2 != null) {
            final ArrayList arrayList = new ArrayList();
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(list2, arrayList) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.c

                /* renamed from: a  reason: collision with root package name */
                private final List f10870a;
                private final List b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    m.b.i(this.f10870a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((String) obj, this.b) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.h

                        /* renamed from: a  reason: collision with root package name */
                        private final String f10875a;
                        private final List b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj2) {
                            GroupMemberServiceImpl.A(this.f10875a, this.b, (GroupMember) obj2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10875a = r1;
                            this.b = r2;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10870a = list2;
                    this.b = arrayList;
                }
            });
            return arrayList;
        }
        return list2;
    }

    private void G(List<String> list, List<GroupMember> list2) {
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
            this.D.h(list);
            I(list2);
        }
    }

    private void H(String str, List<GroupMember> list) {
        if (list == null) {
            return;
        }
        this.D.g(str);
        I(list);
    }

    private List<FTSData> J(List<GroupMember> list) {
        final ArrayList arrayList = new ArrayList();
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, arrayList) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.l

            /* renamed from: a  reason: collision with root package name */
            private final GroupMemberServiceImpl f10886a;
            private final List b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10886a.t(this.b, (GroupMember) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10886a = this;
                this.b = arrayList;
            }
        });
        return arrayList;
    }

    private List<List<String>> K(List<GetGroupInfoHttpCall.GroupPinyinResponse> list) {
        List<String> list2;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            m.b.i(list).o(m.f10887a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(arrayList2) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.n

                /* renamed from: a  reason: collision with root package name */
                private final List f10888a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10888a.add((String) com.xunmeng.pinduoduo.aop_defensor.l.y(((GetGroupInfoHttpCall.GroupPinyinResponse) obj).pinyin, 0));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10888a = arrayList2;
                }
            });
            arrayList.add(arrayList2);
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.y(list, i) != null && (list2 = ((GetGroupInfoHttpCall.GroupPinyinResponse) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).pinyin) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > 1) {
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    arrayList3.set(i, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 1));
                    arrayList.add(arrayList3);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    private String M(List<String> list) {
        final ArrayList arrayList = new ArrayList();
        m.b.i(list).o(o.f11002a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(arrayList) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.p

            /* renamed from: a  reason: collision with root package name */
            private final List f11003a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                GroupMemberServiceImpl.p(this.f11003a, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11003a = arrayList;
            }
        });
        return N(arrayList, ';');
    }

    private String N(List<String> list, final char c) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            final StringBuilder sb = new StringBuilder();
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(sb, c) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.e

                /* renamed from: a  reason: collision with root package name */
                private final StringBuilder f10872a;
                private final char b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    GroupMemberServiceImpl.o(this.f10872a, this.b, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10872a = sb;
                    this.b = c;
                }
            });
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean s(GetGroupInfoHttpCall.GroupPinyinResponse groupPinyinResponse) {
        if (groupPinyinResponse.pinyin != null && com.xunmeng.pinduoduo.aop_defensor.l.u(groupPinyinResponse.pinyin) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.u
    public List<GroupMember> a(String str, List<String> list) {
        List<GroupMember> d = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.f.d(this.D.e(str, list));
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_group_adjust_order_6070", true)) {
            return F(list, d);
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.C + "_groupMember_";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.u
    public void l(String str, List<GroupMember> list) {
        this.D.c(str);
        this.D.a(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.f.c(list));
        H(str, list);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.u
    public void m(final List<UserInfo> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            List<String> k = m.b.i(list).n(i.f10883a).k();
            List<GroupMember> d = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.f.d(this.D.d(k));
            m.b.i(d).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.j

                /* renamed from: a  reason: collision with root package name */
                private final List f10884a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    m.b.i(this.f10884a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((GroupMember) obj) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.f

                        /* renamed from: a  reason: collision with root package name */
                        private final GroupMember f10873a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj2) {
                            GroupMemberServiceImpl.w(this.f10873a, (UserInfo) obj2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10873a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10884a = list;
                }
            });
            this.D.b(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.f.c(d));
            G(k, d);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.u
    public void n(String str, com.xunmeng.pinduoduo.chat.api.foundation.c<List<SearchResult>> cVar) {
        this.E.a(str, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(List list, FTSData fTSData) {
        if (TextUtils.equals(fTSData.userNick, fTSData.remarkName)) {
            list.add(new GroupMemberFTSPO().setGroupId(fTSData.groupId).setUid(fTSData.uid).setUserNick(L(fTSData.userNick)).setUserNickPinyin(M(fTSData.userNickPinYinList)));
        } else {
            list.add(new GroupMemberFTSPO().setGroupId(fTSData.groupId).setUid(fTSData.uid).setRemarkName(L(fTSData.remarkName)).setRemarkNamePinyin(M(fTSData.remarkPinYinList)).setUserNick(L(fTSData.userNick)).setUserNickPinyin(M(fTSData.userNickPinYinList)));
        }
    }

    public GroupMemberServiceImpl(Context context, String str) {
        this.B = context;
        this.C = str;
        this.D = new com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.b(context, str);
        this.E = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void A(String str, List list, GroupMember groupMember) {
        if (TextUtils.equals(str, groupMember.getUid())) {
            list.add(groupMember);
        }
    }

    private void I(List<GroupMember> list) {
        List<FTSData> J = J(list);
        final ArrayList arrayList = new ArrayList();
        m.b.i(J).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, arrayList) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.k

            /* renamed from: a  reason: collision with root package name */
            private final GroupMemberServiceImpl f10885a;
            private final List b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10885a.u(this.b, (GroupMemberServiceImpl.FTSData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10885a = this;
                this.b = arrayList;
            }
        });
        this.D.f(arrayList);
    }

    private String L(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            if (!com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search.c.e(str.charAt(i2)) && (i = i2 + 2) <= com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                arrayList.add(com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, i));
                i2++;
            } else {
                arrayList.add(com.pushsdk.a.d + str.charAt(i2));
            }
            i2++;
        }
        return N(arrayList, ';');
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(StringBuilder sb, char c, String str) {
        sb.append(str);
        sb.append(c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p(List list, String str) {
        int i;
        if (!com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search.c.a(str)) {
            int i2 = 0;
            while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                if (!com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search.c.e(str.charAt(i2)) && (i = i2 + 2) <= com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                    list.add(com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, i));
                    i2++;
                } else {
                    list.add(com.pushsdk.a.d + str.charAt(i2));
                }
                i2++;
            }
            return;
        }
        list.add(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean q(String str) {
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w(GroupMember groupMember, UserInfo userInfo) {
        if (TextUtils.equals(groupMember.getUid(), userInfo.getUid())) {
            groupMember.setUserNick(userInfo.getNickname());
            groupMember.getGroupExt().userNickPinyin = userInfo.getNickNamePinyin();
            groupMember.setRemarkName(userInfo.getRemarkName());
            groupMember.setPingYin(userInfo.getPinyin());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void y(GroupMember groupMember, UserInfo userInfo) {
        if (TextUtils.equals(groupMember.getUid(), userInfo.getUid())) {
            groupMember.setRemarkName(userInfo.getDisplayName());
            groupMember.setAvatar(userInfo.getAvatar());
            groupMember.setUserNick(userInfo.getNickname());
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.u
    public List<GroupMember> k(String str, List<String> list) {
        final List<UserInfo> a2;
        List<GroupMember> a3 = a(str, list);
        aa userService = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.C).f().getUserService(this.C);
        if (userService != null && (a2 = userService.a(list)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(a2) > 0) {
            m.b.i(a3).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(a2) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.d

                /* renamed from: a  reason: collision with root package name */
                private final List f10871a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    m.b.i(this.f10871a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((GroupMember) obj) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.g

                        /* renamed from: a  reason: collision with root package name */
                        private final GroupMember f10874a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj2) {
                            GroupMemberServiceImpl.y(this.f10874a, (UserInfo) obj2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10874a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10871a = a2;
                }
            });
        }
        return a3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(List list, GroupMember groupMember) {
        String str;
        List<String> arrayList;
        List<String> arrayList2;
        if (groupMember.getGroupExt() != null) {
            str = groupMember.getGroupExt().userNickPinyin;
        } else {
            str = com.pushsdk.a.d;
        }
        List<GetGroupInfoHttpCall.GroupPinyinResponse> g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(str, GetGroupInfoHttpCall.GroupPinyinResponse.class);
        List<GetGroupInfoHttpCall.GroupPinyinResponse> g2 = com.xunmeng.pinduoduo.chat.api.foundation.f.g(groupMember.getPingYin(), GetGroupInfoHttpCall.GroupPinyinResponse.class);
        List<List<String>> K = K(g);
        List<List<String>> K2 = K(g2);
        int max = Math.max(com.xunmeng.pinduoduo.aop_defensor.l.u(K), com.xunmeng.pinduoduo.aop_defensor.l.u(K2));
        for (int i = 0; i < max; i++) {
            FTSData fTSData = new FTSData();
            fTSData.groupId = groupMember.getGroupId();
            fTSData.uid = groupMember.getUid();
            fTSData.userNick = groupMember.getUserNick();
            fTSData.remarkName = groupMember.getRemarkName();
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(K)) {
                arrayList = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(K, i);
            } else {
                arrayList = new ArrayList<>();
            }
            fTSData.userNickPinYinList = arrayList;
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(K2)) {
                arrayList2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(K2, i);
            } else {
                arrayList2 = new ArrayList<>();
            }
            fTSData.remarkPinYinList = arrayList2;
            list.add(fTSData);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "MsgSDK";
    }
}
