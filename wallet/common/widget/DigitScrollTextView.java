package com.xunmeng.pinduoduo.wallet.common.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.widget.e;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DigitScrollTextView extends SafetyPayNumberView {
    private static float p = ScreenUtil.dip2px(22.0f);
    private boolean g;
    private Paint h;
    private float i;
    private float j;
    private float k;
    private boolean l;
    private float m;
    private float n;
    private float o;
    private String q;
    private String r;
    private boolean s;
    private final float[] t;
    private float u;
    private float v;
    private boolean w;
    private long x;
    private final List<e> y;
    private final ValueAnimator z;

    private void B(Canvas canvas) {
        List<e> list = this.y;
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            e eVar = (e) V.next();
            if (eVar != null) {
                int i = eVar.f25680a;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            C(canvas, -1, eVar.d(), 0.0f, eVar.c());
                        }
                    } else {
                        C(canvas, -2, eVar.d() - ScreenUtil.dip2px(3.0f), 0.0f, eVar.c());
                    }
                } else {
                    C(canvas, eVar.f(), eVar.d(), eVar.h(), eVar.c());
                    C(canvas, eVar.e(), eVar.d(), eVar.g(), eVar.c());
                }
            }
        }
    }

    private void C(Canvas canvas, int i, float f, float f2, float f3) {
        Paint paint;
        if (canvas != null && (paint = this.h) != null && i >= -2 && i <= 9) {
            paint.setAlpha((int) (f3 * 255.0f));
            if (i == -1) {
                canvas.drawText(".", f, this.i + f2, this.h);
            } else if (i == -2) {
                float textSize = this.h.getTextSize();
                this.h.setTextSize(p);
                canvas.drawText("¥", f, this.i + f2 + this.n, this.h);
                this.h.setTextSize(textSize);
            } else {
                canvas.drawText(com.pushsdk.a.d + i, f + ((this.j - com.xunmeng.pinduoduo.aop_defensor.l.d(this.t, i)) * 0.5f), this.i + f2, this.h);
            }
        }
    }

    private boolean D(String str, String str2) {
        float g = com.xunmeng.pinduoduo.basekit.commonutil.b.g(str, -1.0f);
        float g2 = com.xunmeng.pinduoduo.basekit.commonutil.b.g(str2, -1.0f);
        boolean z = false;
        if (g < 0.0f || g2 < 0.0f) {
            return false;
        }
        if (g2 > g) {
            z = true;
        }
        this.l = z;
        return true;
    }

    private String[] F(String str, String str2) {
        int indexOf = str.indexOf(46);
        int indexOf2 = str2.indexOf(46);
        if (indexOf >= 0 && indexOf2 >= 0) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            if (indexOf < indexOf2) {
                G(sb, indexOf2 - indexOf);
            } else if (indexOf > indexOf2) {
                G(sb2, indexOf - indexOf2);
            }
            sb.append(str);
            sb2.append(str2);
            if (sb.length() == sb2.length()) {
                return new String[]{sb.toString(), sb2.toString()};
            }
        }
        return null;
    }

    private void G(StringBuilder sb, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, '*');
        sb.append(cArr);
    }

    private boolean H(String str, String str2) {
        String str3;
        String str4;
        String[] F;
        int i;
        float f;
        float f2;
        int i2;
        int E;
        String str5;
        float f3;
        int i3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (TextUtils.isEmpty(str2)) {
            str3 = str;
        } else {
            str3 = str2;
        }
        if (TextUtils.isEmpty(str)) {
            str4 = str3;
        } else {
            str4 = str;
        }
        if (this.y == null || !D(str4, str3) || (F = F(str4, str3)) == null) {
            return false;
        }
        this.y.clear();
        if (Build.VERSION.SDK_INT >= 21) {
            this.z.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        } else {
            this.z.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        e.a aVar = new e.a(this.m, this.l, (this.v - ((this.u + this.k) + ((com.xunmeng.pinduoduo.aop_defensor.l.m(str4) - 1) * this.j))) * 0.5f, (this.v - ((this.u + this.k) + ((com.xunmeng.pinduoduo.aop_defensor.l.m(str3) - 1) * this.j))) * 0.5f);
        String str6 = F[0];
        String str7 = F[1];
        int i4 = -1;
        this.y.add(aVar.m(0.0f, 0.0f).n(-1, -1).l(1.0f, 1.0f).o(1).p());
        char c = '.';
        int indexOf = str6.indexOf(46);
        int i5 = 0;
        int i6 = 0;
        while (i5 < com.xunmeng.pinduoduo.aop_defensor.l.m(str6)) {
            char charAt = str6.charAt(i5);
            char charAt2 = str7.charAt(i5);
            if (charAt == '*') {
                i6--;
                float f8 = i5 * this.j;
                str5 = str3;
                E = E(str7.charAt(i5));
                f3 = this.o;
                i3 = 0;
                i4 = 0;
                f5 = 0.0f;
                f4 = f8;
                f = 0.0f;
            } else if (charAt2 == '*') {
                i6++;
                f = i5 * this.j;
                int E2 = E(str6.charAt(i5));
                f5 = this.o;
                str5 = str3;
                i4 = E2;
                f3 = 0.0f;
                E = 0;
                i3 = 0;
                f4 = 0.0f;
            } else if (charAt == c) {
                f = str4.indexOf(c) * this.j;
                f4 = str3.indexOf(c) * this.j;
                f5 = this.o;
                str5 = str3;
                f3 = f5;
                E = -1;
                i3 = 2;
            } else {
                if (i5 < indexOf) {
                    if (i6 > 0) {
                        f6 = this.j;
                        f = i5 * f6;
                        f7 = i5 - i6;
                    } else {
                        f6 = this.j;
                        f = (i5 + i6) * f6;
                        f7 = i5;
                    }
                    f2 = f7 * f6;
                } else if (i6 > 0) {
                    float f9 = this.j;
                    float f10 = this.k;
                    f2 = ((i2 - i6) * f9) + f10;
                    f = ((i5 - 1) * f9) + f10;
                } else {
                    float f11 = this.j;
                    float f12 = this.k;
                    f = ((i + i6) * f11) + f12;
                    f2 = ((i5 - 1) * f11) + f12;
                }
                int E3 = E(str6.charAt(i5));
                E = E(str7.charAt(i5));
                str5 = str3;
                f3 = this.o;
                i3 = 0;
                i4 = E3;
                f4 = f2;
                f5 = f3;
            }
            List<e> list = this.y;
            String str8 = str4;
            float f13 = this.u;
            list.add(aVar.m(f + f13, f13 + f4).n(i4, E).l(f5, f3).o(i3).p());
            i5++;
            str3 = str5;
            str4 = str8;
            c = '.';
            i4 = -1;
        }
        return true;
    }

    private void I() {
        this.z.removeAllUpdateListeners();
        this.z.cancel();
    }

    private void J() {
        this.z.cancel();
        this.z.setDuration(300L);
        this.z.setStartDelay(this.x);
        this.z.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.b

            /* renamed from: a  reason: collision with root package name */
            private final DigitScrollTextView f25673a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f25673a.d(valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25673a = this;
            }
        });
        this.z.start();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.g) {
            this.g = false;
            TextPaint paint = getPaint();
            this.h = paint;
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            this.i = getBaseline();
            float[] fArr = new float[4];
            this.h.getTextWidths("9999", fArr);
            for (int i = 0; i <= 9; i++) {
                float[] fArr2 = this.t;
                Paint paint2 = this.h;
                fArr2[i] = com.xunmeng.pinduoduo.aop_defensor.h.b(paint2, com.pushsdk.a.d + i);
            }
            this.o = getAlpha();
            this.j = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0);
            this.m = fontMetricsInt.ascent * (-1) * 1.8f;
            this.k = com.xunmeng.pinduoduo.aop_defensor.h.b(this.h, ".");
            this.v = getMeasuredWidth();
            float textSize = this.h.getTextSize();
            this.h.setTextSize(p);
            this.u = com.xunmeng.pinduoduo.aop_defensor.h.b(this.h, "¥");
            this.n = (((fontMetricsInt.top - this.h.getFontMetricsInt().top) + fontMetricsInt.bottom) - this.h.getFontMetricsInt().bottom) + ScreenUtil.dip2px(1.0f);
            this.h.setTextSize(textSize);
            this.w = H(this.r, this.q);
            invalidate();
        } else if (this.w) {
            B(canvas);
        } else {
            A(canvas);
            super.onDraw(canvas);
        }
        if (this.s) {
            this.s = false;
            if (this.w) {
                J();
            }
        }
    }

    public void setTextWithAnim(String str) {
        a(str, 0L);
    }

    public DigitScrollTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = true;
        this.t = new float[10];
        this.y = new LinkedList();
        this.z = ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    public DigitScrollTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = true;
        this.t = new float[10];
        this.y = new LinkedList();
        this.z = ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    private void A(Canvas canvas) {
        String str;
        CharSequence text = getText();
        if (text != null) {
            str = text.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        float b = com.xunmeng.pinduoduo.aop_defensor.h.b(this.h, str);
        float textSize = this.h.getTextSize();
        float dip2px = (((this.v - b) * 0.5f) - this.u) - ScreenUtil.dip2px(3.0f);
        this.h.setTextSize(p);
        canvas.drawText("¥", dip2px, this.i + this.n, this.h);
        this.h.setTextSize(textSize);
    }

    public void a(String str, long j) {
        String str2;
        CharSequence text = getText();
        if (text != null) {
            str2 = text.toString();
        } else {
            str2 = null;
        }
        this.r = str2;
        this.q = str;
        this.x = j;
        setText(str);
        setContentDescription(ImString.getString(R.string.wallet_common_access_money, str));
        if (this.g) {
            this.s = true;
            return;
        }
        boolean H = H(str2, str);
        this.w = H;
        if (H) {
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        if (animatedFraction <= 1.0f) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.y);
            while (V.hasNext()) {
                ((e) V.next()).b(animatedFraction);
            }
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    private int E(char c) {
        return c - '0';
    }

    public void b() {
        I();
    }
}
