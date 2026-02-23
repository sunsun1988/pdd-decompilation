package com.xunmeng.pinduoduo.chat.service.live;

import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.service.live.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends NetworkWrap.c<MallLiveInfo> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Class cls, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            super(cls);
            this.e = gVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        /* renamed from: f */
        public void a(NetworkWrap.b bVar, final List<MallLiveInfo> list) {
            if (list == null) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.e, d.f12849a);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732F\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.e, new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.service.live.e

                /* renamed from: a  reason: collision with root package name */
                private final List f12850a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.g) obj).a(this.f12850a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12850a = list;
                }
            });
        }
    }

    public static void a(List<String> list, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.g<List<MallLiveInfo>> gVar) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            com.google.gson.g gVar2 = new com.google.gson.g();
            m.b.i(list).m(c.a(gVar2));
            JsonObject jsonObject = new JsonObject();
            if (!z) {
                jsonObject.add("id_list", gVar2);
            } else {
                jsonObject.add("user_list", gVar2);
            }
            jsonObject.addProperty("page_sn", (Number) 10051L);
            NetworkWrap.c("/api/rainbow/mall/tag_info_list", jsonObject, new AnonymousClass1(MallLiveInfo.class, gVar));
            return;
        }
        PLog.logI("LiveInfoRequest", "ids is null or size == 0, fromDaren: " + z, "0");
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(gVar, b.f12848a);
    }
}
