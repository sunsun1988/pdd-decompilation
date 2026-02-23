package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog;

import android.content.Context;
import com.xunmeng.pinduoduo.chat.api.service.IChatForwardService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatForwardServiceImpl implements IChatForwardService {
    @Override // com.xunmeng.pinduoduo.chat.api.service.IChatForwardService
    public void showForwardDialog(Context context, JSONObject jSONObject, IChatForwardService.a aVar) {
        a aVar2 = new a(context, jSONObject, aVar);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.ChatForwardDialog");
        aVar2.show();
    }
}
