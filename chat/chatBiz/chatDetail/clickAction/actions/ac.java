package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ac extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        JsonObject params = getParams();
        if (params != null) {
            String asString = params.get("phone_num").getAsString();
            if (TextUtils.isEmpty(asString)) {
                return;
            }
            final Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(com.xunmeng.pinduoduo.aop_defensor.r.a("tel:" + asString));
            try {
                m.b.a(aVar).g(ad.f9902a).g(ae.f9903a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(intent) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.af

                    /* renamed from: a  reason: collision with root package name */
                    private final Intent f9904a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        com.xunmeng.pinduoduo.sa.aop.b.a((FragmentActivity) obj, this.f9904a, "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.CallPhoneNumberClickAction#lambda$execute$0$CallPhoneNumberClickAction");
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9904a = intent;
                    }
                });
            } catch (Exception e) {
                PLog.logE("CallPhoneNumberClickAction", "execute " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }
}
