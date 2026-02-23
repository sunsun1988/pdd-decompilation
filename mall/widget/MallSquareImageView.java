package com.xunmeng.pinduoduo.mall.widget;

import android.content.Context;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallSquareImageView extends AppCompatImageView {
    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredWidth());
    }

    public MallSquareImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
