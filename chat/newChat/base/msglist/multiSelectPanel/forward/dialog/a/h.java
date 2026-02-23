package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatTransformLogisticsDetailInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h implements e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatTransformLogisticsDetailInfo c(JsonObject jsonObject) {
        return (ChatTransformLogisticsDetailInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, ChatTransformLogisticsDetailInfo.class);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public void b(View view, LstMessage lstMessage, l lVar, boolean z) {
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091a12);
        TextView textView3 = (TextView) view.findViewById(R.id.pdd_res_0x7f091a11);
        ChatTransformLogisticsDetailInfo chatTransformLogisticsDetailInfo = (ChatTransformLogisticsDetailInfo) m.b.a(lstMessage).g(i.f12679a).g(j.f12680a).b();
        if (chatTransformLogisticsDetailInfo != null) {
            GlideUtils.with(view.getContext()).load(chatTransformLogisticsDetailInfo.getGoodsThumbUrl()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).build().into(imageView);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, chatTransformLogisticsDetailInfo.getTrackInfo());
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, chatTransformLogisticsDetailInfo.getShippingStatus());
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, com.xunmeng.pinduoduo.aop_defensor.h.h("物流单号：%s", chatTransformLogisticsDetailInfo.getTrackingNum()));
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e61);
        if (z) {
            findViewById.setBackgroundResource(R.drawable.pdd_res_0x7f07010b);
        } else {
            findViewById.setBackgroundResource(R.drawable.pdd_res_0x7f07010c);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a.e
    public int a() {
        return R.layout.pdd_res_0x7f0c00f5;
    }
}
