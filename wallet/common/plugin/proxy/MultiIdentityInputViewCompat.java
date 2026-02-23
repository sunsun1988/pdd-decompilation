package com.xunmeng.pinduoduo.wallet.common.plugin.proxy;

import android.content.Intent;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.EditText;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdTypeItem;
import com.xunmeng.pinduoduo.wallet.common.widget.input.MultiIdentityInputView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MultiIdentityInputViewCompat {
    private MultiIdentityInputView mInputView;

    public void attach(View view) {
        if (view instanceof MultiIdentityInputView) {
            MultiIdentityInputView multiIdentityInputView = (MultiIdentityInputView) view;
            this.mInputView = multiIdentityInputView;
            multiIdentityInputView.l(false);
        }
    }

    public void changeIdType(IdTypeItem idTypeItem) {
        MultiIdentityInputView multiIdentityInputView = this.mInputView;
        if (multiIdentityInputView != null) {
            multiIdentityInputView.p(idTypeItem);
        }
    }

    public EditText getEditText() {
        MultiIdentityInputView multiIdentityInputView = this.mInputView;
        if (multiIdentityInputView != null) {
            return multiIdentityInputView.getEditText();
        }
        return null;
    }

    public String getInputText() {
        MultiIdentityInputView multiIdentityInputView = this.mInputView;
        if (multiIdentityInputView != null) {
            return multiIdentityInputView.getInputText();
        }
        return com.pushsdk.a.d;
    }

    public boolean isLegalId() {
        MultiIdentityInputView multiIdentityInputView = this.mInputView;
        if (multiIdentityInputView != null && multiIdentityInputView.h()) {
            return true;
        }
        return false;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        MultiIdentityInputView multiIdentityInputView = this.mInputView;
        if (multiIdentityInputView != null) {
            multiIdentityInputView.aC(i, i2, intent);
        }
    }

    public void setFragment(Fragment fragment, int i) {
        MultiIdentityInputView multiIdentityInputView = this.mInputView;
        if (multiIdentityInputView != null) {
            multiIdentityInputView.D(fragment, i);
        }
    }

    public View getView() {
        return this.mInputView;
    }
}
