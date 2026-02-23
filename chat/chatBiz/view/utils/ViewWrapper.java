package com.xunmeng.pinduoduo.chat.chatBiz.view.utils;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ViewWrapper {
    private View mTarget;

    public int getHeight() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTarget;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            return layoutParams.height;
        }
        return 0;
    }

    public int getWidth() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTarget;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            return layoutParams.width;
        }
        return 0;
    }

    public void setHeight(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTarget;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = i;
            this.mTarget.requestLayout();
        }
    }

    public void setWidth(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTarget;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = i;
            this.mTarget.requestLayout();
        }
    }

    public ViewWrapper(View view) {
        this.mTarget = view;
    }
}
