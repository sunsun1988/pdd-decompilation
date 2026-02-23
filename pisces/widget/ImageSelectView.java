package com.xunmeng.pinduoduo.pisces.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ImageSelectView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f19318a;
    private TextView b;
    private boolean c;

    public void setSelectIndex(int i) {
        if (i < 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.f19318a, 0);
            this.b.setVisibility(8);
            this.c = false;
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.f19318a, 8);
        this.b.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, String.valueOf(i + 1));
        this.c = true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f19318a = (ImageView) findViewById(R.id.pdd_res_0x7f090b64);
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f091b2d);
    }

    public ImageSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ImageSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
