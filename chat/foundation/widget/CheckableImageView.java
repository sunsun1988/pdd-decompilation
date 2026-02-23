package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.widget.Checkable;
import android.widget.ImageView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CheckableImageView extends ImageView implements Checkable {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f11395a = {16842912};
    private boolean b;

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f11395a);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z != this.b) {
            this.b = z;
            refreshDrawableState();
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.b);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.b;
    }
}
