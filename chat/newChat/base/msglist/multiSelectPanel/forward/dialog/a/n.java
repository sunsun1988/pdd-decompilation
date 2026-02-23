package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.chat.biz.liveSource.bean.CooperationSourceCardBean;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n implements e {
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public void b(View view, LstMessage lstMessage, l lVar, boolean z) {
        CooperationSourceCardBean cooperationSourceCardBean = (CooperationSourceCardBean) com.xunmeng.pinduoduo.chat.api.foundation.f.d(lstMessage.getInfo(), CooperationSourceCardBean.class);
        GlideUtils.with(view.getContext()).load(cooperationSourceCardBean.avatar).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).build().into((ImageView) view.findViewById(R.id.pdd_res_0x7f090a45));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f090a46), cooperationSourceCardBean.title);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e5b);
        if (z) {
            findViewById.setBackgroundResource(R.drawable.pdd_res_0x7f07010b);
        } else {
            findViewById.setBackgroundResource(R.drawable.pdd_res_0x7f07010c);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public int a() {
        return R.layout.pdd_res_0x7f0c00f0;
    }
}
