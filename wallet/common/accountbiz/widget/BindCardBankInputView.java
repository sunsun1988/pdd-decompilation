package com.xunmeng.pinduoduo.wallet.common.accountbiz.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BindCardBankInputView extends BankInputView {
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.BankInputView
    protected void a() {
        this.v = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801c1);
        this.w = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801c0);
        this.x = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801b1);
        this.y = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801a4);
        this.z = ScreenUtil.dip2px(44.0f);
    }

    public BindCardBankInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    protected int getLayoutRes() {
        return R.layout.pdd_res_0x7f0c090f;
    }
}
