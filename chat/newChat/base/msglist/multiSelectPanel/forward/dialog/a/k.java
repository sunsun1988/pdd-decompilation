package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;

import android.view.View;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.HttpTextView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k implements e {
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public void b(View view, LstMessage lstMessage, l lVar, boolean z) {
        HttpTextView httpTextView = (HttpTextView) view.findViewById(R.id.pdd_res_0x7f0919b7);
        if (lVar != null && lVar.f12681a) {
            httpTextView.setText(ImString.getString(R.string.app_chat_multi_select_forward_one_by_one, com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.l.u(lVar.b)));
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.d(httpTextView, ImString.getString(R.string.app_chat_multi_select_forward_all_in_one, lVar.c));
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public int a() {
        return R.layout.pdd_res_0x7f0c00f6;
    }
}
