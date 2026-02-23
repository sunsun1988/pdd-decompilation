package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.ChannelFeeInfo;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends a<ChannelFeeInfo> {
    private View g;
    private TextView h;
    private TextView i;
    private SafetyPayNumberView j;

    public void e(ChannelFeeInfo channelFeeInfo) {
        TextView textView;
        if (channelFeeInfo != null && !TextUtils.isEmpty(channelFeeInfo.feeAmount)) {
            TextView textView2 = this.i;
            if (textView2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, channelFeeInfo.title);
            }
            if (!TextUtils.isEmpty(channelFeeInfo.feeText) && (textView = this.h) != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, channelFeeInfo.feeText);
                if (!TextUtils.isEmpty(channelFeeInfo.feeTextColor)) {
                    this.h.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(channelFeeInfo.feeTextColor));
                }
            }
            SafetyPayNumberView safetyPayNumberView = this.j;
            if (safetyPayNumberView != null) {
                safetyPayNumberView.setText(ImString.getString(R.string.wallet_pay_amount_placeholder, channelFeeInfo.feeAmount));
            }
            c(this.g, true);
            return;
        }
        c(this.g, false);
    }

    public boolean f() {
        if (this.g.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void d(View view) {
        this.g = view.findViewById(R.id.pdd_res_0x7f090cae);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f090419);
        this.j = (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f090417);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f090418);
    }

    public d(Fragment fragment) {
        super(fragment);
    }
}
