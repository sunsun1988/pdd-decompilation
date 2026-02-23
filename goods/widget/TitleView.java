package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TitleView extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16250a;
    private int A;
    private int B;
    private final boolean C;
    private final boolean D;
    private final int E;
    private int d;
    private String e;
    private char[] f;
    private char[] g;
    private TextView h;
    private TextView i;
    private final List<View> j;
    private final List<View> k;
    private final List<View> l;
    private View m;
    private View n;
    private int o;
    private int p;
    private int q;
    private int r;
    private float s;
    private float t;
    private int u;
    private int v;
    private int w;
    private int[] x;
    private final int[] y;
    private final float[] z;

    public TitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void F(Context context, AttributeSet attributeSet) {
        if (com.android.efix.d.c(new Object[]{context, attributeSet}, this, f16250a, false, 8400).f1422a) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dS);
        this.q = Math.max(1, obtainStyledAttributes.getInt(1, 1));
        this.r = Math.max(1, obtainStyledAttributes.getInt(4, 1));
        this.s = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.t = obtainStyledAttributes.getDimensionPixelSize(3, 0);
        obtainStyledAttributes.recycle();
        int i = this.q + this.r;
        this.p = i;
        if (i > 2) {
            this.x = new int[i];
        }
    }

    private int G(int i, int i2, int i3, int i4) {
        int i5 = 1;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, f16250a, false, 8404);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        List<View> O = O(i4);
        if (i3 < 1 || O.isEmpty()) {
            return 0;
        }
        int i6 = this.v;
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(O);
        int i7 = paddingLeft;
        while (V.hasNext()) {
            View view = (View) V.next();
            if (view != null && view.getVisibility() != 8) {
                measureChild(view, i, i2);
                int measuredWidth = view.getMeasuredWidth();
                if (i7 + measuredWidth + paddingRight > i6) {
                    if (i5 >= i3) {
                        break;
                    }
                    i5++;
                    i7 = paddingLeft;
                }
                i7 = (int) (i7 + measuredWidth + this.t);
                N(view, i4);
            }
        }
        return i7 - paddingLeft;
    }

    private Layout J(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{charSequence, new Integer(i), new Integer(i2), textPaint, new Integer(i3)}, this, f16250a, false, 8412);
        if (c.f1422a) {
            return (Layout) c.b;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return StaticLayout.Builder.obtain(charSequence, i, i2, textPaint, i3).build();
        }
        return new StaticLayout(charSequence, i, i2, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void K(int i, int i2, int i3) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, f16250a, false, 8415).f1422a) {
            return;
        }
        List<View> O = O(i3);
        if (O.isEmpty()) {
            return;
        }
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i4 = i2 - i;
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(this.y, 0);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(this.y, 1);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(O);
        while (V.hasNext()) {
            View view = (View) V.next();
            if (view != null && view.getVisibility() != 8) {
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    if (b + measuredWidth + paddingRight > i4 || M(view)) {
                        int i5 = this.o;
                        if (i5 >= this.p) {
                            break;
                        }
                        int i6 = i5 + 1;
                        this.o = i6;
                        this.w = com.xunmeng.pinduoduo.aop_defensor.l.b(this.x, i6 - 1);
                        b2 = (int) (b2 + this.w + this.s);
                        b = paddingLeft;
                    }
                    int i7 = ((this.w - measuredHeight) / 2) + b2;
                    view.layout(b, i7, b + measuredWidth, measuredHeight + i7);
                    b = (int) (b + measuredWidth + this.t);
                    if (L(view)) {
                        break;
                    }
                }
            }
        }
        int[] iArr = this.y;
        iArr[0] = b;
        iArr[1] = b2;
    }

    private void N(View view, int i) {
        if (i != 1) {
            if (i == 2) {
                this.n = view;
                return;
            }
            return;
        }
        this.m = view;
    }

    private List<View> O(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f16250a, false, 8419);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Collections.emptyList();
                }
                return this.l;
            }
            return this.k;
        }
        return this.j;
    }

    private void P(char[] cArr, int i, char[] cArr2, int i2, int i3) {
        if (!com.android.efix.d.c(new Object[]{cArr, new Integer(i), cArr2, new Integer(i2), new Integer(i3)}, this, f16250a, false, 8421).f1422a && i >= 0 && i2 >= 0 && i3 >= 0 && i <= cArr.length - i3 && i2 <= cArr2.length - i3) {
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = i + i4;
                char f = com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, i5);
                int i6 = i2 + i4;
                cArr[i5] = com.xunmeng.pinduoduo.aop_defensor.l.f(cArr2, i6);
                cArr2[i6] = f;
            }
        }
    }

    public void b(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f16250a, false, 8408).f1422a) {
            return;
        }
        this.e = str;
        char[] p = com.xunmeng.pinduoduo.aop_defensor.l.p(str);
        int length = p.length;
        if (i < 0 || i > length || i * 2 < length) {
            i = length;
        }
        this.f = p;
        this.d = i;
        char[] cArr = this.g;
        int i2 = (length - i) + 1;
        if (i2 != cArr.length) {
            cArr = new char[i2];
            this.g = cArr;
        }
        cArr[0] = 8230;
        System.arraycopy(p, i, cArr, 1, i2 - 1);
        this.v = 0;
        if (this.C) {
            this.A = -1;
        }
    }

    public void c(TextView textView, TextView textView2) {
        if (com.android.efix.d.c(new Object[]{textView, textView2}, this, f16250a, false, 8424).f1422a || !this.j.isEmpty()) {
            return;
        }
        this.h = textView;
        this.i = textView2;
        this.j.add(textView);
        this.j.add(textView2);
        addView(textView, -2, -2);
        addView(textView2, -2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16250a, false, 8431);
        if (c.f1422a) {
            return (ViewGroup.LayoutParams) c.b;
        }
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{attributeSet}, this, f16250a, false, 8428);
        if (c.f1422a) {
            return (ViewGroup.LayoutParams) c.b;
        }
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutParams}, this, f16250a, false, 8429);
        if (c.f1422a) {
            return (ViewGroup.LayoutParams) c.b;
        }
        return new a(layoutParams);
    }

    public View getFirstShownSuffixChild() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16250a, false, 8402);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (this.l.isEmpty()) {
            return null;
        }
        return (View) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, f16250a, false, 8414).f1422a) {
            return;
        }
        this.o = 1;
        this.w = com.xunmeng.pinduoduo.aop_defensor.l.b(this.x, 1 - 1);
        this.y[0] = getPaddingLeft();
        this.y[1] = getPaddingTop();
        K(i, i3, 1);
        K(i, i3, 0);
        K(i, i3, 2);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f16250a, false, 8403).f1422a) {
            return;
        }
        int resolveSize = resolveSize(0, i);
        if (resolveSize != this.v) {
            this.v = resolveSize;
            if (this.C && (i3 = this.A) != -1) {
                P(this.f, i3, this.g, 0, this.B);
                this.A = -1;
            }
            I(G(i, i2, this.q, 1), G(i, i2, this.r, 2));
        }
        this.w = 0;
        this.u = getPaddingTop();
        this.o = 1;
        this.y[0] = getPaddingLeft();
        this.y[1] = this.u;
        H(i, i2, 1);
        H(i, i2, 0);
        H(i, i2, 2);
        int i4 = this.w;
        this.x[this.o - 1] = i4;
        setMeasuredDimension(this.v, resolveSize(this.u + i4, i2));
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f16250a, false, 8426).f1422a) {
            return;
        }
        super.onViewAdded(view);
        int i = ((a) view.getLayoutParams()).f16251a;
        if (i == 1) {
            this.k.add(view);
        } else if (i == 2) {
            this.l.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f16250a, false, 8427).f1422a) {
            return;
        }
        super.onViewRemoved(view);
        int i = ((a) view.getLayoutParams()).f16251a;
        if (i == 1) {
            this.k.remove(view);
        } else if (i == 2) {
            this.l.remove(view);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f16251a;

        public a(int i, int i2) {
            super(i, i2);
            this.f16251a = 0;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16251a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dS);
            this.f16251a = obtainStyledAttributes.getInt(0, this.f16251a);
            obtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16251a = 0;
        }
    }

    private void H(int i, int i2, int i3) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, f16250a, false, 8406).f1422a) {
            return;
        }
        List<View> O = O(i3);
        if (O.isEmpty()) {
            return;
        }
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(this.y, 0);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(this.y, 1);
        int i4 = this.v;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(O);
        while (V.hasNext()) {
            View view = (View) V.next();
            if (view != null && view.getVisibility() != 8) {
                measureChild(view, i, i2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    this.w = Math.max(this.w, measuredHeight);
                    if (b + measuredWidth + paddingRight > i4 || M(view)) {
                        int i5 = this.o;
                        if (i5 >= this.p) {
                            break;
                        }
                        int i6 = this.w;
                        float f = this.s;
                        this.u = (int) (this.u + i6 + f);
                        this.x[i5 - 1] = i6;
                        this.w = measuredHeight;
                        this.o = i5 + 1;
                        b = paddingLeft;
                        b2 = (int) (b2 + i6 + f);
                    }
                    b = (int) (b + measuredWidth + this.t);
                    if (L(view)) {
                        break;
                    }
                }
            }
        }
        int[] iArr = this.y;
        iArr[0] = b;
        iArr[1] = b2;
    }

    private void I(int i, int i2) {
        TextView textView;
        int breakText;
        int i3;
        boolean z;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f16250a, false, 8409).f1422a && this.h != null && (textView = this.i) != null) {
            textView.setVisibility(0);
            int paddingLeft = ((this.v - this.E) - getPaddingLeft()) - getPaddingRight();
            float[] fArr = this.z;
            char[] cArr = this.f;
            int length = cArr.length;
            TextPaint paint = this.h.getPaint();
            int i4 = paddingLeft - i;
            if (this.D) {
                Layout J = J(this.e, 0, length, paint, i4);
                int lineVisibleEnd = J.getLineVisibleEnd(0);
                int lineStart = J.getLineStart(1);
                fArr[0] = J.getLineMax(0);
                i3 = lineVisibleEnd;
                breakText = lineStart;
            } else {
                breakText = paint.breakText(cArr, 0, length, i4, fArr);
                i3 = breakText;
            }
            if (i3 == length) {
                View firstShownSuffixChild = getFirstShownSuffixChild();
                if (this.D && !com.xunmeng.pinduoduo.goods.util.ae.j(com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, i3 - 1))) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && firstShownSuffixChild != null && com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0) + this.t + firstShownSuffixChild.getMeasuredWidth() > i4) {
                    this.h.setText(cArr, 0, i3 - 1);
                    this.i.setText(cArr, breakText - 1, 1);
                    return;
                }
                this.h.setText(cArr, 0, i3);
                this.i.setText(cArr, 0, 0);
                this.i.setVisibility(8);
                return;
            }
            TextPaint paint2 = this.i.getPaint();
            float f = paddingLeft - i2;
            int i5 = breakText;
            int i6 = i3;
            int breakText2 = paint2.breakText(cArr, breakText, length - breakText, f, null);
            if (i5 + breakText2 == length) {
                this.h.setText(cArr, 0, i6);
                this.i.setText(cArr, i5, breakText2);
                return;
            }
            char[] cArr2 = this.g;
            int length2 = cArr2.length;
            int i7 = this.d;
            int breakText3 = length2 - paint2.breakText(cArr2, 0, -length2, f, fArr);
            if (breakText3 == 0) {
                this.h.setText(cArr, 0, i6);
                int breakText4 = paint2.breakText(cArr, i5, i7 - i5, f - com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0), null);
                int i8 = i5 + breakText4;
                P(cArr, i8, cArr2, 0, length2);
                this.i.setText(cArr, i5, breakText4 + length2);
                if (this.C) {
                    this.A = i8;
                    this.B = length2;
                    return;
                }
                return;
            }
            this.i.setText(cArr2, breakText3, length2 - breakText3);
            int breakText5 = paint.breakText(cArr, 0, i7, i4 - paint.measureText(cArr2, 0, breakText3), null);
            P(cArr, breakText5, cArr2, 0, breakText3);
            this.h.setText(cArr, 0, breakText5 + breakText3);
            if (this.C) {
                this.A = breakText5;
                this.B = breakText3;
            }
        }
    }

    private boolean L(View view) {
        if (view != this.m && view != this.n) {
            return false;
        }
        return true;
    }

    private boolean M(View view) {
        if (view == this.i) {
            return true;
        }
        return false;
    }

    public TitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = com.pushsdk.a.d;
        this.f = new char[0];
        this.g = new char[0];
        this.j = new ArrayList(2);
        this.k = new ArrayList(2);
        this.l = new ArrayList(2);
        this.x = new int[2];
        this.y = new int[2];
        this.z = new float[1];
        this.A = -1;
        this.B = 0;
        this.C = com.xunmeng.pinduoduo.goods.util.j.B();
        this.D = com.xunmeng.pinduoduo.goods.util.j.A();
        this.E = com.xunmeng.pinduoduo.goods.util.m.m();
        F(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public View getLastShownSuffixChild() {
        return this.n;
    }

    public List<View> getSuffixChildren() {
        return this.l;
    }
}
