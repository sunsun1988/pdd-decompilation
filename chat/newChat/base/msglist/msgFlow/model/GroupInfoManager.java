package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.GroupMember;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.GroupInfoManager;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GroupInfoManager {

    /* renamed from: a  reason: collision with root package name */
    public Map<String, MemberUserInfo> f12591a;
    private Map<String, Map<String, MemberUserInfo>> k;
    private Map<String, Group> l;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.GroupInfoManager$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<List<UserInfo>> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(UserInfo userInfo) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(GroupInfoManager.this.f12591a, userInfo.getUid(), new MemberUserInfo(userInfo.getUid(), userInfo.getAvatar(), userInfo.getRemarkName(), userInfo.getNickname(), userInfo.isFriend()));
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.b.a.a().d(Event.obtain("service_msg_flow_notify_dataset_changed", null));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean f(UserInfo userInfo) {
            if (TextUtils.isEmpty(userInfo.getRemarkName()) && TextUtils.isEmpty(userInfo.getNickname())) {
                return false;
            }
            return true;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: d */
        public void a(List<UserInfo> list) {
            m.b.i(list).o(f.f12607a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.g

                /* renamed from: a  reason: collision with root package name */
                private final GroupInfoManager.AnonymousClass1 f12608a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12608a.e((UserInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12608a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class MemberUserInfo {
        public String avatar;
        public boolean isFriend;
        public String nickName;
        public String remarkName;
        public String uid;

        public String getDisplayName() {
            if (!TextUtils.isEmpty(this.remarkName)) {
                return this.remarkName;
            }
            return this.nickName;
        }

        public MemberUserInfo(String str, String str2, String str3, String str4, boolean z) {
            this.uid = str;
            this.avatar = str2;
            this.remarkName = str3;
            this.nickName = str4;
            this.isFriend = z;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final GroupInfoManager f12592a = new GroupInfoManager(null);
    }

    private void m(final String str, final String str2, final String str3) {
        if (this.l.containsKey(str2)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "GroupInfoManager#getNotInGroupInfoFromRemoteBiz", new Runnable(this, str2, str3, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.a

                /* renamed from: a  reason: collision with root package name */
                private final GroupInfoManager f12593a;
                private final String b;
                private final String c;
                private final String d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12593a.j(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12593a = this;
                    this.b = str2;
                    this.c = str3;
                    this.d = str;
                }
            });
        }
    }

    private void n(final String str, final Group group) {
        if (group != null && group.getGroupMembers() != null) {
            m.b.i((List) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(str)).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.b

                /* renamed from: a  reason: collision with root package name */
                private final String f12603a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa userService;
                    userService = ((ISDKOpenPoint) obj).getUserService(this.f12603a);
                    return userService;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12603a = str;
                }
            }).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(group) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.c

                /* renamed from: a  reason: collision with root package name */
                private final Group f12604a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    List b;
                    b = ((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa) obj).b(this.f12604a.getGroupMembers());
                    return b;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12604a = group;
                }
            }).c(new ArrayList())).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.d

                /* renamed from: a  reason: collision with root package name */
                private final GroupInfoManager f12605a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12605a.g((UserInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12605a = this;
                }
            });
        }
    }

    public MemberUserInfo c(String str, String str2, String str3) {
        Map map;
        if (this.f12591a.containsKey(str3)) {
            return (MemberUserInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f12591a, str3);
        }
        if (this.k.containsKey(str2) && (map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(this.k, str2)) != null && map.containsKey(str3)) {
            return (MemberUserInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str3);
        }
        m(str, str2, str3);
        return null;
    }

    public void e(String str, Group group) {
        if (group != null && group.getGroupMembers() != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.l, group.getGroupId(), group);
            List<GroupMember> k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.d(str).k(group.getGroupId(), group.getGroupMembers());
            final HashMap hashMap = new HashMap();
            m.b.i(k).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.e

                /* renamed from: a  reason: collision with root package name */
                private final Map f12606a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.f12606a, r2.getUid(), new GroupInfoManager.MemberUserInfo(r2.getUid(), r2.getAvatar(), r2.getRemarkName(), ((GroupMember) obj).getUserNick(), false));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12606a = hashMap;
                }
            });
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.k, group.getGroupId(), hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa userService;
        List<String> groupMembers = ((Group) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, str)).getGroupMembers();
        if (groupMembers != null && !groupMembers.contains(str2) && (userService = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(str3).getUserService(str3)) != null) {
            userService.c(Arrays.asList(str2), new AnonymousClass1());
        }
    }

    private GroupInfoManager() {
        this.k = new ConcurrentHashMap();
        this.l = new ConcurrentHashMap();
        this.f12591a = new ConcurrentHashMap();
    }

    public void d(String str, String str2) {
        Group o = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(str).o(str2);
        if (o != null) {
            n(str, o);
            o(str, o);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(UserInfo userInfo) {
        if (!TextUtils.isEmpty(userInfo.getRemarkName()) || !TextUtils.isEmpty(userInfo.getNickname())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f12591a, userInfo.getUid(), new MemberUserInfo(userInfo.getUid(), userInfo.getAvatar(), userInfo.getRemarkName(), userInfo.getNickname(), userInfo.isFriend()));
        }
    }

    /* synthetic */ GroupInfoManager(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static GroupInfoManager b() {
        return a.f12592a;
    }

    private void o(String str, Group group) {
        e(str, group);
    }
}
