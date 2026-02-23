package com.xunmeng.pinduoduo.classification.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.RatioImageView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AdRatioImageView extends RatioImageView {
    private boolean b;

    public AdRatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = false;
    }

    public AdRatioImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = false;
    }

    protected void a(Canvas canvas, int i, int i2) {
        String string = ImString.getString((int) R.string.app_classification_ad_ratio_view_text);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-16777216);
        paint.setAntiAlias(true);
        paint.setAlpha(26);
        canvas.drawRect(i - com.xunmeng.pinduoduo.classification.b.a.s, i2 - com.xunmeng.pinduoduo.classification.b.a.n, i, i2, paint);
        paint.setColor(-1);
        paint.setTextSize(com.xunmeng.pinduoduo.classification.b.a.j);
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, l.m(string), rect);
        canvas.drawText(string, (i - (com.xunmeng.pinduoduo.classification.b.a.s / 2)) - (rect.width() / 2), (i2 - (com.xunmeng.pinduoduo.classification.b.a.n / 2)) + (rect.height() / 2), paint);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.RatioImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b) {
            a(canvas, getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setEnableShowAd(boolean z) {
        this.b = z;
    }
}
