package com.xunmeng.pinduoduo.wallet.common.widget.span;

import android.content.Context;
import android.text.TextPaint;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.base.widget.a {

    /* renamed from: a  reason: collision with root package name */
    private int f25705a;

    public b(Context context, int i, int i2) {
        super(context);
        this.f25705a = 0;
        this.f25705a = ScreenUtil.dip2px((i2 > i ? i2 - i : 0) / 2.0f);
    }

    @Override // com.xunmeng.pinduoduo.base.widget.a, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.baselineShift = -this.f25705a;
    }

    @Override // com.xunmeng.pinduoduo.base.widget.a, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        super.updateMeasureState(textPaint);
        textPaint.baselineShift = -this.f25705a;
    }
}
