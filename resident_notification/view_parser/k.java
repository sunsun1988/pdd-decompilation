package com.xunmeng.pinduoduo.resident_notification.view_parser;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.resident_notification.view_parser.i;
import com.xunmeng.pinduoduo.resident_notification.view_parser.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    public static Bitmap a(List<PaintElement> list, JsonElement jsonElement, TemplateStyle templateStyle, boolean z) {
        return b(list, jsonElement, null, templateStyle, z);
    }

    private static boolean o(int i, Map<j.a, i> map, int i2) {
        if (i < i2 && map != null) {
            ArrayList arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList, o.f19701a);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                j.a aVar = (j.a) V.next();
                if (aVar.f19695a < i || aVar.f19695a > i2) {
                    if (aVar.b >= i && aVar.b <= i2) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0058, code lost:
        if (r1 == 176) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int r(int r5, java.lang.String r6, float r7) {
        /*
            r0 = 0
        L1:
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.m(r6)
            if (r5 >= r1) goto L5e
            int r1 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r1 < 0) goto Lc
            goto L5e
        Lc:
            char r1 = r6.charAt(r5)
            r2 = 10
            if (r1 != r2) goto L15
            goto L5b
        L15:
            boolean r1 = com.xunmeng.pinduoduo.resident_notification.view_parser.b.a(r6, r5)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L29
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.m(r6)
            int r1 = r1 + (-1)
            if (r5 >= r1) goto L29
            int r5 = r5 + 1
        L27:
            float r0 = r0 + r2
            goto L5b
        L29:
            char r1 = r6.charAt(r5)
            r3 = 1058162981(0x3f124925, float:0.5714286)
            if (r1 <= 0) goto L56
            r4 = 127(0x7f, float:1.78E-43)
            if (r1 >= r4) goto L56
            r2 = 32
            if (r1 < r2) goto L52
            r2 = 39
            if (r1 == r2) goto L52
            r2 = 44
            if (r1 == r2) goto L52
            r2 = 46
            if (r1 == r2) goto L52
            r2 = 58
            if (r1 == r2) goto L52
            r2 = 59
            if (r1 == r2) goto L52
            r2 = 96
            if (r1 != r2) goto L5a
        L52:
            r1 = 1044381696(0x3e400000, float:0.1875)
            float r0 = r0 + r1
            goto L5b
        L56:
            r4 = 176(0xb0, float:2.47E-43)
            if (r1 != r4) goto L27
        L5a:
            float r0 = r0 + r3
        L5b:
            int r5 = r5 + 1
            goto L1
        L5e:
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.m(r6)
            if (r5 >= r1) goto L72
            int r1 = r5 + (-2)
            boolean r6 = com.xunmeng.pinduoduo.resident_notification.view_parser.b.a(r6, r1)
            if (r6 == 0) goto L72
            int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r6 <= 0) goto L71
            r5 = r1
        L71:
            return r5
        L72:
            int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r6 <= 0) goto L78
            int r5 = r5 + (-1)
        L78:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.resident_notification.view_parser.k.r(int, java.lang.String, float):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
        if (r2 == 176) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static float s(java.lang.String r6) {
        /*
            r0 = 0
            r1 = 0
        L2:
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.m(r6)
            if (r1 >= r2) goto L5a
            char r2 = r6.charAt(r1)
            r3 = 10
            if (r2 != r3) goto L11
            goto L57
        L11:
            boolean r2 = com.xunmeng.pinduoduo.resident_notification.view_parser.b.a(r6, r1)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L25
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.m(r6)
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L25
            int r1 = r1 + 1
        L23:
            float r0 = r0 + r3
            goto L57
        L25:
            char r2 = r6.charAt(r1)
            r4 = 1058162981(0x3f124925, float:0.5714286)
            if (r2 <= 0) goto L52
            r5 = 127(0x7f, float:1.78E-43)
            if (r2 >= r5) goto L52
            r3 = 32
            if (r2 < r3) goto L4e
            r3 = 39
            if (r2 == r3) goto L4e
            r3 = 44
            if (r2 == r3) goto L4e
            r3 = 46
            if (r2 == r3) goto L4e
            r3 = 58
            if (r2 == r3) goto L4e
            r3 = 59
            if (r2 == r3) goto L4e
            r3 = 96
            if (r2 != r3) goto L56
        L4e:
            r2 = 1044381696(0x3e400000, float:0.1875)
            float r0 = r0 + r2
            goto L57
        L52:
            r5 = 176(0xb0, float:2.47E-43)
            if (r2 != r5) goto L23
        L56:
            float r0 = r0 + r4
        L57:
            int r1 = r1 + 1
            goto L2
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.resident_notification.view_parser.k.s(java.lang.String):float");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f19697a;
        public int b;
        public Paint c;

        public a(int i, int i2, Paint paint) {
            this.f19697a = i;
            this.b = i2;
            this.c = paint;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int c(j.a aVar, j.a aVar2) {
        return aVar.f19695a - aVar2.f19695a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int d(a aVar, a aVar2) {
        return aVar2.f19697a - aVar.f19697a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int e(a aVar, a aVar2) {
        return aVar.f19697a - aVar2.f19697a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int f(j.a aVar, j.a aVar2) {
        return aVar.f19695a - aVar2.f19695a;
    }

    private static boolean h(j jVar, Canvas canvas, Map<String, Float> map, Map<String, Float> map2) {
        float v;
        float f;
        String str;
        float f2;
        float q;
        float f3;
        float f4;
        float q2;
        float f5;
        float f6;
        boolean z;
        Map<j.a, i> A;
        float q3;
        j.b bVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074CQ", "0");
        if (TextUtils.isEmpty(jVar.n())) {
            return true;
        }
        Paint paint = new Paint(193);
        try {
            paint.setColor(Color.parseColor(jVar.o()));
        } catch (Exception e) {
            Logger.e("Pdd.ViewParser", "Parse color failed for: %s", e);
        }
        paint.setTextSize(jVar.d);
        if (jVar.y() && (bVar = jVar.f) != null) {
            try {
                paint.setShadowLayer(bVar.f19696a, bVar.b, bVar.c, Color.parseColor(bVar.d()));
            } catch (Exception e2) {
                Logger.e("Pdd.ViewParser", "Parse shadow color failed for: %s", e2);
            }
        }
        float t = t(paint, jVar.u(), jVar.n(), com.xunmeng.pinduoduo.aop_defensor.l.S(GestureAction.ACTION_END, jVar.s()));
        int u = u(jVar.e, t, jVar.n());
        float w = (jVar.w() + (jVar.t() / 2)) - i(jVar.d, u, jVar.e, jVar.t(), paint);
        float v2 = (u * v(paint)) / 2.0f;
        float f7 = w - v2;
        float f8 = (v2 * 2.0f) + f7;
        Float f9 = (Float) com.xunmeng.pinduoduo.aop_defensor.l.h(map, jVar.l());
        if (f9 != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Df\u0005\u0007%s", "0", Float.valueOf(p.d(f9)));
            v = p.d(f9);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dg", "0");
            v = jVar.v();
        }
        String q4 = jVar.q();
        Float f10 = (Float) com.xunmeng.pinduoduo.aop_defensor.l.h(map2, jVar.l());
        if (f10 != null && p.d(f10) > 0.0f) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dh\u0005\u0007%s", "0", Float.valueOf(p.d(f10)));
            f = p.d(f10) - jVar.u();
            q4 = "right";
        } else {
            f = v;
        }
        float u2 = (jVar.u() / 2) + f;
        if (!com.xunmeng.pinduoduo.aop_defensor.l.S("center", q4)) {
            str = "center";
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("right", q4)) {
                if (s(jVar.n()) >= t) {
                    q2 = p(paint, t);
                } else {
                    q2 = q(paint, jVar.n());
                }
                f2 = u2;
                f4 = (jVar.u() + f) - q2;
                f3 = f + jVar.u();
            } else {
                f2 = u2;
                if (s(jVar.n()) >= t) {
                    q = p(paint, t);
                } else {
                    q = q(paint, jVar.n());
                }
                f3 = q + f;
                f4 = f;
            }
        } else {
            if (s(jVar.n()) < t) {
                str = "center";
                q3 = q(paint, jVar.n()) / 2.0f;
            } else {
                q3 = p(paint, t / 2.0f);
                str = "center";
            }
            f3 = q3 + u2;
            f2 = u2;
            f4 = u2 - q3;
        }
        if (jVar.i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dn\u0005\u0007%s\u0005\u0007%s", "0", jVar.m(), Float.valueOf(f3));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, jVar.m(), Float.valueOf(f3));
        }
        if (jVar.j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074DM\u0005\u0007%s\u0005\u0007%s", "0", jVar.k(), Float.valueOf(f4));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map2, jVar.k(), Float.valueOf(f4));
        }
        if (jVar.r().contains("underline")) {
            paint.setUnderlineText(true);
        }
        if (jVar.r().contains("strike")) {
            paint.setStrikeThruText(true);
        }
        if (jVar.r().contains("italic")) {
            paint.setTextSkewX(-0.5f);
        }
        if (jVar.r().contains("bold")) {
            paint.setFakeBoldText(true);
        }
        if (jVar.h()) {
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.FILL);
            f5 = t;
            f6 = f4;
            RectF rectF = new RectF(f4 - 3.0f, ((jVar.d * 5.0f) / 32.0f) + f7, f3 + 3.0f, f8 + ((jVar.d * 7.0f) / 32.0f));
            try {
                String x = jVar.x();
                if (!TextUtils.isEmpty(x)) {
                    paint2.setColor(Color.parseColor(x));
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074DQ", "0");
                }
                canvas.drawRoundRect(rectF, 3.0f, 3.0f, paint2);
            } catch (Exception e3) {
                Logger.e("Pdd.ViewParser", "Draw text background failed for: %s", e3);
                return false;
            }
        } else {
            f5 = t;
            f6 = f4;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.S(GestureAction.ACTION_END, jVar.s()) && !com.xunmeng.pinduoduo.aop_defensor.l.S("none", jVar.p())) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = jVar.g;
        float v3 = v(paint) + f7;
        String n = jVar.n();
        boolean S = com.xunmeng.pinduoduo.aop_defensor.l.S(GestureAction.ACTION_END, jVar.s());
        boolean S2 = com.xunmeng.pinduoduo.aop_defensor.l.S(str, q4);
        boolean i = jVar.i();
        String m = jVar.m();
        boolean S3 = com.xunmeng.pinduoduo.aop_defensor.l.S("right", q4);
        String k = jVar.k();
        if (!z2) {
            A = null;
        } else {
            A = jVar.A();
        }
        return l(f6, v3, f5, 0, u, n, paint, canvas, S, 0, S2, f2, i, m, map, f3, S3, map2, k, z, z2, A);
    }

    private static boolean j(f fVar, Canvas canvas, boolean z) {
        Bitmap c;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Eh", "0");
        Context context = NewBaseApplication.getContext();
        try {
            if (!z) {
                if (fVar.e()) {
                    c = (Bitmap) GlideUtils.with(context).load(fVar.d()).transform(new CenterCrop(context), new com.xunmeng.pinduoduo.glide.d(context, fVar.j())).asBitmap().customBizType("CS").fetch(fVar.g(), fVar.f());
                } else {
                    c = (Bitmap) GlideUtils.with(context).load(fVar.d()).asBitmap().customBizType("CS").fetch(fVar.g(), fVar.f());
                }
            } else {
                c = e.a().c(fVar.d());
                if (fVar.e()) {
                    c = k(c, fVar.g(), fVar.f(), fVar.j());
                }
            }
            if (c == null) {
                return false;
            }
            canvas.drawBitmap(c, new Rect(0, 0, c.getWidth(), c.getHeight()), new RectF(fVar.h(), fVar.i(), fVar.h() + fVar.g(), fVar.i() + fVar.f()), new Paint(5));
            return true;
        } catch (Exception e) {
            Logger.e("Pdd.ViewParser", "Download picture failed for: %s", e);
            return false;
        }
    }

    private static Bitmap k(Bitmap bitmap, int i, int i2, float f) {
        if (bitmap == null) {
            return null;
        }
        float f2 = i;
        Matrix matrix = new Matrix();
        matrix.setScale((f2 * 1.0f) / bitmap.getWidth(), (i2 * 1.0f) / bitmap.getHeight());
        BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        bitmapShader.setLocalMatrix(matrix);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, f2, f2), f, f, paint);
        return createBitmap;
    }

    private static List<a> n(int i, int i2, Paint paint, Paint.Align align, List<j.a> list, Map<j.a, i> map) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            j.a aVar = (j.a) V.next();
            if ((aVar.f19695a >= i && aVar.f19695a <= i2) || (aVar.b >= i && aVar.b <= i2)) {
                Paint paint2 = new Paint(193);
                paint2.setTextSize(paint.getTextSize());
                paint2.setTextAlign(align);
                i.a b = ((i) com.xunmeng.pinduoduo.aop_defensor.l.h(map, aVar)).b();
                try {
                    if (!TextUtils.isEmpty(b.f19694a)) {
                        paint2.setColor(Color.parseColor(b.f19694a));
                    } else {
                        paint2.setColor(paint.getColor());
                    }
                } catch (Exception e) {
                    Logger.e("Pdd.ViewParser", "Parse color failed for: %s", e);
                }
                String str = b.b;
                if (!TextUtils.isEmpty(str)) {
                    if (str.contains("underline")) {
                        paint2.setUnderlineText(true);
                    }
                    if (str.contains("strike")) {
                        paint2.setStrikeThruText(true);
                    }
                    if (str.contains("italic")) {
                        paint2.setTextSkewX(-0.35f);
                    }
                    if (str.contains("bold")) {
                        paint2.setFakeBoldText(true);
                    }
                }
                arrayList.add(new a(Math.max(i, aVar.f19695a), Math.min(i2, aVar.b), paint2));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i3++) {
            if (i < ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i3)).f19697a) {
                arrayList2.add(new a(i, ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i3)).f19697a, paint));
            }
            i = ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i3)).b;
            if (i >= i2) {
                break;
            }
        }
        if (i < i2) {
            arrayList2.add(new a(i, i2, paint));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private static float p(Paint paint, float f) {
        return f * com.xunmeng.pinduoduo.aop_defensor.h.b(paint, "一");
    }

    private static float t(Paint paint, float f, String str, boolean z) {
        if (z) {
            return f / com.xunmeng.pinduoduo.aop_defensor.h.b(paint, "一");
        }
        return (float) Math.ceil(s(str));
    }

    public static Bitmap b(List<PaintElement> list, JsonElement jsonElement, JsonElement jsonElement2, TemplateStyle templateStyle, boolean z) {
        int width = templateStyle.getWidth();
        int height = templateStyle.getHeight();
        if (width > 0 && height > 0) {
            try {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(BitmapFactory.decodeResource(NewBaseApplication.getContext().getResources(), R.drawable.pdd_res_0x7f070346).copy(Bitmap.Config.ARGB_8888, true), width, height, false);
                createScaledBitmap.setHasAlpha(true);
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                Canvas canvas = new Canvas(createScaledBitmap);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                for (PaintElement paintElement : list) {
                    if (!g(paintElement, canvas, jsonElement, z, hashMap, hashMap2, jsonElement2)) {
                        createScaledBitmap.recycle();
                        return null;
                    }
                }
                return createScaledBitmap;
            } catch (Exception e) {
                Logger.e("Pdd.ViewParser", e);
                return null;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074CK", "0");
        return null;
    }

    private static boolean g(PaintElement paintElement, Canvas canvas, JsonElement jsonElement, boolean z, Map<String, Float> map, Map<String, Float> map2, JsonElement jsonElement2) {
        JsonElement params = paintElement.getParams();
        if (params == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074CL", "0");
            return false;
        }
        c cVar = null;
        if (com.xunmeng.pinduoduo.aop_defensor.l.S("Image", paintElement.getType())) {
            cVar = (c) JSONFormatUtils.fromJson(params, f.class);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.S("Text", paintElement.getType())) {
            cVar = (c) JSONFormatUtils.fromJson(params, j.class);
        }
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074CP", "0");
            return false;
        } else if (!com.xunmeng.pinduoduo.resident_notification.view_parser.a.b(jsonElement, cVar, jsonElement2)) {
            return false;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("Image", paintElement.getType()) && (cVar instanceof f)) {
                return j((f) cVar, canvas, z);
            }
            if (!com.xunmeng.pinduoduo.aop_defensor.l.S("Text", paintElement.getType()) || !(cVar instanceof j)) {
                return false;
            }
            return h((j) cVar, canvas, map, map2);
        }
    }

    private static float i(float f, int i, int i2, int i3, Paint paint) {
        float f2;
        float f3 = (((f * 1.327148f) - f) * i) + (((i3 / 3.0f) * (i2 - i)) / i2);
        if (i > 1) {
            f2 = (i - 1) * (paint.getFontMetrics().ascent - paint.getFontMetrics().top) * 1.327148f;
        } else {
            f2 = 0.0f;
        }
        return f3 - f2;
    }

    private static float q(Paint paint, String str) {
        return com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str);
    }

    private static int u(int i, float f, String str) {
        int ceil = (int) Math.ceil(s(str) / f);
        if (ceil <= 0) {
            ceil = 1;
        }
        return Math.min(ceil, i);
    }

    private static float v(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading;
    }

    private static void m(int i, int i2, String str, Map<j.a, i> map, Canvas canvas, Paint.Align align, float f, float f2, float f3, float f4, Paint paint) {
        float f5;
        Paint.Align align2;
        if (map == null) {
            return;
        }
        float q = q(paint, com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, i2));
        if (align == Paint.Align.CENTER) {
            f5 = f4 - (q / 2.0f);
            Paint.Align align3 = Paint.Align.LEFT;
            paint.setTextAlign(align3);
            align2 = align3;
        } else {
            f5 = f2;
            align2 = align;
        }
        float f6 = align2 == Paint.Align.LEFT ? f5 : f3;
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, l.f19698a);
        List<a> n = n(i, i2, paint, align2, arrayList, map);
        if (align2 == Paint.Align.LEFT) {
            Collections.sort(n, m.f19699a);
        } else {
            Collections.sort(n, n.f19700a);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(n);
        float f7 = f6;
        while (V.hasNext()) {
            a aVar = (a) V.next();
            float q2 = q(aVar.c, com.xunmeng.pinduoduo.aop_defensor.i.b(str, aVar.f19697a, aVar.b));
            canvas.drawText(str, aVar.f19697a, aVar.b, f7, f, aVar.c);
            if (align2 != Paint.Align.LEFT) {
                q2 = -q2;
            }
            f7 += q2;
        }
        paint.setTextAlign(align);
    }

    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0225: RETURN  (r17 I:boolean), block:B:81:? */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean l(float r22, float r23, float r24, int r25, int r26, java.lang.String r27, android.graphics.Paint r28, android.graphics.Canvas r29, boolean r30, int r31, boolean r32, float r33, boolean r34, java.lang.String r35, java.util.Map<java.lang.String, java.lang.Float> r36, float r37, boolean r38, java.util.Map<java.lang.String, java.lang.Float> r39, java.lang.String r40, boolean r41, boolean r42, java.util.Map<com.xunmeng.pinduoduo.resident_notification.view_parser.j.a, com.xunmeng.pinduoduo.resident_notification.view_parser.i> r43) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.resident_notification.view_parser.k.l(float, float, float, int, int, java.lang.String, android.graphics.Paint, android.graphics.Canvas, boolean, int, boolean, float, boolean, java.lang.String, java.util.Map, float, boolean, java.util.Map, java.lang.String, boolean, boolean, java.util.Map):boolean");
    }
}
