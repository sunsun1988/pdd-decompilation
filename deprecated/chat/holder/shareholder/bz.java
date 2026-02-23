package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.CenterTemplateInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bz extends BaseShareViewHolder {
    private ConstraintLayout b;
    private LinearLayout c;

    public void a(ViewGroup viewGroup, Message message, int i, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar) {
        CenterTemplateInfo centerTemplateInfo = (CenterTemplateInfo) message.getInfo(CenterTemplateInfo.class);
        if (centerTemplateInfo == null) {
            return;
        }
        this.c.removeAllViews();
        this.c.setBackgroundResource(0);
        com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.b(centerTemplateInfo, this.b.getContext(), message, this.c, aVar, false);
        y(viewGroup, message, i);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        this.b = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090df1);
        this.c = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090072);
        com.xunmeng.pinduoduo.chat.foundation.utils.c.a(this.b);
        if (this.c.getLayoutParams() != null) {
            this.c.getLayoutParams().width = this.b.getLayoutParams().width;
        }
    }
}
