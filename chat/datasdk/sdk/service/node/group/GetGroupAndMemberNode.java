package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group;

import android.content.Context;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.GroupMember;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCallV2;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.ListGroupMembersHttpCall;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.GetGroupAndMemberNode;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class GetGroupAndMemberNode {

    /* renamed from: a  reason: collision with root package name */
    public String f10902a;
    private Context j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.GetGroupAndMemberNode$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<GetGroupInfoHttpCallV2.GroupInfoResponseV2> {
        final /* synthetic */ String c;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g d;

        AnonymousClass1(String str, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            this.c = str;
            this.d = gVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            this.d.b(str, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(GetGroupInfoHttpCallV2.GroupInfoResponseV2 groupInfoResponseV2, String str, final com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("GetGroupAndMemberNode", "response: " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(groupInfoResponseV2));
            Group o = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(GetGroupAndMemberNode.this.f10902a).d().o(str);
            final GetGroupInfoHttpCall.GroupInfoResponse f = GetGroupAndMemberNode.this.f(groupInfoResponseV2);
            if (o != null && o.getGroupExt().version >= groupInfoResponseV2.version && !GetGroupAndMemberNode.this.d(o, groupInfoResponseV2.memberCount)) {
                f.memberInfos = GetGroupAndMemberNode.this.e(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(GetGroupAndMemberNode.this.f10902a).e().a(str, o.getGroupMembers()));
                gVar.a(new GetGroupAndMemberResponse(f, false));
                return;
            }
            ListGroupMembersHttpCall.a(str, GetGroupAndMemberNode.this.f10902a, new com.xunmeng.pinduoduo.chat.api.foundation.g<List<GetGroupInfoHttpCall.GroupMemberResponse>>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.GetGroupAndMemberNode.1.1
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str2, Object obj) {
                    gVar.b(str2, obj);
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: f */
                public void a(List<GetGroupInfoHttpCall.GroupMemberResponse> list) {
                    f.memberInfos = GetGroupAndMemberNode.this.c(list);
                    gVar.a(new GetGroupAndMemberResponse(f, true));
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: f */
        public void a(final GetGroupInfoHttpCallV2.GroupInfoResponseV2 groupInfoResponseV2) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final String str = this.c;
            final com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.d;
            threadPool.ioTask(threadBiz, "GetGroupAndMemberNode#refreshGroupInfo", new Runnable(this, groupInfoResponseV2, str, gVar) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.d

                /* renamed from: a  reason: collision with root package name */
                private final GetGroupAndMemberNode.AnonymousClass1 f10906a;
                private final GetGroupInfoHttpCallV2.GroupInfoResponseV2 b;
                private final String c;
                private final com.xunmeng.pinduoduo.chat.api.foundation.g d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10906a.g(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10906a = this;
                    this.b = groupInfoResponseV2;
                    this.c = str;
                    this.d = gVar;
                }
            });
        }
    }

    public boolean d(Group group, int i) {
        int i2;
        if (group == null) {
            return true;
        }
        List<GroupMember> a2 = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.f10902a).e().a(group.getGroupId(), group.getGroupMembers());
        if (a2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(a2);
        } else {
            i2 = 0;
        }
        if (i2 != i) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("GetGroupAndMemberNode", "memberCountNotEqual local %s remote %s", Integer.valueOf(i2), Integer.valueOf(i));
        }
        return i2 != i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class GetGroupAndMemberResponse {
        public boolean needUpdateGroupMember;
        public GetGroupInfoHttpCall.GroupInfoResponse response;

        public GetGroupAndMemberResponse(GetGroupInfoHttpCall.GroupInfoResponse groupInfoResponse, boolean z) {
            this.response = groupInfoResponse;
            this.needUpdateGroupMember = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ GetGroupInfoHttpCall.GroupMemberResponse g(GroupMember groupMember) {
        GetGroupInfoHttpCall.GroupMemberResponse groupMemberResponse = new GetGroupInfoHttpCall.GroupMemberResponse();
        groupMemberResponse.uid = groupMember.getUid();
        groupMemberResponse.nickname = groupMember.getUserNick();
        groupMemberResponse.pinYinNickName = com.xunmeng.pinduoduo.chat.api.foundation.f.g(groupMember.getGroupExt().userNickPinyin, GetGroupInfoHttpCall.GroupPinyinResponse.class);
        groupMemberResponse.name = groupMember.getRemarkName();
        groupMemberResponse.pinYinName = com.xunmeng.pinduoduo.chat.api.foundation.f.g(groupMember.getPingYin(), GetGroupInfoHttpCall.GroupPinyinResponse.class);
        groupMemberResponse.avatar = groupMember.getAvatar();
        groupMemberResponse.roleType = com.xunmeng.pinduoduo.basekit.commonutil.b.a(groupMember.getGroupRole());
        return groupMemberResponse;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(GetGroupInfoHttpCall.GroupMemberResponse groupMemberResponse) {
        return !com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.pushsdk.a.d + groupMemberResponse.roleType);
    }

    public void b(String str, com.xunmeng.pinduoduo.chat.api.foundation.g<GetGroupAndMemberResponse> gVar) {
        GetGroupInfoHttpCallV2.a(str, this.f10902a, new AnonymousClass1(str, gVar));
    }

    public List<GetGroupInfoHttpCall.GroupMemberResponse> c(List<GetGroupInfoHttpCall.GroupMemberResponse> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m.b.i(list).o(a.f10903a).k());
        arrayList.addAll(m.b.i(list).o(b.f10904a).k());
        return arrayList;
    }

    public GetGroupInfoHttpCall.GroupInfoResponse f(GetGroupInfoHttpCallV2.GroupInfoResponseV2 groupInfoResponseV2) {
        GetGroupInfoHttpCall.GroupInfoResponse groupInfoResponse = new GetGroupInfoHttpCall.GroupInfoResponse();
        groupInfoResponse.groupName = groupInfoResponseV2.groupName;
        groupInfoResponse.groupId = groupInfoResponseV2.groupId;
        groupInfoResponse.avatar = groupInfoResponseV2.avatar;
        groupInfoResponse.version = groupInfoResponseV2.version;
        groupInfoResponse.groupPinYinName = groupInfoResponseV2.groupPinYinName;
        groupInfoResponse.grayType = groupInfoResponseV2.grayType;
        groupInfoResponse.extraInfo = groupInfoResponseV2.extraInfo;
        groupInfoResponse.permissions = groupInfoResponseV2.permissions;
        groupInfoResponse.bizExtraInfo = groupInfoResponseV2.bizExtraInfo;
        return groupInfoResponse;
    }

    public GetGroupAndMemberNode(Context context, String str) {
        this.j = context;
        this.f10902a = str;
    }

    public List<GetGroupInfoHttpCall.GroupMemberResponse> e(List<GroupMember> list) {
        return m.b.i(list).n(c.f10905a).k();
    }
}
