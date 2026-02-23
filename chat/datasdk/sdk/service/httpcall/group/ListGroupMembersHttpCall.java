package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.ListGroupMembersHttpCall;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ListGroupMembersHttpCall {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.ListGroupMembersHttpCall$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.sync.b.d<List<GetGroupInfoHttpCall.GroupMemberResponse>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f10878a;
        final /* synthetic */ g b;

        AnonymousClass1(List list, g gVar) {
            this.f10878a = list;
            this.b = gVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean g(Set set, GetGroupInfoHttpCall.GroupMemberResponse groupMemberResponse) {
            if (set.contains(groupMemberResponse.uid)) {
                return false;
            }
            set.add(groupMemberResponse.uid);
            return true;
        }

        @Override // com.xunmeng.pinduoduo.chat.sync.b.d
        /* renamed from: c */
        public void f(List<GetGroupInfoHttpCall.GroupMemberResponse> list) {
            if (list != null && l.u(list) > 0) {
                this.f10878a.addAll(list);
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.sync.b.d
        public void d() {
            final HashSet hashSet = new HashSet();
            this.b.a(m.b.i(this.f10878a).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(hashSet) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.e

                /* renamed from: a  reason: collision with root package name */
                private final Set f10882a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return ListGroupMembersHttpCall.AnonymousClass1.g(this.f10882a, (GetGroupInfoHttpCall.GroupMemberResponse) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10882a = hashSet;
                }
            }).k());
        }

        @Override // com.xunmeng.pinduoduo.chat.sync.b.d
        public void e(String str, Object obj) {
            this.b.b(str, obj);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class GroupMembersResponse {
        public boolean hasMore;
        public List<GetGroupInfoHttpCall.GroupMemberResponse> members;
        public String pageToken;
        public int version;
    }

    public static void a(String str, String str2, g<List<GetGroupInfoHttpCall.GroupMemberResponse>> gVar) {
        b(str, str2, null, new AnonymousClass1(new ArrayList(), gVar));
    }

    public static void b(final String str, final String str2, String str3, final com.xunmeng.pinduoduo.chat.sync.b.d<List<GetGroupInfoHttpCall.GroupMemberResponse>> dVar) {
        c(str, str2, str3, new g<GroupMembersResponse>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.ListGroupMembersHttpCall.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str4, Object obj) {
                com.xunmeng.pinduoduo.chat.sync.b.d.this.e(str4, obj);
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: f */
            public void a(GroupMembersResponse groupMembersResponse) {
                if (groupMembersResponse != null) {
                    com.xunmeng.pinduoduo.chat.sync.b.d.this.f(groupMembersResponse.members);
                    if (groupMembersResponse.hasMore) {
                        ListGroupMembersHttpCall.b(str, str2, groupMembersResponse.pageToken, com.xunmeng.pinduoduo.chat.sync.b.d.this);
                        return;
                    } else {
                        com.xunmeng.pinduoduo.chat.sync.b.d.this.d();
                        return;
                    }
                }
                com.xunmeng.pinduoduo.chat.sync.b.d.this.e("response null", null);
            }
        });
    }

    public static void c(String str, String str2, String str3, final g<GroupMembersResponse> gVar) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chatTypeId", Integer.valueOf(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str2).f().getChatTypeId(str2)));
        jsonObject.addProperty(GroupMemberFTSPO.GROUP_ID, str);
        jsonObject.addProperty("pageSize", (Number) 500);
        jsonObject.addProperty("pageToken", str3);
        NetworkWrapV2.c("/api/prairie/supply/group/scan_group_members", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), f.a(), new NetworkWrapV2.a<GroupMembersResponse>(GroupMembersResponse.class) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.ListGroupMembersHttpCall.3
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
            /* renamed from: f */
            public void a(NetworkWrapV2.b bVar, GroupMembersResponse groupMembersResponse) {
                if (bVar != null) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.e.b(bVar.f8959a, bVar.b);
                    g gVar2 = gVar;
                    gVar2.b(com.pushsdk.a.d + bVar.f8959a, bVar.b);
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ListGroupMembersHttpCall", "ListGroupMembersHttpCall " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bVar));
                    return;
                }
                gVar.a(groupMembersResponse);
            }
        });
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.c("ListGroupMembersHttpCall", "url: /api/prairie/supply/group/scan_group_members params " + jsonObject.toString());
    }
}
