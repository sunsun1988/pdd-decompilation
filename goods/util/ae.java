package com.xunmeng.pinduoduo.goods.util;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.Character;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ae {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16200a;

    public static String b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f16200a, true, 8122);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        char[] p = com.xunmeng.pinduoduo.aop_defensor.l.p(str);
        for (int i = 0; i < p.length; i++) {
            if (Character.isDigit(com.xunmeng.pinduoduo.aop_defensor.l.f(p, i))) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i + 1);
            }
        }
        return null;
    }

    public static float c(TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView}, null, f16200a, true, 8129);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        if (textView != null && !TextUtils.isEmpty(textView.getText())) {
            return d(textView, textView.getText());
        }
        return 0.0f;
    }

    public static CharSequence e(List<com.xunmeng.pinduoduo.goods.entity.l> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f16200a, true, 8148);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return f(list, 0);
    }

    public static CharSequence f(List<com.xunmeng.pinduoduo.goods.entity.l> list, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i)}, null, f16200a, true, 8152);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return g(list, i, false);
    }

    public static CharSequence g(List<com.xunmeng.pinduoduo.goods.entity.l> list, int i, boolean z) {
        int i2;
        int i3;
        int i4 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, null, f16200a, true, 8156);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (list != null && !list.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.goods.entity.l lVar = (com.xunmeng.pinduoduo.goods.entity.l) V.next();
                if (lVar != null) {
                    int i5 = lVar.g;
                    if (i5 != 1 && i5 != 0) {
                        if (i5 == 2 && (i3 = lVar.h) > 0) {
                            spannableStringBuilder.append(" ");
                            i2 = i4 + 1;
                            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(i3)), i4, i2, 33);
                            i4 = i2;
                        }
                    } else {
                        String str = lVar.f15812a;
                        if (!TextUtils.isEmpty(str)) {
                            spannableStringBuilder.append((CharSequence) str);
                            i2 = com.xunmeng.pinduoduo.aop_defensor.l.m(str) + i4;
                            String str2 = lVar.b;
                            if (z && !TextUtils.isEmpty(lVar.c)) {
                                str2 = lVar.c;
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(str2, -1)), i4, i2, 33);
                            }
                            int i6 = lVar.d;
                            if (i6 > 0) {
                                if (lVar.r) {
                                    spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.goods.v.a(ScreenUtil.dip2px(i6)), i4, i2, 33);
                                } else {
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(i6)), i4, i2, 33);
                                }
                            } else if (i > 0) {
                                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(i)), i4, i2, 33);
                            }
                            if (lVar.u()) {
                                spannableStringBuilder.setSpan(new StyleSpan(1), i4, i2, 33);
                            }
                            i4 = i2;
                        }
                    }
                }
            }
            return spannableStringBuilder;
        }
        return com.pushsdk.a.d;
    }

    public static CharSequence h(TextView textView, List<com.xunmeng.pinduoduo.goods.entity.l> list, int i, boolean z, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, list, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Integer(i2)}, null, f16200a, true, 8166);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return i(textView, list, i, z, i2, 0);
    }

    public static boolean j(char c) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Character(c)}, null, f16200a, true, 8200);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Character.UnicodeBlock of = Character.UnicodeBlock.of(c);
        return of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || of == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A;
    }

    public static String k(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f16200a, true, 8207);
        if (c.f1422a) {
            return (String) c.b;
        }
        return l(str, com.pushsdk.a.d);
    }

    public static String l(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f16200a, true, 8213);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str;
    }

    public static void m(final TextView textView, final View view, final ao aoVar, final int i) {
        if (!com.android.efix.d.c(new Object[]{textView, view, aoVar, new Integer(i)}, null, f16200a, true, 8223).f1422a && textView != null && view != null) {
            textView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.goods.util.ae.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16201a;

                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    boolean z;
                    com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16201a, false, 8068);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    textView.getViewTreeObserver().removeOnPreDrawListener(this);
                    int lineCount = textView.getLineCount();
                    int i2 = i;
                    if (lineCount > i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        textView.setMaxLines(i2);
                        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                    }
                    ao aoVar2 = aoVar;
                    if (aoVar2 != null) {
                        aoVar2.C(z);
                    }
                    return true;
                }
            });
        }
    }

    public static float d(TextView textView, CharSequence charSequence) {
        AbsoluteSizeSpan[] absoluteSizeSpanArr;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, charSequence}, null, f16200a, true, 8133);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        boolean z = charSequence instanceof SpannedString;
        String str = com.pushsdk.a.d;
        if (z) {
            SpannedString spannedString = (SpannedString) charSequence;
            StringBuilder sb = new StringBuilder(spannedString);
            float textSize = textView.getTextSize();
            int i = 0;
            for (AbsoluteSizeSpan absoluteSizeSpan : (AbsoluteSizeSpan[]) spannedString.getSpans(0, spannedString.length(), AbsoluteSizeSpan.class)) {
                int spanStart = spannedString.getSpanStart(absoluteSizeSpan);
                int spanEnd = spannedString.getSpanEnd(absoluteSizeSpan);
                CharSequence subSequence = spannedString.subSequence(spanStart, spanEnd);
                int size = absoluteSizeSpan.getSize();
                textView.setTextSize(absoluteSizeSpan.getDip() ? 1 : 0, size);
                i = (int) (i + textView.getPaint().measureText(subSequence.toString()));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073FA\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(size), subSequence, Integer.valueOf(i));
                char[] cArr = new char[com.xunmeng.pinduoduo.aop_defensor.l.t(subSequence)];
                Arrays.fill(cArr, ' ');
                sb = sb.replace(spanStart, spanEnd, String.valueOf(cArr));
                Logger.logI("GoodsTextUtils", "[normalString:]" + ((Object) sb), "0");
            }
            for (com.xunmeng.pinduoduo.widget.e eVar : (com.xunmeng.pinduoduo.widget.e[]) spannedString.getSpans(0, spannedString.length(), com.xunmeng.pinduoduo.widget.e.class)) {
                i += eVar.getSize(textView.getPaint(), null, 0, 0, null);
                Logger.logI("GoodsTextUtils", "[CharacterTranslationSpan:]" + i, "0");
            }
            for (com.xunmeng.pinduoduo.widget.o oVar : (com.xunmeng.pinduoduo.widget.o[]) spannedString.getSpans(0, spannedString.length(), com.xunmeng.pinduoduo.widget.o.class)) {
                i += oVar.c;
                Logger.logI("GoodsTextUtils", "[SpacingSpan:]" + i, "0");
            }
            GlideCenterImageSpan[] glideCenterImageSpanArr = (GlideCenterImageSpan[]) spannedString.getSpans(0, spannedString.length(), GlideCenterImageSpan.class);
            if (glideCenterImageSpanArr != null) {
                for (GlideCenterImageSpan glideCenterImageSpan : glideCenterImageSpanArr) {
                    i += glideCenterImageSpan.getSize(textView.getPaint(), null, 0, 0, null);
                    Logger.logI("GoodsTextUtils", "[GlideCenterImageSpan:]" + i, "0");
                }
            }
            textView.setTextSize(0, textSize);
            int measureText = (int) (i + textView.getPaint().measureText(com.xunmeng.pinduoduo.aop_defensor.l.l(sb.toString())));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073FC\u0005\u0007%s", "0", Integer.valueOf(measureText));
            return measureText;
        }
        if (charSequence != null) {
            str = charSequence.toString();
        }
        return com.xunmeng.pinduoduo.util.ak.b(textView, str);
    }

    public static CharSequence i(TextView textView, List<com.xunmeng.pinduoduo.goods.entity.l> list, int i, boolean z, int i2, int i3) {
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        int m;
        int i5 = 0;
        int i6 = 1;
        int i7 = 2;
        int i8 = 3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, list, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Integer(i2), new Integer(i3)}, null, f16200a, true, 8172);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (list == null || list.isEmpty()) {
            return com.pushsdk.a.d;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i9 = 0;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.goods.entity.l lVar = (com.xunmeng.pinduoduo.goods.entity.l) V.next();
            if (lVar != null) {
                int i10 = lVar.g;
                if (i10 != i6 && i10 != 0) {
                    if (i10 == i7) {
                        int i11 = lVar.h;
                        if (i11 > 0) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            m = i9 + 1;
                            spannableStringBuilder2.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(i11)), i9, m, 33);
                            spannableStringBuilder = spannableStringBuilder2;
                        }
                    } else if (i10 == i8 && textView != null) {
                        spannableStringBuilder2.append((CharSequence) "#");
                        int i12 = i9 + 1;
                        spannableStringBuilder = spannableStringBuilder2;
                        com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, lVar.n, ScreenUtil.dip2px(lVar.j), ScreenUtil.dip2px(lVar.i), new RoundedCornersTransformation(textView.getContext(), ScreenUtil.dip2px(lVar.o), i5));
                        eVar.d = i2;
                        spannableStringBuilder.setSpan(eVar, i9, i12, 33);
                        m = i12;
                    } else {
                        int i13 = i9;
                        spannableStringBuilder = spannableStringBuilder2;
                        if (i10 == 4) {
                            long j = lVar.p;
                            long currentTimeMillis = System.currentTimeMillis();
                            boolean z2 = lVar.q;
                            ArrayList arrayList = new ArrayList();
                            String a2 = af.a(DateUtil.getMills(j), currentTimeMillis, z2, true);
                            if (TextUtils.isEmpty(a2)) {
                                if (z2) {
                                    a2 = ImString.getString((int) R.string.goods_detail_text_zero_milli_time);
                                } else {
                                    a2 = ImString.getString((int) R.string.goods_detail_text_zero_time);
                                }
                            }
                            com.xunmeng.pinduoduo.goods.entity.l lVar2 = new com.xunmeng.pinduoduo.goods.entity.l();
                            lVar2.f15812a = a2;
                            if (com.xunmeng.pinduoduo.goods.a.b.l()) {
                                lVar2.d = lVar.d - i3;
                                lVar2.f = lVar.f;
                            } else {
                                lVar2.d = lVar.d;
                            }
                            lVar2.b = lVar.b;
                            arrayList.add(lVar2);
                            spannableStringBuilder.append(e(arrayList));
                            int length = spannableStringBuilder.length();
                            if (z2) {
                                if (length >= 1) {
                                    spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length - 1, length, 17);
                                }
                                if (length >= 4) {
                                    spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length - 4, length - 2, 17);
                                }
                            } else if (length >= 2) {
                                spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length - 2, length, 17);
                            }
                            if (com.xunmeng.pinduoduo.goods.a.b.l()) {
                                i13 = spannableStringBuilder.length();
                            }
                            m = i13;
                            i9 = m;
                            spannableStringBuilder2 = spannableStringBuilder;
                        } else {
                            if (i10 == 5) {
                                spannableStringBuilder.append((CharSequence) "#");
                                m = i13 + 1;
                                int dip2px = ScreenUtil.dip2px(lVar.l);
                                int dip2px2 = ScreenUtil.dip2px(lVar.k);
                                int b = com.xunmeng.pinduoduo.util.r.b(lVar.m, -1);
                                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.goods.v.d(0, 0, dip2px, dip2px2, b, b), i13, m, 33);
                            } else {
                                m = i13;
                            }
                            i9 = m;
                            spannableStringBuilder2 = spannableStringBuilder;
                        }
                    }
                    i9 = m;
                    spannableStringBuilder2 = spannableStringBuilder;
                } else {
                    i4 = i9;
                    spannableStringBuilder = spannableStringBuilder2;
                    String str = lVar.f15812a;
                    if (!TextUtils.isEmpty(str)) {
                        spannableStringBuilder.append((CharSequence) str);
                        m = com.xunmeng.pinduoduo.aop_defensor.l.m(str) + i4;
                        String str2 = lVar.b;
                        if (z && !TextUtils.isEmpty(lVar.c)) {
                            str2 = lVar.c;
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(str2, -1)), i4, m, 33);
                        }
                        int i14 = lVar.d;
                        if (i14 > 0) {
                            if (lVar.r) {
                                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.goods.widget.ay(ScreenUtil.dip2px(i14 - i3), com.xunmeng.pinduoduo.util.r.b(str2, -1)), i4, m, 33);
                            } else {
                                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(i14 - i3)), i4, m, 33);
                            }
                        } else if (i > 0) {
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(i - i3)), i4, m, 33);
                        }
                        if (lVar.u()) {
                            spannableStringBuilder.setSpan(new StyleSpan(1), i4, m, 33);
                            i9 = m;
                            spannableStringBuilder2 = spannableStringBuilder;
                        }
                        i9 = m;
                        spannableStringBuilder2 = spannableStringBuilder;
                    }
                    spannableStringBuilder2 = spannableStringBuilder;
                    i9 = i4;
                }
                i5 = 0;
                i6 = 1;
                i7 = 2;
                i8 = 3;
            }
            i4 = i9;
            spannableStringBuilder = spannableStringBuilder2;
            spannableStringBuilder2 = spannableStringBuilder;
            i9 = i4;
            i5 = 0;
            i6 = 1;
            i7 = 2;
            i8 = 3;
        }
        return spannableStringBuilder2;
    }
}
