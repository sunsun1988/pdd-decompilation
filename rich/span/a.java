package com.xunmeng.pinduoduo.rich.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.span.m;
import com.xunmeng.pinduoduo.ui.widget.IconFontUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends ReplacementSpan {
    private int d;
    private int e;
    private final Map<String, C0810a> f;
    private final List<String> g;

    public a(TextView textView, List<String> list, int i, int i2, int i3, Transformation transformation) {
        this(textView, list, false, 0, 0, i, i2, i3, transformation);
    }

    public void b(String str, Drawable drawable, int i, int i2, int i3, boolean z, int i4, int i5) {
        ColorDrawable colorDrawable;
        if (drawable == null) {
            colorDrawable = new ColorDrawable();
        } else {
            colorDrawable = drawable;
        }
        colorDrawable.setBounds(i3, 0, i3 + i, i2);
        C0810a c0810a = (C0810a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, str);
        if (c0810a == null) {
            c0810a = new C0810a(colorDrawable, i3, i, i2, z, i4, i5);
        } else {
            c0810a.f19958a = colorDrawable;
            c0810a.b = i3;
            c0810a.c = i;
            c0810a.d = i2;
            c0810a.e = z;
            c0810a.f = i4;
            c0810a.g = i5;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, c0810a);
        PLog.logI("AvatarCenterNetImageSpan", "createDrawables key is " + str + ", drawable is " + colorDrawable + ", left is " + i3 + ", width is " + i + ", height is " + i2, "0");
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.rich.span.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0810a {

        /* renamed from: a  reason: collision with root package name */
        public Drawable f19958a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public int f;
        public int g;

        public C0810a(Drawable drawable, int i, int i2, int i3, boolean z, int i4, int i5) {
            this.f19958a = drawable;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = z;
            this.f = i4;
            this.g = i5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(final TextView textView, List<String> list, final boolean z, final int i, final int i2, final int i3, final int i4, int i5, Transformation transformation) {
        String id;
        int i6;
        String str;
        final String str2;
        a aVar = this;
        List<String> list2 = list;
        char c = 0;
        aVar.d = 0;
        aVar.e = 0;
        aVar.f = new HashMap(3);
        aVar.g = list2;
        if (transformation == null) {
            id = "-1";
        } else {
            id = transformation.getId();
        }
        String str3 = id;
        String str4 = "0";
        PLog.logI("AvatarCenterNetImageSpan", "avatarUrls is " + list2 + ",width is " + i3 + ", height is " + i4 + ", offset is " + i5, "0");
        int i7 = 0;
        while (i7 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            final String c2 = aVar.c((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i7), i7);
            final int i8 = i7 * (i3 - i5);
            Drawable e = m.a.f19972a.e(c2, i3, i4, str3);
            if (e == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074FX", str4);
                GlideUtils.Builder with = GlideUtils.with(textView.getContext());
                if (transformation != null) {
                    Transformation[] transformationArr = new Transformation[2];
                    transformationArr[c] = new CenterCrop(textView.getContext());
                    transformationArr[1] = transformation;
                    with.transform(transformationArr);
                } else {
                    Transformation[] transformationArr2 = new Transformation[1];
                    transformationArr2[c] = new CenterCrop(textView.getContext());
                    with.transform(transformationArr2);
                }
                i6 = i7;
                str = str4;
                str2 = str3;
                with.load((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i7)).diskCacheStrategy(DiskCacheStrategy.SOURCE).override(i3, i4).into(new com.bumptech.glide.request.target.h<Drawable>() { // from class: com.xunmeng.pinduoduo.rich.span.a.1
                    @Override // com.bumptech.glide.request.target.Target
                    /* renamed from: k */
                    public void onResourceReady(Drawable drawable, com.bumptech.glide.request.a.e eVar) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074FW", "0");
                        a.this.b(c2, drawable, i3, i4, i8, z, i, i2);
                        m.a.f19972a.f(textView.getContext(), c2, i3, i4, str2, drawable);
                        TextView textView2 = textView;
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, textView2.getText());
                    }
                });
            } else {
                i6 = i7;
                str = str4;
                str2 = str3;
                b(c2, e, i3, i4, i8, z, i, i2);
            }
            i7 = i6 + 1;
            aVar = this;
            list2 = list;
            str4 = str;
            str3 = str2;
            c = 0;
        }
    }

    private void h(Canvas canvas) {
        List<String> list = this.g;
        if (list != null && !list.isEmpty()) {
            for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) - 1; u >= 0; u--) {
                C0810a c0810a = (C0810a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, c((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, u), u));
                if (c0810a == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gm", "0");
                } else {
                    Drawable drawable = c0810a.f19958a;
                    boolean z = c0810a.e;
                    int i = c0810a.f;
                    int i2 = c0810a.g;
                    if (drawable == null) {
                        return;
                    }
                    drawable.setBounds(c0810a.b, 0, c0810a.b + c0810a.c, c0810a.d);
                    drawable.draw(canvas);
                    if (z && com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) - 1 == u) {
                        Rect rect = new Rect(c0810a.b + i, i + 0, (c0810a.b + c0810a.c) - i, c0810a.d - i);
                        Paint paint = new Paint(1);
                        paint.setColor(i2);
                        paint.setStyle(Paint.Style.FILL);
                        paint.setAntiAlias(true);
                        canvas.drawRoundRect(new RectF(rect), c0810a.c / 2.0f, c0810a.c / 2.0f, paint);
                        Drawable commonIconFontDrawable = IconFontUtils.getCommonIconFontDrawable(12.0f, "e6fc", ImString.getString((int) R.color.pdd_res_0x7f060383));
                        if (commonIconFontDrawable != null) {
                            new Paint(1).setStyle(Paint.Style.FILL);
                            int intrinsicWidth = c0810a.b + ((c0810a.c - commonIconFontDrawable.getIntrinsicWidth()) / 2);
                            int intrinsicHeight = (c0810a.d - commonIconFontDrawable.getIntrinsicHeight()) / 2;
                            commonIconFontDrawable.setBounds(intrinsicWidth, intrinsicHeight, commonIconFontDrawable.getIntrinsicWidth() + intrinsicWidth, commonIconFontDrawable.getIntrinsicHeight() + intrinsicHeight);
                            commonIconFontDrawable.draw(canvas);
                        }
                    }
                }
            }
            return;
        }
        PLog.logI("AvatarCenterNetImageSpan", "urls is " + this.g, "0");
    }

    private Drawable i() {
        List<String> list = this.g;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<String> list2 = this.g;
        C0810a c0810a = (C0810a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, c((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, com.xunmeng.pinduoduo.aop_defensor.l.u(list2) - 1), com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) - 1));
        if (c0810a == null) {
            return null;
        }
        return c0810a.f19958a;
    }

    public a a(int i, int i2) {
        this.d = i;
        this.e = i2;
        return this;
    }

    public String c(String str, int i) {
        return str + "index: " + i;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable i6;
        if (i() == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gl", "0");
            return;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = i4;
        float f3 = ((((fontMetrics.bottom + f2) + fontMetrics.top) + f2) / 2.0f) - (i6.getBounds().bottom / 2.0f);
        canvas.save();
        canvas.translate(f + this.d, f3);
        h(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Drawable i3 = i();
        if (i3 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gy", "0");
            return 0;
        }
        Rect bounds = i3.getBounds();
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        if (fontMetricsInt != null) {
            int i4 = fontMetricsInt2.ascent - fontMetricsInt2.top;
            int i5 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int i6 = (bounds.bottom - bounds.top) / 2;
            int i7 = i5 / 4;
            int i8 = i6 - i7;
            int i9 = i4 / 2;
            int i10 = (-(i6 + i7)) - i9;
            fontMetricsInt.ascent = i10;
            fontMetricsInt.top = i10;
            int i11 = i8 - i9;
            fontMetricsInt.bottom = i11;
            fontMetricsInt.descent = i11;
        }
        return bounds.right + this.d + this.e;
    }
}
