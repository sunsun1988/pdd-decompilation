package com.xunmeng.pinduoduo.comment.view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.ui.widget.BorderView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TabItemView extends ConstraintLayout {
    private TextView n;
    private BorderView o;
    private BorderTextView p;
    private BorderTextView q;

    public TabItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setTabItemIndicatorVisibility(int i) {
        this.o.setVisibility(i);
    }

    public void setSelect(boolean z) {
        int i;
        this.n.setSelected(z);
        this.n.getPaint().setFakeBoldText(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setTabItemIndicatorVisibility(i);
    }

    public void setTabItemName(String str) {
        l.O(this.n, str);
    }

    public void setTabItemRecommendVisibility(int i) {
        this.q.setVisibility(i);
    }

    public void setTabItemRedDotVisible(int i) {
        if (i != 0 && this.p.getVisibility() == 0) {
            this.p.setVisibility(i);
        } else if (i == 0) {
            this.p.setVisibility(i);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.n = (TextView) findViewById(R.id.pdd_res_0x7f091609);
        this.o = (BorderView) findViewById(R.id.pdd_res_0x7f091608);
        this.q = (BorderTextView) findViewById(R.id.pdd_res_0x7f09160a);
        this.p = (BorderTextView) findViewById(R.id.pdd_res_0x7f091bd3);
    }

    public TabItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
