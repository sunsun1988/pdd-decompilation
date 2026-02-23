package com.xunmeng.pinduoduo.app_search_common.g;

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class k implements TextWatcher {
    public abstract void b(CharSequence charSequence, int i, int i2, int i3);

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        b(charSequence, i, i2, i3);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }
}
