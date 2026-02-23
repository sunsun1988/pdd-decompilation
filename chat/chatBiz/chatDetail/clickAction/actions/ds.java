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
public class ds extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        JsonObject params = getParams();
        if (params != null) {
            String asString = params.get("phone_num").getAsString();
            String asString2 = params.get("message").getAsString();
            if (!TextUtils.isEmpty(asString) && !TextUtils.isEmpty(asString2)) {
                final Intent intent = new Intent("android.intent.action.SENDTO", com.xunmeng.pinduoduo.aop_defensor.r.a("smsto:" + asString));
                intent.putExtra("sms_body", asString2);
                try {
                    m.b.a(aVar).g(dt.f9966a).g(du.f9967a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(intent) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.dv

                        /* renamed from: a  reason: collision with root package name */
                        private final Intent f9968a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            com.xunmeng.pinduoduo.sa.aop.b.a((FragmentActivity) obj, this.f9968a, "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.SendPhoneTextMessageClickAction#lambda$execute$0$SendPhoneTextMessageClickAction");
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9968a = intent;
                        }
                    });
                } catch (Exception e) {
                    PLog.logE("SendPhoneTextMessageClickAction", "execute " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                }
            }
        }
    }
}
