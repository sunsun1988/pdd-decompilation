package com.xunmeng.pinduoduo.mall.n;

import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import com.xunmeng.pinduoduo.mall.c.s;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d_3 extends ForegroundColorSpan {

    /* renamed from: a  reason: collision with root package name */
    private int f17806a;

    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (this.f17806a > 0 && s.J()) {
            textPaint.setTextSize(this.f17806a * textPaint.density);
        }
        super.updateDrawState(textPaint);
    }

    public d_3(int i, int i2) {
        super(i);
        this.f17806a = i2;
    }
}
