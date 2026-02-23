package com.xunmeng.pinduoduo.amui.flexibleview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FlexibleFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.amui.flexibleview.a.a f6395a;

    public FlexibleFrameLayout(Context context) {
        this(context, null);
    }

    public FlexibleFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexibleFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6395a = new com.xunmeng.pinduoduo.amui.flexibleview.a.a(context, this, attributeSet);
    }

    public com.xunmeng.pinduoduo.amui.flexibleview.a.a getRender() {
        return this.f6395a;
    }
}
