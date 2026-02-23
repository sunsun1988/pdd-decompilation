package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LastNewTimelineFooterView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private TextView f24959a;

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f24959a = (TextView) findViewById(R.id.pdd_res_0x7f0919a0);
    }

    public LastNewTimelineFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LastNewTimelineFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
