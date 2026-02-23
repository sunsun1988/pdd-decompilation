package com.xunmeng.pinduoduo.wallet.common.widget;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j implements LineHeightSpan {

    /* renamed from: a  reason: collision with root package name */
    private final int f25700a;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent - fontMetricsInt.ascent;
        if (i5 <= 0) {
            return;
        }
        fontMetricsInt.descent = Math.round(fontMetricsInt.descent * ((this.f25700a * 1.0f) / i5));
        fontMetricsInt.ascent = fontMetricsInt.descent - this.f25700a;
    }

    public j(int i) {
        this.f25700a = i;
    }
}
