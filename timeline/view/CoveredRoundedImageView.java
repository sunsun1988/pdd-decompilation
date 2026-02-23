package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.makeramen.roundedimageview.RoundedImageView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CoveredRoundedImageView extends RoundedImageView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f24951a;

    public CoveredRoundedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24951a = true;
    }

    public CoveredRoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24951a = true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f24951a) {
            canvas.drawColor(getContext().getResources().getColor(R.color.pdd_res_0x7f060205));
        }
    }

    public void setEnableCover(boolean z) {
        this.f24951a = z;
    }
}
