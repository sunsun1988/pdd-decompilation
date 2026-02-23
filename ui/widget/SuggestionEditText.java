package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SuggestionEditText extends PddAppCompatEditText {
    private boolean mIsFromSetText;

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.mIsFromSetText = true;
        super.setText(charSequence, bufferType);
    }

    public boolean isFromSetText() {
        boolean z = this.mIsFromSetText;
        this.mIsFromSetText = false;
        return z;
    }

    public SuggestionEditText(Context context) {
        super(context);
        this.mIsFromSetText = false;
    }

    public SuggestionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsFromSetText = false;
    }

    public SuggestionEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsFromSetText = false;
    }

    public SuggestionEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.mIsFromSetText = false;
    }
}
