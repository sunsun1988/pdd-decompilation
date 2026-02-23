package com.xunmeng.pinduoduo.wallet.common.widget.span;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends MetricAffectingSpan {
    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            textPaint.baselineShift = ScreenUtil.dip2px(0.5f);
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        textPaint.baselineShift = ScreenUtil.dip2px(0.5f);
    }
}
