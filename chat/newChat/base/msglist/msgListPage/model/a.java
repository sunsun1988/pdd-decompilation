package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.d;
import com.xunmeng.pinduoduo.chat.foundation.network.HttpResponse;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.bean.UpdateChatInfoResponse;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public final String f12651a = "MsgListPageModel";
    private String c;

    private String d() {
        return b.a(NewBaseApplication.getContext()) + "/api/rainbow/conv/update_chat_info";
    }

    public a(String str) {
        this.c = str;
    }

    public void b(String str, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<UpdateChatInfoResponse> aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chat_type_id", Integer.valueOf(c.e(this.c).getChatTypeId(this.c)));
        jsonObject.addProperty("target_uid", str);
        HttpCall.get().header(com.xunmeng.pinduoduo.aj.c.b()).url(d()).method("POST").params(jsonObject.toString()).callback(new com.xunmeng.pinduoduo.chat.foundation.network.a<HttpResponse<UpdateChatInfoResponse>>(aVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, HttpResponse<UpdateChatInfoResponse> httpResponse) {
                if (httpResponse != null && httpResponse.success) {
                    aVar.e(httpResponse.result);
                } else {
                    aVar.d("null error", httpResponse);
                }
            }
        }).build().execute();
    }
}
