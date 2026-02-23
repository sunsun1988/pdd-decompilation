package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class z extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        try {
            com.google.gson.g asJsonArray = getParams().getAsJsonArray("action_list");
            if (asJsonArray != null && asJsonArray.f() > 0) {
                int f = asJsonArray.f();
                for (int i = 0; i < f; i++) {
                    aVar.d((ClickAction) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonArray.g(i), ClickAction.class), message);
                }
            }
        } catch (Exception e) {
            PLog.logE("BatchActionClickAction", "execute " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }
}
