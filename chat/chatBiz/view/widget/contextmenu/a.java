package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LineBackgroundSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements LineBackgroundSpan {

    /* renamed from: a  reason: collision with root package name */
    public i f10567a;
    public int b;
    public int c;
    private int d;
    private TextPaint e;
    private Layout f;

    public a(int i, TextPaint textPaint, Layout layout) {
        this.d = i;
        this.e = textPaint;
        this.f = layout;
    }

    private float g(Layout layout, int i) {
        int lineForOffset = layout.getLineForOffset(i);
        if (j.c(layout, i)) {
            return layout.getLineRight(lineForOffset - 1);
        }
        return layout.getPrimaryHorizontal(i);
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        i iVar;
        float lineRight;
        if (i8 >= this.b && i8 <= this.c && this.e != null && (iVar = this.f10567a) != null && this.f != null) {
            int i9 = iVar.f10572a;
            int i10 = this.f10567a.b;
            int t = l.t(charSequence);
            if (i9 > t) {
                i9 = t;
            }
            if (i10 > t) {
                i10 = t;
            }
            if (i8 == this.b) {
                i = (int) this.f.getPrimaryHorizontal(i9);
            }
            if (i8 == this.c) {
                lineRight = g(this.f, i10);
            } else {
                lineRight = this.f.getLineRight(i8);
            }
            int i11 = (int) lineRight;
            Paint.FontMetricsInt fontMetricsInt = this.e.getFontMetricsInt();
            if (fontMetricsInt != null) {
                Paint paint2 = new Paint();
                paint2.setColor(this.d);
                canvas.drawRect(i, i3, i11, (fontMetricsInt.descent + i3) - fontMetricsInt.ascent, paint2);
            }
        }
    }
}
