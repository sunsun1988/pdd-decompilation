package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class KeyboardAwareLinearLayout extends LinearLayout {
    private OnKeyboardChangedListener keyBoardStateListener;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface OnKeyboardChangedListener {
        void onChanged(boolean z);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int height = getHeight();
        OnKeyboardChangedListener onKeyboardChangedListener = this.keyBoardStateListener;
        if (onKeyboardChangedListener != null) {
            if (height > size) {
                onKeyboardChangedListener.onChanged(true);
            } else {
                onKeyboardChangedListener.onChanged(false);
            }
        }
        super.onMeasure(i, i2);
    }

    public KeyboardAwareLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KeyboardAwareLinearLayout(Context context) {
        super(context);
    }

    public void setOnKeyboardListener(OnKeyboardChangedListener onKeyboardChangedListener) {
        this.keyBoardStateListener = onKeyboardChangedListener;
    }

    public KeyboardAwareLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
