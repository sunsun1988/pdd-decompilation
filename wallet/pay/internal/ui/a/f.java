package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayOuterTipInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends a<PayOuterTipInfo> implements View.OnClickListener {
    private TextView g;
    private String h;

    public void e(PayOuterTipInfo payOuterTipInfo) {
        if (this.g != null) {
            if (payOuterTipInfo != null && !TextUtils.isEmpty(payOuterTipInfo.outerTipContent) && !TextUtils.isEmpty(payOuterTipInfo.outerTipUrl)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, payOuterTipInfo.outerTipContent);
                this.g.setVisibility(0);
                this.h = payOuterTipInfo.outerTipUrl;
                return;
            }
            this.g.setVisibility(8);
            this.h = null;
        }
    }

    public boolean f() {
        TextView textView = this.g;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentActivity activity = this.b.getActivity();
        if (!TextUtils.isEmpty(this.h) && activity != null && !activity.isFinishing()) {
            com.xunmeng.pinduoduo.popup.j.w().c("credit_agreement_retain").n().b(this.h).A(activity);
        }
    }

    public void d(View view) {
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091120);
        this.g = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
    }

    public f(Fragment fragment) {
        super(fragment);
    }
}
