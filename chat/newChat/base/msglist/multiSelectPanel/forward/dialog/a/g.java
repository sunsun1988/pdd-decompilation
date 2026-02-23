package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;

import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g implements e {
    private com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a c;

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public void b(View view, LstMessage lstMessage, l lVar, boolean z) {
        com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a aVar = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a(2);
        this.c = aVar;
        aVar.k((FrameLayout) view.findViewById(R.id.pdd_res_0x7f0901d6));
        this.c.o(lstMessage);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public int a() {
        return R.layout.pdd_res_0x7f0c00f4;
    }
}
