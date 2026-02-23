package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static final String c = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + "/api/zaire_biz/chat/banner/get_data";

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.chat.api.foundation.c<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<String>> f10117a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.f$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends CMTCallback<JsonObject> {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, JsonObject jsonObject) {
            try {
                JsonObject jsonObject2 = (JsonObject) m.a.a(jsonObject).g(g.f10119a).g(h.f10120a).b();
                if (jsonObject2 != null) {
                    if (!TextUtils.isEmpty((String) m.a.a(jsonObject2).g(i.f10121a).g(j.f10122a).g(k.f10123a).g(l.f10124a).b()) && jsonObject2.get(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA) != null) {
                        f.this.f10117a.accept(new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<>(18, jsonObject2.toString()));
                    } else {
                        f.this.f10117a.accept(null);
                    }
                } else {
                    f.this.f10117a.accept(null);
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("HeadBannerModel", "load head banner error: ", e);
            }
        }
    }

    public void b() {
        HttpCall.get().method("post").tag(null).header(com.xunmeng.pinduoduo.aj.c.b()).url(c).callback(new AnonymousClass1()).build().execute();
    }

    public f(com.xunmeng.pinduoduo.chat.api.foundation.c<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<String>> cVar) {
        this.f10117a = cVar;
    }
}
