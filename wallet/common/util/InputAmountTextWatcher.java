package com.xunmeng.pinduoduo.wallet.common.util;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InputAmountTextWatcher implements TextWatcher {
    private final EditText bindView;
    private final View btnClear;
    private final OnTextChangedListener onTextChangedListener;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface OnTextChangedListener {
        void afterTextChanged(String str);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i;
        View view = this.btnClear;
        if (editable.length() > 0) {
            i = 0;
        } else {
            i = 4;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        String obj = editable.toString();
        int indexOf = obj.indexOf(46);
        if (indexOf == 0) {
            EditText editText = this.bindView;
            editText.setText("0" + obj);
            EditText editText2 = this.bindView;
            editText2.setSelection(editText2.length());
        } else if (indexOf == -1 && com.xunmeng.pinduoduo.aop_defensor.l.m(obj) == 2 && obj.charAt(0) == '0') {
            this.bindView.setText(com.xunmeng.pinduoduo.aop_defensor.i.a(obj, 1));
            EditText editText3 = this.bindView;
            editText3.setSelection(editText3.length());
        } else if (indexOf > -1 && com.xunmeng.pinduoduo.aop_defensor.l.m(obj) - indexOf > 3) {
            obj = com.xunmeng.pinduoduo.aop_defensor.i.b(obj, 0, indexOf + 3);
            this.bindView.setText(obj);
            EditText editText4 = this.bindView;
            editText4.setSelection(editText4.length());
        } else if (indexOf == -1 && com.xunmeng.pinduoduo.aop_defensor.l.m(obj) > 7) {
            obj = com.xunmeng.pinduoduo.aop_defensor.i.b(obj, 0, 7);
            this.bindView.setText(obj);
            EditText editText5 = this.bindView;
            editText5.setSelection(editText5.length());
        }
        OnTextChangedListener onTextChangedListener = this.onTextChangedListener;
        if (onTextChangedListener != null) {
            onTextChangedListener.afterTextChanged(obj);
        }
    }

    public InputAmountTextWatcher(EditText editText, View view, OnTextChangedListener onTextChangedListener) {
        this.bindView = editText;
        this.btnClear = view;
        this.onTextChangedListener = onTextChangedListener;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
