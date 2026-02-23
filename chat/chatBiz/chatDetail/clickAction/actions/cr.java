package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class cr extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        j(bVar, 3);
        return true;
    }

    private void j(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, int i) {
        JsonObject params = getParams();
        if (params == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072V9", "0");
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.b.a aVar2 = new com.xunmeng.pinduoduo.chat.chatBiz.b.a(aVar.e(), R.style.pdd_res_0x7f110223);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.chatBiz.profile.UpdateContentDialog");
        aVar2.h(params).g(i).show();
    }
}
