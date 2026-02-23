package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.CenterTemplateInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends BaseShareViewHolder {
    private Context b;
    private LinearLayout c;

    public void a(Message message, int i, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar) {
        CenterTemplateInfo centerTemplateInfo = (CenterTemplateInfo) message.getInfo(CenterTemplateInfo.class);
        if (centerTemplateInfo == null) {
            return;
        }
        this.c.removeAllViews();
        this.c.setBackgroundResource(R.drawable.pdd_res_0x7f0704bd);
        com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.b(centerTemplateInfo, this.b, message, this.c, aVar, true);
        if (Build.VERSION.SDK_INT >= 23) {
            this.c.setClickable(true);
            this.c.setForeground(this.b.getDrawable(R.drawable.pdd_res_0x7f070162));
        }
        y(this.c, message, i);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        this.b = view.getContext();
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091639);
        this.c = linearLayout;
        com.xunmeng.pinduoduo.chat.foundation.utils.c.c(linearLayout);
    }
}
