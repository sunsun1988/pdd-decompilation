package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public class ax extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k {

    /* renamed from: a  reason: collision with root package name */
    TextView f14012a;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public void inflate() {
        super.inflate();
        TextView textView = (TextView) this.view.findViewById(R.id.pdd_res_0x7f0918f2);
        this.f14012a = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.pushsdk.a.d);
        this.mMsgContentContainer = this.view.findViewById(R.id.pdd_res_0x7f090e2b);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public void refresh(Message message) {
        super.refresh(message);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f14012a, message.getLstMessage().getContent());
        com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(this.f14012a, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#cfcfcf"), 0, ScreenUtil.dip2px(6.0f));
        setMargin();
        if (message.getLstMessage().isIgnoreMessage()) {
            this.f14012a.setVisibility(8);
        } else {
            this.f14012a.setVisibility(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    protected int getResId() {
        return R.layout.pdd_res_0x7f0c0716;
    }
}
