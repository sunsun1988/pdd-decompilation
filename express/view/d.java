package com.xunmeng.pinduoduo.express.view;

import android.text.TextPaint;
import android.text.style.ClickableSpan;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class d extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private int f14827a;
    private int b;
    private boolean d;

    public d(int i, int i2) {
        this.f14827a = i2;
        this.b = i;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        if (this.d) {
            textPaint.setColor(this.f14827a);
        } else {
            textPaint.setColor(this.b);
        }
    }

    public void c(boolean z) {
        this.d = z;
    }
}
