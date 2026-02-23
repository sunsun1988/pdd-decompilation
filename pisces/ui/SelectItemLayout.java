package com.xunmeng.pinduoduo.pisces.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SelectItemLayout extends LinearLayout {
    private TextView d;
    private View e;

    public SelectItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(boolean z) {
        int i;
        this.d.setSelected(z);
        View view = this.e;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(view, i);
    }

    public void b() {
        l.T(this.e, 8);
    }

    public boolean c() {
        return this.d.isSelected();
    }

    public void setTitle(String str) {
        TextView textView = this.d;
        if (textView != null) {
            l.O(textView, str);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.d = (TextView) findViewById(R.id.tv_content);
        this.e = findViewById(R.id.pdd_res_0x7f091dee);
    }

    public SelectItemLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
