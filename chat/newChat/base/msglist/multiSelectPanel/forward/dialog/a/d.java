package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.goods.ChatGoodsInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d implements e {
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public void b(View view, LstMessage lstMessage, l lVar, boolean z) {
        ChatGoodsInfo chatGoodsInfo = (ChatGoodsInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), ChatGoodsInfo.class);
        GlideUtils.with(view.getContext()).load(chatGoodsInfo.getGoodsThumbUrl()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).build().into((ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0918c2), chatGoodsInfo.getGoodsName());
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e5e);
        if (z) {
            findViewById.setBackgroundResource(R.drawable.pdd_res_0x7f07010b);
        } else {
            findViewById.setBackgroundResource(R.drawable.pdd_res_0x7f07010c);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public int a() {
        return R.layout.pdd_res_0x7f0c00f2;
    }
}
