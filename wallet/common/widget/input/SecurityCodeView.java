package com.xunmeng.pinduoduo.wallet.common.widget.input;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SecurityCodeView extends InputView {
    public SecurityCodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.ao != null) {
            l.T(this.ao, 0);
        }
        setHeadText(R.string.wallet_common_security_code);
        setTextHint(R.string.wallet_common_security_code_hint);
        setMaxLength(3);
        this.an.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    public boolean a() {
        return !TextUtils.isEmpty(getInputText());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void at() {
        super.at();
        Context context = getContext();
        if (context instanceof Activity) {
            com.xunmeng.pinduoduo.wallet.common.util.a.f(2).A((Activity) context);
        }
    }
}
