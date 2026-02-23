package com.xunmeng.pinduoduo.amui.flexibleview;

import android.content.Context;
import android.support.v7.widget.AppCompatEditText;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FlexibleEditText extends AppCompatEditText {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.amui.flexibleview.a.b f6394a;

    public FlexibleEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6394a = new com.xunmeng.pinduoduo.amui.flexibleview.a.b(context, this, attributeSet);
    }

    public com.xunmeng.pinduoduo.amui.flexibleview.a.b getRender() {
        return this.f6394a;
    }
}
