package com.xunmeng.pinduoduo.sku.n;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LineHeightSpan;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20979a;
    private static boolean h = com.xunmeng.pinduoduo.sku_service.util.a.e();
    private static boolean i = com.xunmeng.pinduoduo.sku_service.util.a.f();
    private static boolean j = com.xunmeng.pinduoduo.sku_service.util.a.p();
    private static boolean k = com.xunmeng.pinduoduo.sku_service.util.a.r();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends ReplacementSpan implements LineHeightSpan.WithDensity {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20980a;
        public float b;
        public int c;
        private Boolean d;
        private int e;

        public a(float f, int i, Boolean bool) {
            this(f, i, bool, 0);
        }

        private TextPaint f(Paint paint) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{paint}, this, f20980a, false, 12192);
            if (c.f1422a) {
                return (TextPaint) c.b;
            }
            TextPaint textPaint = new TextPaint(paint);
            textPaint.setTextSize(this.b);
            textPaint.setColor(this.c);
            Boolean bool = this.d;
            if (bool != null) {
                textPaint.setFakeBoldText(com.xunmeng.pinduoduo.aop_defensor.p.g(bool));
            }
            return textPaint;
        }

        @Override // android.text.style.LineHeightSpan.WithDensity
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt, TextPaint textPaint) {
            if (com.android.efix.d.c(new Object[]{charSequence, new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), fontMetricsInt, textPaint}, this, f20980a, false, 12193).f1422a) {
                return;
            }
            Paint.FontMetricsInt fontMetricsInt2 = textPaint.getFontMetricsInt();
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
            fontMetricsInt.leading = fontMetricsInt2.leading;
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{paint, charSequence, new Integer(i), new Integer(i2), fontMetricsInt}, this, f20980a, false, 12186);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            CharSequence c2 = com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2);
            TextPaint f = f(paint);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            if (fontMetricsInt != null) {
                fontMetricsInt.ascent = (int) fontMetrics.ascent;
                fontMetricsInt.bottom = (int) fontMetrics.bottom;
                fontMetricsInt.descent = (int) fontMetrics.descent;
                fontMetricsInt.leading = (int) fontMetrics.leading;
                fontMetricsInt.top = (int) fontMetrics.top;
            }
            return (int) com.xunmeng.pinduoduo.aop_defensor.h.b(f, c2.toString());
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            if (com.android.efix.d.c(new Object[]{canvas, charSequence, new Integer(i), new Integer(i2), new Float(f), new Integer(i3), new Integer(i4), new Integer(i5), paint}, this, f20980a, false, 12189).f1422a) {
                return;
            }
            CharSequence c = com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2);
            TextPaint f2 = f(paint);
            Paint.FontMetricsInt fontMetricsInt = f2.getFontMetricsInt();
            canvas.drawText(c.toString(), f, (i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2))) + this.e, f2);
        }

        public a(float f, int i, Boolean bool, int i2) {
            this.b = f;
            this.c = i;
            this.d = bool;
            this.e = i2;
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        }
    }

    public static SpannableStringBuilder b(List<? extends com.xunmeng.pinduoduo.sku_service.entity.i> list, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i2)}, null, f20979a, true, 12191);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        return c(list, i2, null);
    }

    public static SpannableStringBuilder c(List<? extends com.xunmeng.pinduoduo.sku_service.entity.i> list, int i2, TextView textView) {
        boolean z = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i2), textView}, null, f20979a, true, 12194);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        if (list != null && !list.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku_service.entity.i iVar = (com.xunmeng.pinduoduo.sku_service.entity.i) V.next();
                if (iVar != null) {
                    spannableStringBuilder.append(g(z, iVar, i2, textView));
                    z = false;
                }
            }
            return spannableStringBuilder;
        }
        return new SpannableStringBuilder(com.pushsdk.a.d);
    }

    public static SpannableStringBuilder d(List<? extends com.xunmeng.pinduoduo.sku_service.entity.i> list, int i2, TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i2), textView}, null, f20979a, true, 12196);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        return f(list, i2, textView, true, false);
    }

    public static SpannableStringBuilder e(List<? extends com.xunmeng.pinduoduo.sku_service.entity.i> list, int i2, TextView textView, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i2), textView, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20979a, true, 12197);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        return f(list, i2, textView, z, false);
    }

    public static CharSequence g(boolean z, com.xunmeng.pinduoduo.sku_service.entity.i iVar, int i2, TextView textView) {
        int i3 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), iVar, new Integer(i2), textView}, null, f20979a, true, 12207);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        SpannableString spannableString = new SpannableString(com.pushsdk.a.d);
        if (iVar.getRichType() != 0 && iVar.getRichType() != 1001) {
            if (iVar.getRichType() == 1) {
                spannableString = new SpannableString(" ");
                GlideCenterImageSpan.a l = new GlideCenterImageSpan.a().n(iVar.getIconString()).k(ScreenUtil.dip2px(iVar.getIconWidth())).l(ScreenUtil.dip2px(iVar.getIconHeight()));
                if (!z) {
                    i3 = ScreenUtil.dip2px(4.0f);
                }
                spannableString.setSpan(new GlideCenterImageSpan(textView, l.q(i3).r(ScreenUtil.dip2px(4.0f)), null), spannableString.length() - 1, spannableString.length(), 33);
            }
        } else if (TextUtils.isEmpty(iVar.getRichTxt())) {
            return com.pushsdk.a.d;
        } else {
            spannableString = new SpannableString(iVar.getRichTxt());
            int b = com.xunmeng.pinduoduo.util.r.b(iVar.getRichColor(), i2);
            spannableString.setSpan(new ForegroundColorSpan(b), 0, spannableString.length(), 33);
            boolean bold = iVar.getBold();
            if (iVar.getRichType() == 1001) {
                bold = true;
            }
            if (iVar.getRichTxtSize() > 0) {
                spannableString.setSpan(new a(ScreenUtil.dip2px(iVar.getRichTxtSize()), b, bold), 0, spannableString.length(), 33);
            }
        }
        return spannableString;
    }

    private static boolean l(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f20979a, true, 12210);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return str != null && str.endsWith(".gif");
    }

    public static SpannableStringBuilder f(List<? extends com.xunmeng.pinduoduo.sku_service.entity.i> list, int i2, TextView textView, boolean z, boolean z2) {
        Iterator it;
        Object obj;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z3 = z;
        int i7 = 4;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i2), textView, new Byte(z3 ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f20979a, true, 12198);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku_service.entity.i iVar = (com.xunmeng.pinduoduo.sku_service.entity.i) V.next();
                if (iVar != null) {
                    String richTxt = iVar.getRichTxt();
                    String iconString = iVar.getIconString();
                    int iconWidth = iVar.getIconWidth();
                    int iconHeight = iVar.getIconHeight();
                    if (!TextUtils.isEmpty(iconString) && iconWidth > 0 && iconHeight > 0) {
                        sb.append("#");
                    } else if (!TextUtils.isEmpty(richTxt)) {
                        sb.append(richTxt);
                    }
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i8 = 0;
            boolean z4 = true;
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.sku_service.entity.i iVar2 = (com.xunmeng.pinduoduo.sku_service.entity.i) V2.next();
                String iconString2 = iVar2.getIconString();
                int iconWidth2 = iVar2.getIconWidth();
                int iconHeight2 = iVar2.getIconHeight();
                if (!TextUtils.isEmpty(iconString2) && iconWidth2 > 0 && iconHeight2 > 0) {
                    boolean equals = Boolean.TRUE.equals(iVar2.getImgRound());
                    if (z3) {
                        List<Integer> margins = iVar2.getMargins();
                        if (i && margins != null && com.xunmeng.pinduoduo.aop_defensor.l.u(margins) >= i7) {
                            i4 = ScreenUtil.dip2px(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(margins, 0)));
                            i6 = ScreenUtil.dip2px(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(margins, 2)));
                            i5 = -ScreenUtil.dip2px(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(margins, 3)));
                        } else {
                            int dip2px = ScreenUtil.dip2px(4.0f);
                            i6 = ScreenUtil.dip2px(4.0f);
                            i4 = dip2px;
                            i5 = 0;
                        }
                    } else {
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                    }
                    if (j) {
                        it = V2;
                        if ((5 == iVar2.getRichType() || 101 == iVar2.getRichType()) && l(iconString2) && textView != null) {
                            com.xunmeng.pinduoduo.rich.span.j jVar = new com.xunmeng.pinduoduo.rich.span.j();
                            jVar.f19969a = iconString2;
                            jVar.b = ScreenUtil.dip2px(iconWidth2);
                            jVar.c = ScreenUtil.dip2px(iconHeight2);
                            jVar.i = i5;
                            jVar.e = i6;
                            jVar.m = true;
                            jVar.l = 1;
                            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.rich.span.e(textView, jVar), i8, i8 + 1, 33);
                            obj = null;
                            i8++;
                        }
                    } else {
                        it = V2;
                    }
                    GlideCenterImageSpan.a l = new GlideCenterImageSpan.a().n(iconString2).k(ScreenUtil.dip2px(iconWidth2)).l(ScreenUtil.dip2px(iconHeight2));
                    if (z4) {
                        i4 = 0;
                    }
                    obj = null;
                    spannableStringBuilder.setSpan(new GlideCenterImageSpan(textView, l.q(i4).p(i5).m(equals).r(i6), null), i8, i8 + 1, 33);
                    i8++;
                } else {
                    it = V2;
                    obj = null;
                    String richTxt2 = iVar2.getRichTxt();
                    if (richTxt2 == null || TextUtils.isEmpty(richTxt2)) {
                        z3 = z;
                        V2 = it;
                        i7 = 4;
                    } else {
                        for (int i9 = 0; i9 < com.xunmeng.pinduoduo.aop_defensor.l.m(richTxt2); i9++) {
                            int b = com.xunmeng.pinduoduo.util.r.b(iVar2.getRichColor(), i2);
                            if (h && z2) {
                                if (iVar2.getRichTxtSize() > 0) {
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(iVar2.getRichTxtSize())), i8 + i9, i9 + 1 + i8, 33);
                                }
                            } else {
                                int i10 = i8 + i9;
                                int i11 = i9 + 1 + i8;
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(b), i10, i11, 33);
                                if (iVar2.getRichTxtSize() > 0) {
                                    float dip2px2 = ScreenUtil.dip2px(iVar2.getRichTxtSize());
                                    Boolean bold = iVar2.getBold();
                                    if (k) {
                                        i3 = iVar2.getRichVerticalOffset();
                                    } else {
                                        i3 = 0;
                                    }
                                    spannableStringBuilder.setSpan(new a(dip2px2, b, bold, i3), i10, i11, 33);
                                }
                            }
                        }
                        i8 += com.xunmeng.pinduoduo.aop_defensor.l.m(richTxt2);
                    }
                }
                z3 = z;
                V2 = it;
                i7 = 4;
                z4 = false;
            }
            return spannableStringBuilder;
        }
        return new SpannableStringBuilder(com.pushsdk.a.d);
    }
}
