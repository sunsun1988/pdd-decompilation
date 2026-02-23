package com.xunmeng.pinduoduo.mall.n;

import android.content.Context;
import android.text.TextPaint;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.base.widget.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17804a;
    private int b;

    @Override // com.xunmeng.pinduoduo.base.widget.a, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (com.android.efix.d.c(new Object[]{textPaint}, this, f17804a, false, 9682).f1422a) {
            return;
        }
        super.updateDrawState(textPaint);
        textPaint.baselineShift = -this.b;
    }

    @Override // com.xunmeng.pinduoduo.base.widget.a, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        if (com.android.efix.d.c(new Object[]{textPaint}, this, f17804a, false, 9680).f1422a) {
            return;
        }
        super.updateMeasureState(textPaint);
        textPaint.baselineShift = -this.b;
    }

    public b(Context context, int i, int i2, int i3) {
        super(context, i);
        this.b = 0;
        this.b = ScreenUtil.dip2px((i3 > i2 ? i3 - i2 : 0) / 2.0f);
    }
}
