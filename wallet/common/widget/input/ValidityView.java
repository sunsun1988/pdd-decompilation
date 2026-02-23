package com.xunmeng.pinduoduo.wallet.common.widget.input;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ValidityView extends InputView implements TextWatcher {
    private boolean h;
    private boolean i;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!this.i) {
            this.i = true;
            j(editable);
            this.i = false;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (!this.i && i2 > 0) {
            this.h = true;
            Logger.logI("DDPay.ValidityView", "beforeTextChanged " + ((Object) charSequence) + " start " + i + " count " + i2 + " after " + i3, "0");
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (!this.i && i3 > 0) {
            this.h = false;
            Logger.logI("DDPay.ValidityView", "onTextChanged " + ((Object) charSequence) + " start " + i + " count " + i3 + " before " + i2, "0");
        }
    }

    public ValidityView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.ao != null) {
            l.T(this.ao, 0);
        }
        setHeadText(R.string.wallet_common_validity);
        setTextHint(R.string.wallet_common_validity_hint);
        this.an.setKeyListener(DigitsKeyListener.getInstance("0123456789/"));
        this.an.addTextChangedListener(this);
        setMaxLength(5);
    }

    private void j(Editable editable) {
        if (TextUtils.isEmpty(editable)) {
            return;
        }
        if (this.h) {
            setText(com.pushsdk.a.d);
        } else if (editable.length() == 2) {
            setText(((Object) editable) + "/");
        }
    }

    public boolean a() {
        if (l.m(getInputText()) > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void at() {
        super.at();
        Context context = getContext();
        if (context instanceof Activity) {
            com.xunmeng.pinduoduo.wallet.common.util.a.f(1).A((Activity) context);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public String getInputText() {
        String inputText = super.getInputText();
        if (TextUtils.isEmpty(inputText)) {
            return com.pushsdk.a.d;
        }
        return inputText.replace("/", com.pushsdk.a.d);
    }
}
