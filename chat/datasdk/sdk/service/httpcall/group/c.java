package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static void a(String str, List<String> list, String str2, final g<Boolean> gVar) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chatTypeId", Integer.valueOf(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str2).f().getChatTypeId(str2)));
        jsonObject.addProperty(GroupMemberFTSPO.GROUP_ID, str);
        final com.google.gson.g gVar2 = new com.google.gson.g();
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(gVar2) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.d

            /* renamed from: a  reason: collision with root package name */
            private final com.google.gson.g f10881a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                c.b(this.f10881a, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10881a = gVar2;
            }
        });
        jsonObject.add("members", gVar2);
        NetworkWrapV2.c("/api/prairie/supply/group/invite_join_group", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), f.a(), new NetworkWrapV2.a<Boolean>(Boolean.class) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.c.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
            /* renamed from: f */
            public void a(NetworkWrapV2.b bVar, Boolean bool) {
                if (bVar != null) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.e.b(bVar.f8959a, bVar.b);
                    g gVar3 = gVar;
                    gVar3.b(com.pushsdk.a.d + bVar.f8959a, bVar.b);
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("InviteJoinGroupHttpCall", "InviteJoinGroupHttpCall " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bVar));
                    return;
                }
                gVar.a(true);
            }
        });
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.c("InviteJoinGroupHttpCall", "url: /api/prairie/supply/group/invite_join_group params " + jsonObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(com.google.gson.g gVar, String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(GroupMemberFTSPO.UID, str);
        jsonObject.addProperty("userType", (Number) 1);
        gVar.d(jsonObject);
    }
}
