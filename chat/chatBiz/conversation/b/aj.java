package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class aj {
    private static final String b = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + "/api/social/chat/query/group/chat/offline/inform";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.aj$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends CMTCallback<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.c f10107a;

        AnonymousClass1(com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
            this.f10107a = cVar;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, JsonObject jsonObject) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(jsonObject).g(ak.f10108a).g(al.f10109a).c(false))) {
                this.f10107a.accept(jsonObject);
            } else {
                this.f10107a.accept(null);
            }
        }
    }

    public void a(JsonObject jsonObject, com.xunmeng.pinduoduo.chat.api.foundation.c<JsonObject> cVar) {
        HttpCall.get().method("post").tag(null).header(com.xunmeng.pinduoduo.aj.c.b()).url(b).params(com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject)).callback(new AnonymousClass1(cVar)).build().execute();
    }
}
