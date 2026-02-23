package com.xunmeng.pinduoduo.amui.flexibleview.a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a<V extends View> {
    public int[] A;
    public int[] B;
    public int[] C;
    public GradientDrawable D;
    public GradientDrawable E;
    public GradientDrawable F;
    public GradientDrawable G;
    public GradientDrawable H;
    public Drawable I;
    public Drawable J;
    public Drawable K;
    public Drawable L;
    public Drawable M;
    public float O;
    public float P;
    public float Q;

    /* renamed from: a  reason: collision with root package name */
    protected Context f6403a;
    private StateListDrawable aA;
    private boolean aD;
    private boolean aE;
    private boolean aF;
    private boolean aG;
    private boolean aH;
    private boolean aI;
    private boolean aJ;
    private boolean aK;
    private Drawable ay;
    private Drawable az;
    protected V b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int[] y;
    public int[] z;
    public int N = 0;
    public GradientDrawable.Orientation R = GradientDrawable.Orientation.TOP_BOTTOM;
    private int[][] aB = new int[6];
    private float[] aC = new float[8];

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.amui.flexibleview.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0344a {
        private a p;
        private d q;
        private b r;
        private c s;
        private C0345a t;
        private e u;
        private e v;
        private e w;
        private e x;
        private e y;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.amui.flexibleview.a.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        private static class C0345a {

            /* renamed from: a  reason: collision with root package name */
            public float f6404a;
            public float b;
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.amui.flexibleview.a.a$a$b */
        /* loaded from: classes3.dex */
        private static class b {

            /* renamed from: a  reason: collision with root package name */
            public int f6405a;
            public float b;
            public float c;
            public float d;
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.amui.flexibleview.a.a$a$c */
        /* loaded from: classes3.dex */
        private static class c {

            /* renamed from: a  reason: collision with root package name */
            public GradientDrawable.Orientation f6406a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.amui.flexibleview.a.a$a$d */
        /* loaded from: classes3.dex */
        public static class d {

            /* renamed from: a  reason: collision with root package name */
            public float f6407a;
            public float b;
            public float c;
            public float d;
            public float e;

            private d() {
                this.f6407a = -1.0f;
                this.b = 0.0f;
                this.c = 0.0f;
                this.d = 0.0f;
                this.e = 0.0f;
            }
        }

        private e A() {
            if (this.u == null) {
                e eVar = new e();
                eVar.f6408a = this.p.j;
                eVar.b = this.p.o;
                eVar.c = this.p.t;
                eVar.d = this.p.y;
                eVar.e = this.p.I;
                this.u = eVar;
            }
            return this.u;
        }

        private e B() {
            if (this.v == null) {
                e eVar = new e();
                eVar.f6408a = this.p.k;
                eVar.b = this.p.p;
                eVar.c = this.p.u;
                eVar.d = this.p.z;
                eVar.e = this.p.J;
                this.v = eVar;
            }
            return this.v;
        }

        private e C() {
            if (this.y == null) {
                e eVar = new e();
                eVar.f6408a = this.p.n;
                eVar.b = this.p.s;
                eVar.c = this.p.x;
                eVar.d = this.p.C;
                eVar.e = this.p.M;
                this.y = eVar;
            }
            return this.y;
        }

        private d z() {
            if (this.q == null) {
                d dVar = new d();
                this.q = dVar;
                dVar.f6407a = this.p.c;
                this.q.b = this.p.d;
                this.q.c = this.p.e;
                this.q.d = this.p.f;
                this.q.e = this.p.g;
            }
            return this.q;
        }

        public void o() {
            c cVar = this.s;
            if (cVar != null) {
                this.p.R = cVar.f6406a;
            }
            d dVar = this.q;
            if (dVar != null) {
                this.p.c = dVar.f6407a;
                this.p.d = this.q.b;
                this.p.e = this.q.c;
                this.p.f = this.q.d;
                this.p.g = this.q.e;
            }
            b bVar = this.r;
            if (bVar != null) {
                this.p.N = bVar.f6405a;
                this.p.O = this.r.b;
                this.p.P = this.r.c;
                this.p.Q = this.r.d;
            }
            C0345a c0345a = this.t;
            if (c0345a != null) {
                this.p.h = c0345a.f6404a;
                this.p.i = this.t.b;
            }
            boolean z = false;
            if (this.u != null) {
                if (this.p.D == null || this.u.e != this.p.I || (this.u.d != null && Build.VERSION.SDK_INT < 16)) {
                    z = true;
                }
                this.p.at(this.u);
            }
            if (this.v != null) {
                if (this.p.E == null || this.v.e != this.p.J || (this.v.d != null && Build.VERSION.SDK_INT < 16)) {
                    z = true;
                }
                this.p.au(this.v);
            }
            if (this.w != null) {
                if (this.p.F == null || this.w.e != this.p.K || (this.w.d != null && Build.VERSION.SDK_INT < 16)) {
                    z = true;
                }
                this.p.av(this.w);
            }
            if (this.x != null) {
                if (this.p.G == null || this.x.e != this.p.L || (this.x.d != null && Build.VERSION.SDK_INT < 16)) {
                    z = true;
                }
                this.p.aw(this.x);
            }
            if (this.y != null) {
                if (this.p.H == null || this.y.e != this.p.M || (this.y.d != null && Build.VERSION.SDK_INT < 16)) {
                    z = true;
                }
                this.p.ax(this.y);
            }
            if (this.q != null) {
                this.p.ao(true);
            }
            if (this.r != null) {
                this.p.ar();
            }
            if (this.t != null) {
                this.p.ah(true);
            }
            if (z) {
                this.p.Y();
            }
            this.p.Z();
        }

        private C0344a(a aVar) {
            this.p = aVar;
        }

        public C0344a a(float f) {
            z().f6407a = f;
            return this;
        }

        public C0344a b(float f) {
            z().f6407a = -1.0f;
            z().b = f;
            return this;
        }

        public C0344a c(float f) {
            z().f6407a = -1.0f;
            z().c = f;
            return this;
        }

        public C0344a d(float f) {
            z().f6407a = -1.0f;
            z().d = f;
            return this;
        }

        public C0344a e(float f) {
            z().f6407a = -1.0f;
            z().e = f;
            return this;
        }

        public C0344a f(int i) {
            A().c = i;
            A().d = null;
            return this;
        }

        public C0344a g(int[] iArr) {
            A().c = 0;
            A().d = iArr;
            return this;
        }

        public C0344a h(int i) {
            A().b = i;
            return this;
        }

        public C0344a i(int i) {
            A().f6408a = i;
            return this;
        }

        public C0344a j(int i) {
            B().c = i;
            B().d = null;
            return this;
        }

        public C0344a k(int i) {
            B().b = i;
            return this;
        }

        public C0344a l(int i) {
            B().f6408a = i;
            return this;
        }

        public C0344a m(int i) {
            C().c = i;
            C().d = null;
            return this;
        }

        public C0344a n(int i) {
            C().b = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.amui.flexibleview.a.a$a$e */
        /* loaded from: classes3.dex */
        public static class e {

            /* renamed from: a  reason: collision with root package name */
            public int f6408a;
            public int b;
            public int c;
            public int[] d;
            public Drawable e;

            private e() {
            }
        }
    }

    private Object[] aU(TypedArray typedArray, int i) {
        Drawable drawable;
        int i2;
        int i3;
        int resourceId = typedArray.getResourceId(i, 0);
        int[] iArr = null;
        if (resourceId == 0) {
            i2 = typedArray.getColor(i, 0);
        } else {
            String resourceTypeName = this.f6403a.getResources().getResourceTypeName(resourceId);
            if (l.R("array", resourceTypeName)) {
                String[] stringArray = this.f6403a.getResources().getStringArray(resourceId);
                int[] intArray = this.f6403a.getResources().getIntArray(resourceId);
                int min = Math.min(intArray.length, stringArray.length);
                int[] iArr2 = new int[min];
                for (int i4 = 0; i4 < min; i4++) {
                    String str = stringArray[i4];
                    int b = l.b(intArray, i4);
                    if (!TextUtils.isEmpty(str)) {
                        b = h.a(str);
                    }
                    iArr2[i4] = b;
                }
                drawable = null;
                iArr = iArr2;
                i2 = 0;
                i3 = 2;
            } else if (l.R("color", resourceTypeName)) {
                i2 = typedArray.getColor(i, 0);
            } else if (!l.R("mipmap", resourceTypeName) && !l.R("drawable", resourceTypeName)) {
                drawable = null;
                i2 = 0;
                i3 = 1;
            } else {
                drawable = typedArray.getDrawable(i);
                i2 = 0;
                i3 = 3;
            }
            return new Object[]{Integer.valueOf(i3), Integer.valueOf(i2), iArr, drawable};
        }
        drawable = null;
        i3 = 1;
        return new Object[]{Integer.valueOf(i3), Integer.valueOf(i2), iArr, drawable};
    }

    private void aL(Context context, AttributeSet attributeSet) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (context != null && attributeSet != null) {
            TypedArray obtainStyledAttributes = this.b.getContext().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.aI);
            this.c = obtainStyledAttributes.getDimensionPixelSize(6, -1);
            boolean z8 = false;
            this.d = obtainStyledAttributes.getDimensionPixelSize(3, 0);
            this.e = obtainStyledAttributes.getDimensionPixelSize(9, 0);
            this.f = obtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.g = obtainStyledAttributes.getDimensionPixelSize(2, 0);
            this.h = obtainStyledAttributes.getDimensionPixelSize(21, 0);
            this.i = obtainStyledAttributes.getDimensionPixelSize(20, 0);
            this.j = obtainStyledAttributes.getDimensionPixelSize(23, 0);
            this.k = obtainStyledAttributes.getDimensionPixelSize(24, 0);
            this.l = obtainStyledAttributes.getDimensionPixelSize(26, 0);
            this.m = obtainStyledAttributes.getDimensionPixelSize(22, 0);
            this.n = obtainStyledAttributes.getDimensionPixelSize(25, 0);
            this.o = obtainStyledAttributes.getColor(16, 0);
            this.p = obtainStyledAttributes.getColor(17, 0);
            this.q = obtainStyledAttributes.getColor(19, 0);
            this.r = obtainStyledAttributes.getColor(15, 0);
            this.s = obtainStyledAttributes.getColor(18, 0);
            Object[] aU = aU(obtainStyledAttributes, 5);
            this.t = p.b((Integer) aU[1]);
            this.y = (int[]) aU[2];
            this.I = (Drawable) aU[3];
            Object[] aU2 = aU(obtainStyledAttributes, 4);
            this.u = p.b((Integer) aU2[1]);
            this.z = (int[]) aU2[2];
            this.J = (Drawable) aU2[3];
            Object[] aU3 = aU(obtainStyledAttributes, 1);
            this.v = p.b((Integer) aU3[1]);
            this.A = (int[]) aU3[2];
            this.K = (Drawable) aU3[3];
            Object[] aU4 = aU(obtainStyledAttributes, 7);
            this.w = p.b((Integer) aU4[1]);
            this.B = (int[]) aU4[2];
            this.L = (Drawable) aU4[3];
            Object[] aU5 = aU(obtainStyledAttributes, 0);
            this.x = p.b((Integer) aU5[1]);
            this.C = (int[]) aU5[2];
            this.M = (Drawable) aU5[3];
            this.N = obtainStyledAttributes.getInt(14, 0);
            this.R = aT(obtainStyledAttributes);
            this.O = obtainStyledAttributes.getDimensionPixelSize(13, -1);
            this.P = obtainStyledAttributes.getFloat(10, 0.5f);
            this.Q = obtainStyledAttributes.getFloat(11, 0.5f);
            obtainStyledAttributes.recycle();
            if (this.p != 0) {
                z = true;
            } else {
                z = false;
            }
            this.aD = z;
            if (this.q != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.aE = z2;
            if (this.r != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.aF = z3;
            if (this.s != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.aG = z4;
            if (this.k != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.aH = z5;
            if (this.l != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.aI = z6;
            if (this.m != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.aJ = z7;
            if (this.n != 0) {
                z8 = true;
            }
            this.aK = z8;
            aM();
            return;
        }
        aM();
    }

    private void aM() {
        this.ay = this.b.getBackground();
        int[] iArr = this.y;
        if (iArr != null && iArr.length > 0) {
            this.D = aW(this.D, iArr);
        } else {
            int i = this.t;
            if (i != 0) {
                this.D = aX(this.D, i);
            }
        }
        int[] iArr2 = this.z;
        if (iArr2 != null && iArr2.length > 0) {
            this.E = aW(this.E, iArr2);
        } else {
            int i2 = this.u;
            if (i2 != 0) {
                this.E = aX(this.E, i2);
            }
        }
        int[] iArr3 = this.A;
        if (iArr3 != null && iArr3.length > 0) {
            this.F = aW(this.F, iArr3);
        } else {
            int i3 = this.v;
            if (i3 != 0) {
                this.F = aX(this.F, i3);
            }
        }
        int[] iArr4 = this.B;
        if (iArr4 != null && iArr4.length > 0) {
            this.G = aW(this.G, iArr4);
        } else {
            int i4 = this.w;
            if (i4 != 0) {
                this.G = aX(this.G, i4);
            }
        }
        int[] iArr5 = this.C;
        if (iArr5 != null && iArr5.length > 0) {
            this.H = aW(this.H, iArr5);
        } else {
            int i5 = this.x;
            if (i5 != 0) {
                this.H = aX(this.H, i5);
            }
        }
        int[][] iArr6 = this.aB;
        int[] iArr7 = new int[1];
        iArr7[0] = -16842910;
        iArr6[0] = iArr7;
        int[] iArr8 = new int[1];
        iArr8[0] = 16842908;
        iArr6[1] = iArr8;
        int[] iArr9 = new int[1];
        iArr9[0] = 16842919;
        iArr6[2] = iArr9;
        int[] iArr10 = new int[1];
        iArr10[0] = 16842912;
        iArr6[3] = iArr10;
        int[] iArr11 = new int[1];
        iArr11[0] = 16842913;
        iArr6[4] = iArr11;
        int[] iArr12 = new int[1];
        iArr12[0] = 16842910;
        iArr6[5] = iArr12;
        if (!this.aH && this.E != null) {
            this.k = this.j;
        }
        if (!this.aI && this.F != null) {
            this.l = this.j;
        }
        if (!this.aJ && this.G != null) {
            this.m = this.j;
        }
        if (!this.aK && this.H != null) {
            this.n = this.j;
        }
        if (!this.aD && this.E != null) {
            this.p = this.o;
        }
        if (!this.aE && this.F != null) {
            this.q = this.o;
        }
        if (!this.aF && this.G != null) {
            this.r = this.o;
        }
        if (!this.aG && this.H != null) {
            this.s = this.o;
        }
        ar();
        ah(true);
        ao(true);
        Y();
        Z();
    }

    private void aN() {
        boolean z;
        GradientDrawable gradientDrawable = this.D;
        if (gradientDrawable == null) {
            z = true;
        } else {
            z = false;
        }
        this.D = aY(gradientDrawable, this.j, this.o, this.h, this.i);
        if (z) {
            Y();
        }
        Z();
    }

    private void aO(boolean z) {
        boolean z2;
        GradientDrawable gradientDrawable = this.E;
        if (gradientDrawable == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.E = aY(gradientDrawable, this.k, this.p, this.h, this.i);
        if (!z) {
            if (z2) {
                aS(true);
                Y();
            }
            Z();
        }
    }

    private void aP(boolean z) {
        boolean z2;
        GradientDrawable gradientDrawable = this.F;
        if (gradientDrawable == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.F = aY(gradientDrawable, this.l, this.q, this.h, this.i);
        if (!z) {
            if (z2) {
                aS(true);
                Y();
            }
            Z();
        }
    }

    private void aQ(boolean z) {
        boolean z2;
        GradientDrawable gradientDrawable = this.G;
        if (gradientDrawable == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.G = aY(gradientDrawable, this.m, this.r, this.h, this.i);
        if (!z) {
            if (z2) {
                aS(true);
                Y();
            }
            Z();
        }
    }

    private void aR(boolean z) {
        boolean z2;
        GradientDrawable gradientDrawable = this.H;
        if (gradientDrawable == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.H = aY(gradientDrawable, this.n, this.s, this.h, this.i);
        if (!z) {
            if (z2) {
                aS(true);
                Y();
            }
            Z();
        }
    }

    private void aS(boolean z) {
        GradientDrawable gradientDrawable = this.D;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadii(this.aC);
        }
        GradientDrawable gradientDrawable2 = this.E;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setCornerRadii(this.aC);
        }
        GradientDrawable gradientDrawable3 = this.F;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setCornerRadii(this.aC);
        }
        GradientDrawable gradientDrawable4 = this.G;
        if (gradientDrawable4 != null) {
            gradientDrawable4.setCornerRadii(this.aC);
        }
        GradientDrawable gradientDrawable5 = this.H;
        if (gradientDrawable5 != null) {
            gradientDrawable5.setCornerRadii(this.aC);
        }
        if (!z) {
            Z();
        }
    }

    private GradientDrawable.Orientation aT(TypedArray typedArray) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        switch (typedArray.getInt(12, 0)) {
            case 0:
                return GradientDrawable.Orientation.TOP_BOTTOM;
            case 1:
                return GradientDrawable.Orientation.TR_BL;
            case 2:
                return GradientDrawable.Orientation.RIGHT_LEFT;
            case 3:
                return GradientDrawable.Orientation.BR_TL;
            case 4:
                return GradientDrawable.Orientation.BOTTOM_TOP;
            case 5:
                return GradientDrawable.Orientation.BL_TR;
            case 6:
                return GradientDrawable.Orientation.LEFT_RIGHT;
            case 7:
                return GradientDrawable.Orientation.TL_BR;
            default:
                return orientation;
        }
    }

    private void aV(int[] iArr, Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = this.aA;
        if (stateListDrawable == null) {
            return;
        }
        if (drawable == null) {
            drawable = drawable2;
        }
        if (drawable != null) {
            stateListDrawable.addState(iArr, drawable);
        }
    }

    private GradientDrawable aW(GradientDrawable gradientDrawable, int[] iArr) {
        if (gradientDrawable == null) {
            gradientDrawable = new GradientDrawable();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            gradientDrawable.setOrientation(this.R);
            gradientDrawable.setColors(iArr);
            return gradientDrawable;
        }
        return new GradientDrawable(this.R, iArr);
    }

    private GradientDrawable aX(GradientDrawable gradientDrawable, int i) {
        if (gradientDrawable == null) {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private GradientDrawable aY(GradientDrawable gradientDrawable, int i, int i2, float f, float f2) {
        if (gradientDrawable == null && i > 0 && i2 != 0) {
            gradientDrawable = new GradientDrawable();
        }
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(i, i2, f, f2);
        }
        return gradientDrawable;
    }

    public a S(int i, int i2, int i3, int i4, int i5) {
        this.t = i;
        this.u = i2;
        this.v = i3;
        this.w = i4;
        this.x = i5;
        this.D = aX(this.D, i);
        this.E = aX(this.E, this.u);
        this.F = aX(this.F, this.v);
        this.G = aX(this.G, this.w);
        this.H = aX(this.H, this.x);
        Y();
        Z();
        return this;
    }

    public a T(int i) {
        boolean z;
        this.t = i;
        GradientDrawable gradientDrawable = this.D;
        if (gradientDrawable == null) {
            z = true;
        } else {
            z = false;
        }
        GradientDrawable aX = aX(gradientDrawable, i);
        this.D = aX;
        if (z) {
            aX.setCornerRadii(this.aC);
            Y();
        }
        Z();
        return this;
    }

    public a U(int[] iArr) {
        boolean z;
        this.y = iArr;
        if (this.D != null && Build.VERSION.SDK_INT >= 16) {
            z = false;
        } else {
            z = true;
        }
        GradientDrawable aW = aW(this.D, this.y);
        this.D = aW;
        if (z) {
            GradientDrawable aY = aY(aW, this.j, this.o, this.h, this.i);
            this.D = aY;
            if (aY != null) {
                aY.setCornerRadii(this.aC);
                this.D.setGradientType(this.N);
                this.D.setGradientRadius(this.O);
                this.D.setGradientCenter(this.P, this.Q);
            }
            Y();
        }
        Z();
        return this;
    }

    public a V(int i) {
        boolean z;
        this.u = i;
        GradientDrawable gradientDrawable = this.E;
        if (gradientDrawable == null) {
            z = true;
        } else {
            z = false;
        }
        GradientDrawable aX = aX(gradientDrawable, i);
        this.E = aX;
        if (z) {
            aX.setCornerRadii(this.aC);
            Y();
        }
        Z();
        return this;
    }

    public a W(int i) {
        boolean z;
        this.v = i;
        GradientDrawable gradientDrawable = this.F;
        if (gradientDrawable == null) {
            z = true;
        } else {
            z = false;
        }
        GradientDrawable aX = aX(gradientDrawable, i);
        this.F = aX;
        if (z) {
            aX.setCornerRadii(this.aC);
            Y();
        }
        Z();
        return this;
    }

    public a X(int i) {
        boolean z;
        this.x = i;
        GradientDrawable gradientDrawable = this.H;
        if (gradientDrawable == null) {
            z = true;
        } else {
            z = false;
        }
        GradientDrawable aX = aX(gradientDrawable, i);
        this.H = aX;
        if (z) {
            aX.setCornerRadii(this.aC);
            Y();
        }
        Z();
        return this;
    }

    public void Y() {
        this.aA = new StateListDrawable();
        aV(this.aB[0], this.K, this.F);
        aV(this.aB[1], this.J, this.E);
        aV(this.aB[2], this.J, this.E);
        aV(this.aB[3], this.L, this.G);
        aV(this.aB[4], this.M, this.H);
        aV(this.aB[5], this.I, this.D);
    }

    public void Z() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7 = true;
        if (this.t == 0 && this.v == 0 && this.u == 0 && this.w == 0 && this.x == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.y == null && this.A == null && this.z == null && this.B == null && this.C == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.I == null && this.J == null && this.K == null && this.L == null && this.M == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z && z2 && z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.h == 0.0f && this.i == 0.0f && this.j == 0 && this.k == 0 && this.l == 0 && this.m == 0 && this.n == 0 && this.o == 0 && this.p == 0 && this.q == 0 && this.r == 0 && this.s == 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (this.c == -1.0f && this.d == 0.0f && this.e == 0.0f && this.f == 0.0f && this.g == 0.0f) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!z4 && !z6 && !z5) {
            z7 = false;
        }
        if (!z7) {
            this.az = this.ay;
        } else {
            this.az = this.aA;
        }
        if (Build.VERSION.SDK_INT < 16) {
            this.b.setBackgroundDrawable(this.az);
        } else {
            this.b.setBackground(this.az);
        }
    }

    public a aa(int i) {
        this.j = i;
        if (!this.aH && this.E != null) {
            this.k = i;
            aO(true);
        }
        if (!this.aI && this.F != null) {
            this.l = this.j;
            aP(true);
        }
        if (!this.aJ && this.G != null) {
            this.m = this.j;
            aQ(true);
        }
        if (!this.aK && this.H != null) {
            this.n = this.j;
            aR(true);
        }
        aN();
        return this;
    }

    public a ab(int i) {
        this.o = i;
        if (!this.aD && this.E != null) {
            this.p = i;
            aO(true);
        }
        if (!this.aE && this.F != null) {
            this.q = this.o;
            aP(true);
        }
        if (!this.aF && this.G != null) {
            this.r = this.o;
            aQ(true);
        }
        if (!this.aG && this.H != null) {
            this.s = this.o;
            aR(true);
        }
        aN();
        return this;
    }

    public a ac(int i) {
        this.k = i;
        this.aH = true;
        aO(false);
        return this;
    }

    public a ad(int i) {
        this.p = i;
        this.aD = true;
        aO(false);
        return this;
    }

    public a ae(int i) {
        this.n = i;
        this.aK = true;
        aQ(false);
        return this;
    }

    public a af(int i) {
        this.q = i;
        this.aE = true;
        aP(false);
        return this;
    }

    public a ag(int i, int i2, int i3, int i4, int i5) {
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = i5;
        this.aH = true;
        this.aI = true;
        this.aJ = true;
        this.aK = true;
        ah(false);
        return this;
    }

    public void ah(boolean z) {
        this.D = aY(this.D, this.j, this.o, this.h, this.i);
        this.E = aY(this.E, this.k, this.p, this.h, this.i);
        this.F = aY(this.F, this.l, this.q, this.h, this.i);
        this.G = aY(this.G, this.m, this.r, this.h, this.i);
        this.H = aY(this.H, this.n, this.s, this.h, this.i);
        if (!z) {
            Z();
        }
    }

    public void ai(float f) {
        this.c = f;
        ao(false);
    }

    public a aj(float f) {
        this.c = -1.0f;
        this.d = f;
        ao(false);
        return this;
    }

    public a ak(float f) {
        this.c = -1.0f;
        this.e = f;
        ao(false);
        return this;
    }

    public a al(float f) {
        this.c = -1.0f;
        this.g = f;
        ao(false);
        return this;
    }

    public a am(float f) {
        this.c = -1.0f;
        this.f = f;
        ao(false);
        return this;
    }

    public a an(float f, float f2, float f3, float f4) {
        this.c = -1.0f;
        this.d = f;
        this.e = f2;
        this.g = f3;
        this.f = f4;
        ao(false);
        return this;
    }

    public void ao(boolean z) {
        float f = this.c;
        if (f >= 0.0f) {
            float[] fArr = this.aC;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
        } else {
            float[] fArr2 = this.aC;
            float f2 = this.d;
            fArr2[0] = f2;
            fArr2[1] = f2;
            float f3 = this.e;
            fArr2[2] = f3;
            fArr2[3] = f3;
            float f4 = this.g;
            fArr2[4] = f4;
            fArr2[5] = f4;
            float f5 = this.f;
            fArr2[6] = f5;
            fArr2[7] = f5;
        }
        aS(z);
    }

    public a ap(int i) {
        this.N = i;
        ar();
        Z();
        return this;
    }

    public a aq(GradientDrawable.Orientation orientation) {
        this.R = orientation;
        ar();
        Z();
        return this;
    }

    public void ar() {
        GradientDrawable gradientDrawable = this.D;
        if (gradientDrawable != null) {
            gradientDrawable.setGradientType(this.N);
            this.D.setGradientRadius(this.O);
            this.D.setGradientCenter(this.P, this.Q);
        }
        GradientDrawable gradientDrawable2 = this.E;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setGradientType(this.N);
            this.E.setGradientRadius(this.O);
            this.E.setGradientCenter(this.P, this.Q);
        }
        GradientDrawable gradientDrawable3 = this.F;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setGradientType(this.N);
            this.F.setGradientRadius(this.O);
            this.F.setGradientCenter(this.P, this.Q);
        }
        GradientDrawable gradientDrawable4 = this.G;
        if (gradientDrawable4 != null) {
            gradientDrawable4.setGradientType(this.N);
            this.G.setGradientRadius(this.O);
            this.G.setGradientCenter(this.P, this.Q);
        }
        GradientDrawable gradientDrawable5 = this.H;
        if (gradientDrawable5 != null) {
            gradientDrawable5.setGradientType(this.N);
            this.H.setGradientRadius(this.O);
            this.H.setGradientCenter(this.P, this.Q);
        }
    }

    public C0344a as() {
        return new C0344a();
    }

    public void at(C0344a.e eVar) {
        this.j = eVar.f6408a;
        this.o = eVar.b;
        this.t = eVar.c;
        this.y = eVar.d;
        this.I = eVar.e;
        int[] iArr = this.y;
        if (iArr != null && iArr.length > 0) {
            this.D = aW(this.D, iArr);
        } else {
            this.D = aX(this.D, this.t);
        }
        this.D.setCornerRadii(this.aC);
        this.D.setGradientType(this.N);
        this.D.setGradientRadius(this.O);
        this.D.setGradientCenter(this.P, this.Q);
        this.D.setStroke(this.j, this.o, this.h, this.i);
    }

    public void au(C0344a.e eVar) {
        this.k = eVar.f6408a;
        this.p = eVar.b;
        this.u = eVar.c;
        this.z = eVar.d;
        this.J = eVar.e;
        if (this.k > 0) {
            this.aH = true;
        }
        if (this.p > 0) {
            this.aD = true;
        }
        int[] iArr = this.z;
        if (iArr != null && iArr.length > 0) {
            this.E = aW(this.E, iArr);
        } else {
            this.E = aX(this.E, this.u);
        }
        this.E.setCornerRadii(this.aC);
        this.E.setGradientType(this.N);
        this.E.setGradientRadius(this.O);
        this.E.setGradientCenter(this.P, this.Q);
        this.E.setStroke(this.k, this.p, this.h, this.i);
    }

    public void av(C0344a.e eVar) {
        this.l = eVar.f6408a;
        this.q = eVar.b;
        this.v = eVar.c;
        this.A = eVar.d;
        this.K = eVar.e;
        if (this.l > 0) {
            this.aI = true;
        }
        if (this.q > 0) {
            this.aE = true;
        }
        int[] iArr = this.A;
        if (iArr != null && iArr.length > 0) {
            this.F = aW(this.F, iArr);
        } else {
            this.F = aX(this.F, this.v);
        }
        this.F.setCornerRadii(this.aC);
        this.F.setGradientType(this.N);
        this.F.setGradientRadius(this.O);
        this.F.setGradientCenter(this.P, this.Q);
        this.F.setStroke(this.l, this.q, this.h, this.i);
    }

    public void aw(C0344a.e eVar) {
        this.m = eVar.f6408a;
        this.r = eVar.b;
        this.w = eVar.c;
        this.B = eVar.d;
        this.L = eVar.e;
        if (this.m > 0) {
            this.aJ = true;
        }
        if (this.r > 0) {
            this.aF = true;
        }
        int[] iArr = this.B;
        if (iArr != null && iArr.length > 0) {
            this.G = aW(this.G, iArr);
        } else {
            this.G = aX(this.G, this.w);
        }
        this.G.setCornerRadii(this.aC);
        this.G.setGradientType(this.N);
        this.G.setGradientRadius(this.O);
        this.G.setGradientCenter(this.P, this.Q);
        this.G.setStroke(this.m, this.r, this.h, this.i);
    }

    public void ax(C0344a.e eVar) {
        this.n = eVar.f6408a;
        this.s = eVar.b;
        this.x = eVar.c;
        this.C = eVar.d;
        this.M = eVar.e;
        if (this.n > 0) {
            this.aK = true;
        }
        if (this.s > 0) {
            this.aG = true;
        }
        int[] iArr = this.C;
        if (iArr != null && iArr.length > 0) {
            this.H = aW(this.H, iArr);
        } else {
            this.H = aX(this.H, this.x);
        }
        this.H.setCornerRadii(this.aC);
        this.H.setGradientType(this.N);
        this.H.setGradientRadius(this.O);
        this.H.setGradientCenter(this.P, this.Q);
        this.H.setStroke(this.n, this.s, this.h, this.i);
    }

    public a(Context context, V v, AttributeSet attributeSet) {
        this.b = v;
        this.f6403a = context;
        aL(context, attributeSet);
    }
}
