package com.xunmeng.pinduoduo.goods.navigation.section.icon;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class BaseNavigationIcon extends LinearLayout implements View.OnClickListener {
    protected TextView b;
    protected IconSVGView c;
    protected View d;

    public BaseNavigationIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected abstract void e();

    public BaseNavigationIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        e();
    }
}
