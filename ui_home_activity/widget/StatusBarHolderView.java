package com.xunmeng.pinduoduo.ui_home_activity.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.util.af;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class StatusBarHolderView extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f25114a;

    public StatusBarHolderView(Context context) {
        this(context, null);
    }

    public StatusBarHolderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f25114a = af.g(context);
        } else {
            this.f25114a = 0;
        }
    }

    public StatusBarHolderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public StatusBarHolderView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(getDefaultSize(getSuggestedMinimumWidth(), i), this.f25114a);
    }
}
