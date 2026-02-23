package com.xunmeng.pinduoduo.notificationbox.e;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.l;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.notificationbox.e.g;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.notificationbox.e.g$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends NetworkWrapV2.a<JsonObject> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.c e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Class cls, com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
            super(cls);
            this.e = cVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
        /* renamed from: g */
        public void a(NetworkWrapV2.b bVar, JsonObject jsonObject) {
            String j = l.j(jsonObject, "m2");
            if (!TextUtils.isEmpty(j)) {
                String j2 = l.j((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(j, JsonObject.class), "template");
                if (!TextUtils.isEmpty(j2)) {
                    final a aVar = new a();
                    aVar.f18463a = j2;
                    aVar.b = l.g(jsonObject, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                    m.b(this.e, new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar) { // from class: com.xunmeng.pinduoduo.notificationbox.e.h

                        /* renamed from: a  reason: collision with root package name */
                        private final g.a f18464a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(this.f18464a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18464a = aVar;
                        }
                    });
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f18463a;
        public JsonObject b;
    }

    public void a(String str, com.xunmeng.pinduoduo.chat.api.foundation.c<a> cVar) {
        NetworkWrapV2.b("/api/fission/functions/app-chat/lego-flavor", str, new AnonymousClass1(JsonObject.class, cVar));
    }
}
