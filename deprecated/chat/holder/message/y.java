package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CompensationInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public class y extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q {

    /* renamed from: a  reason: collision with root package name */
    private TextView f14036a;
    private TextView b;

    private void c(CompensationInfo compensationInfo) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = ImString.get(R.string.chat_title_compensation_msg_left);
        spannableStringBuilder.append((CharSequence) str);
        int length = spannableStringBuilder.length();
        String regularReFormatPrice = SourceReFormat.regularReFormatPrice(compensationInfo.getTotalAmount());
        int width = this.f14036a.getWidth();
        if (this.f14036a.getWidth() < 1) {
            width = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(125.0f);
        }
        if (width > 0) {
            if (com.xunmeng.pinduoduo.deprecated.chat.b.e.a(this.f14036a, str + regularReFormatPrice + "元") > width) {
                spannableStringBuilder.append((CharSequence) "\n");
                length++;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.m(regularReFormatPrice) > 6) {
            spannableStringBuilder.append((CharSequence) "\n");
            length++;
        }
        spannableStringBuilder.append((CharSequence) regularReFormatPrice);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24")), length, com.xunmeng.pinduoduo.aop_defensor.l.m(regularReFormatPrice) + length, 17);
        spannableStringBuilder.append((CharSequence) "元");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f14036a, spannableStringBuilder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(Message message) {
        CompensationInfo compensationInfo;
        JsonObject info = this.messageListItem.getLstMessage().getInfo();
        if (info != null && (compensationInfo = (CompensationInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(info, CompensationInfo.class)) != null) {
            c(compensationInfo);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, compensationInfo.getApplyDate());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        this.f14036a = (TextView) this.view.findViewById(R.id.pdd_res_0x7f091be1);
        this.b = (TextView) this.view.findViewById(R.id.pdd_res_0x7f091be2);
        this.mMsgContentContainer = this.view.findViewById(R.id.pdd_res_0x7f090e2b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        return R.layout.pdd_res_0x7f0c0151;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public TViewHolder.Direction getDirection() {
        return TViewHolder.Direction.MIDDLE;
    }
}
