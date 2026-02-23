package com.xunmeng.pinduoduo.rich.span;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r extends ClickableSpan implements View.OnClickListener, l {
    private boolean b;
    private int c;
    private int d;
    private final int g;
    private final int h;
    private final View.OnClickListener i;

    @Override // android.text.style.ClickableSpan, android.view.View.OnClickListener
    public void onClick(View view) {
        this.i.onClick(view);
    }

    public r(int i, int i2, int i3, View.OnClickListener onClickListener) {
        this.g = i;
        this.h = i2;
        this.c = i3;
        this.i = onClickListener;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i;
        int i2;
        super.updateDrawState(textPaint);
        if (this.b) {
            i = this.h;
        } else {
            i = this.g;
        }
        textPaint.setColor(i);
        if (this.b) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        textPaint.bgColor = i2;
        textPaint.setUnderlineText(false);
    }

    public void a(int i) {
        this.d = i;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public void e(boolean z) {
        this.b = z;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public int f() {
        return this.d;
    }
}
