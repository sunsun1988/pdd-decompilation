package com.xunmeng.pinduoduo.express.view.bottomsheet;

import android.content.Context;
import android.support.v4.view.j;
import android.support.v4.view.t;
import android.support.v4.widget.p;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final Interpolator L = new Interpolator() { // from class: com.xunmeng.pinduoduo.express.view.bottomsheet.b.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private float[] A;
    private int[] B;
    private int[] C;
    private int[] D;
    private int E;
    private VelocityTracker F;
    private float G;
    private p H;
    private final a I;
    private boolean J;
    private final ViewGroup K;

    /* renamed from: a  reason: collision with root package name */
    public int f14825a;
    public int b;
    public float d;
    public int e;
    public int f;
    public View g;
    private float[] x;
    private float[] y;
    private float[] z;
    public int c = -1;
    private final Runnable M = new Runnable() { // from class: com.xunmeng.pinduoduo.express.view.bottomsheet.b.2
        @Override // java.lang.Runnable
        public void run() {
            b.this.p(0);
        }
    };

    private int P(int i, int i2, int i3) {
        int abs;
        if (i == 0) {
            return 0;
        }
        ViewGroup viewGroup = this.K;
        int width = viewGroup != null ? viewGroup.getWidth() : 0;
        float f = width / 2;
        float S = f + (S(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs2 = Math.abs(i2);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(S / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    private void T(float f, float f2) {
        this.J = true;
        this.I.f(this.g, f, f2);
        this.J = false;
        if (this.f14825a == 1) {
            p(0);
        }
    }

    private void ab(float f, float f2, int i) {
        int i2 = ac(f, f2, i, 1) ? 1 : 0;
        if (ac(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (ac(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (ac(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.C;
            if (iArr != null) {
                iArr[i] = iArr[i] | i2;
            }
            this.I.k(i2, i);
        }
    }

    private boolean ad(View view, float f, float f2) {
        boolean z;
        boolean z2;
        if (view == null) {
            return false;
        }
        if (this.I.m(view) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.I.g(view) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.b) : z2 && Math.abs(f2) > ((float) this.b);
        }
        int i = this.b;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    public void k() {
        this.c = -1;
        U();
        VelocityTracker velocityTracker = this.F;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.F = null;
        }
    }

    public boolean v(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    private boolean N(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        View view = this.g;
        if (view != null) {
            i5 = view.getLeft();
        } else {
            i5 = 0;
        }
        View view2 = this.g;
        if (view2 != null) {
            i6 = view2.getTop();
        } else {
            i6 = 0;
        }
        int i7 = i - i5;
        int i8 = i2 - i6;
        if (i7 == 0 && i8 == 0) {
            p pVar = this.H;
            if (pVar != null) {
                pVar.j();
            }
            p(0);
            return false;
        }
        int O = O(this.g, i7, i8, i3, i4);
        p pVar2 = this.H;
        if (pVar2 != null) {
            pVar2.i(i5, i6, i7, i8, O);
        }
        p(2);
        return true;
    }

    private int O(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int Q = Q(i3, (int) this.d, (int) this.G);
        int Q2 = Q(i4, (int) this.d, (int) this.G);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(Q);
        int abs4 = Math.abs(Q2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (Q != 0) {
            f = abs3;
            f2 = i5;
        } else {
            f = abs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (Q2 != 0) {
            f3 = abs4;
            f4 = i5;
        } else {
            f3 = abs2;
            f4 = i6;
        }
        return (int) ((P(i, Q, this.I.m(view)) * f5) + (P(i2, Q2, this.I.g(view)) * (f3 / f4)));
    }

    private float S(float f) {
        double d;
        Double.isNaN(f - 0.5f);
        return (float) Math.sin((float) (d * 0.4712389167638204d));
    }

    private void U() {
        float[] fArr = this.x;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        float[] fArr2 = this.y;
        if (fArr2 != null) {
            Arrays.fill(fArr2, 0.0f);
        }
        float[] fArr3 = this.z;
        if (fArr3 != null) {
            Arrays.fill(fArr3, 0.0f);
        }
        float[] fArr4 = this.A;
        if (fArr4 != null) {
            Arrays.fill(fArr4, 0.0f);
        }
        int[] iArr = this.B;
        if (iArr != null) {
            Arrays.fill(iArr, 0);
        }
        int[] iArr2 = this.C;
        if (iArr2 != null) {
            Arrays.fill(iArr2, 0);
        }
        int[] iArr3 = this.D;
        if (iArr3 != null) {
            Arrays.fill(iArr3, 0);
        }
        this.E = 0;
    }

    private boolean W(int i) {
        float[] fArr = this.x;
        if (fArr != null && fArr.length > i) {
            return true;
        }
        return false;
    }

    private boolean X(int i) {
        float[] fArr = this.y;
        if (fArr != null && fArr.length > i) {
            return true;
        }
        return false;
    }

    private void Y(int i) {
        float[] fArr = this.x;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.y;
                if (fArr6 != null) {
                    System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                }
                float[] fArr7 = this.z;
                if (fArr7 != null) {
                    System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                }
                float[] fArr8 = this.A;
                if (fArr8 != null) {
                    System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                }
                int[] iArr4 = this.B;
                if (iArr4 != null) {
                    System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                }
                int[] iArr5 = this.C;
                if (iArr5 != null) {
                    System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                }
                int[] iArr6 = this.D;
                if (iArr6 != null) {
                    System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
                }
            }
            this.x = fArr2;
            this.y = fArr3;
            this.z = fArr4;
            this.A = fArr5;
            this.B = iArr;
            this.C = iArr2;
            this.D = iArr3;
        }
    }

    private void ae() {
        VelocityTracker velocityTracker = this.F;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.G);
        }
        T(R(t.a(this.F, this.c), this.d, this.G), R(t.b(this.F, this.c), this.d, this.G));
    }

    private void af(int i, int i2, int i3, int i4) {
        int i5;
        View view = this.g;
        int i6 = 0;
        if (view != null) {
            i5 = view.getLeft();
        } else {
            i5 = 0;
        }
        View view2 = this.g;
        if (view2 != null) {
            i6 = view2.getTop();
        }
        if (i3 != 0) {
            i = this.I.n(this.g, i, i3);
            this.g.offsetLeftAndRight(i - i5);
        }
        int i7 = i;
        if (i4 != 0) {
            i2 = this.I.h(this.g, i2, i4);
            this.g.offsetTopAndBottom(i2 - i6);
        }
        int i8 = i2;
        if (i3 != 0 || i4 != 0) {
            this.I.e(this.g, i7, i8, i7 - i5, i8 - i6);
        }
    }

    private int ag(int i, int i2) {
        int i3;
        ViewGroup viewGroup = this.K;
        if (viewGroup != null && i < viewGroup.getLeft() + this.e) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        ViewGroup viewGroup2 = this.K;
        if (viewGroup2 != null && i2 < viewGroup2.getTop() + this.e) {
            i3 |= 4;
        }
        ViewGroup viewGroup3 = this.K;
        if (viewGroup3 != null && i > viewGroup3.getRight() - this.e) {
            i3 |= 2;
        }
        ViewGroup viewGroup4 = this.K;
        if (viewGroup4 != null && i2 > viewGroup4.getBottom() - this.e) {
            return i3 | 8;
        }
        return i3;
    }

    public static b h(ViewGroup viewGroup, Interpolator interpolator, a aVar) {
        return new b(viewGroup.getContext(), viewGroup, interpolator, aVar);
    }

    public boolean m(View view, int i, int i2) {
        this.g = view;
        this.c = -1;
        return N(i, i2, 0, 0);
    }

    public boolean n(int i, int i2) {
        if (this.J) {
            VelocityTracker velocityTracker = this.F;
            if (velocityTracker != null) {
                return N(i, i2, (int) t.a(velocityTracker, this.c), (int) t.b(this.F, this.c));
            }
            return false;
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public boolean o(boolean z) {
        boolean z2;
        if (this.g == null) {
            return false;
        }
        if (this.f14825a == 2) {
            p pVar = this.H;
            if (pVar != null) {
                z2 = pVar.h();
            } else {
                z2 = false;
            }
            int d = this.H.d();
            int e = this.H.e();
            int left = d - this.g.getLeft();
            int top = e - this.g.getTop();
            if (!z2 && top != 0) {
                this.g.offsetTopAndBottom(top);
                return true;
            }
            if (left != 0) {
                this.g.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.g.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.I.e(this.g, d, e, left, top);
            }
            if (z2 && d == this.H.f() && e == this.H.g()) {
                this.H.j();
                z2 = this.H.c();
            }
            if (!z2) {
                if (z) {
                    if (this.K != null) {
                        ThreadPool.getInstance().postTaskWithView(this.K, ThreadBiz.Search, "ParentView#SetIdleRunnable", this.M);
                    }
                } else {
                    p(0);
                }
            }
        }
        if (this.f14825a != 2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(int i) {
        if (this.f14825a != i) {
            this.f14825a = i;
            this.I.c(i);
            if (this.f14825a == 0) {
                this.g = null;
            }
        }
    }

    boolean q(View view, int i) {
        if (view == this.g && this.c == i) {
            return true;
        }
        if (view != null && this.I.b(view, i)) {
            this.c = i;
            j(view, i);
            return true;
        }
        return false;
    }

    public boolean t() {
        if (this.f14825a == 1) {
            return true;
        }
        return false;
    }

    public boolean u(int i, int i2) {
        return v(this.g, i, i2);
    }

    public View w(int i, int i2) {
        int i3;
        ViewGroup viewGroup = this.K;
        if (viewGroup != null) {
            i3 = viewGroup.getChildCount();
        } else {
            i3 = 0;
        }
        while (true) {
            i3--;
            View view = null;
            if (i3 < 0) {
                return null;
            }
            ViewGroup viewGroup2 = this.K;
            if (viewGroup2 != null) {
                view = viewGroup2.getChildAt(this.I.l(i3));
            }
            if (i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom()) {
                return view;
            }
        }
    }

    private b(Context context, ViewGroup viewGroup, Interpolator interpolator, a aVar) {
        if (viewGroup != null) {
            if (aVar != null) {
                this.K = viewGroup;
                this.I = aVar;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                this.e = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.b = viewConfiguration.getScaledTouchSlop();
                this.G = viewConfiguration.getScaledMaximumFlingVelocity();
                this.d = viewConfiguration.getScaledMinimumFlingVelocity();
                this.H = p.b(context, interpolator == null ? L : interpolator);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    private int Q(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        if (abs > i3) {
            if (i <= 0) {
                return -i3;
            }
            return i3;
        }
        return i;
    }

    private float R(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        if (abs > f3) {
            if (f <= 0.0f) {
                return -f3;
            }
            return f3;
        }
        return f;
    }

    private void V(int i) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        if (W(i) && (fArr3 = this.x) != null) {
            fArr3[i] = 0.0f;
        }
        if (X(i) && (fArr2 = this.y) != null) {
            fArr2[i] = 0.0f;
        }
        float[] fArr4 = this.z;
        if (fArr4 != null && (fArr = this.A) != null && fArr4.length > i && fArr.length > i) {
            fArr4[i] = 0.0f;
            fArr[i] = 0.0f;
        }
        int[] iArr = this.B;
        if (iArr != null && iArr.length > i) {
            iArr[i] = 0;
        }
        int[] iArr2 = this.C;
        if (iArr2 != null && iArr2.length > i) {
            iArr2[i] = 0;
        }
        int[] iArr3 = this.D;
        if (iArr3 != null && iArr3.length > i) {
            iArr3[i] = 0;
        }
        this.E = ((1 << i) ^ (-1)) & this.E;
    }

    private void Z(float f, float f2, int i) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        Y(i);
        if (W(i) && (fArr2 = this.x) != null && (fArr3 = this.z) != null) {
            fArr3[i] = f;
            fArr2[i] = f;
        }
        if (X(i) && (fArr = this.y) != null) {
            this.A[i] = f2;
            fArr[i] = f2;
        }
        int[] iArr = this.B;
        if (iArr != null) {
            iArr[i] = ag((int) f, (int) f2);
        }
        this.E |= 1 << i;
    }

    private void aa(MotionEvent motionEvent) {
        float[] fArr;
        int g = j.g(motionEvent);
        for (int i = 0; i < g; i++) {
            int d = j.d(motionEvent, i);
            float e = j.e(motionEvent, i);
            float f = j.f(motionEvent, i);
            float[] fArr2 = this.z;
            if (fArr2 != null && (fArr = this.A) != null && fArr2.length > d && fArr.length > d) {
                fArr2[d] = e;
                fArr[d] = f;
            }
        }
    }

    private boolean ac(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        int[] iArr = this.B;
        if ((iArr != null && iArr.length > i && (iArr[i] & i2) != i2) || (this.f & i2) == 0) {
            return false;
        }
        int[] iArr2 = this.D;
        if (iArr2 != null && iArr2.length > i && (iArr2[i] & i2) == i2) {
            return false;
        }
        int[] iArr3 = this.C;
        if (iArr3 != null && iArr3.length > i && (iArr3[i] & i2) == i2) {
            return false;
        }
        int i3 = this.b;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs < abs2 * 0.5f && this.I.j(i2)) {
            int[] iArr4 = this.D;
            iArr4[i] = iArr4[i] | i2;
            return false;
        }
        int[] iArr5 = this.C;
        if (iArr5 == null || (iArr5[i] & i2) != 0 || abs <= this.b) {
            return false;
        }
        return true;
    }

    public static b i(ViewGroup viewGroup, float f, Interpolator interpolator, a aVar) {
        b h = h(viewGroup, interpolator, aVar);
        h.b = (int) (h.b * (1.0f / f));
        return h;
    }

    public void j(View view, int i) {
        if (view.getParent() == this.K) {
            this.g = view;
            this.c = i;
            this.I.d(view, i);
            p(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.K + ")");
    }

    public void l() {
        int i;
        int i2;
        k();
        if (this.f14825a == 2) {
            p pVar = this.H;
            if (pVar != null) {
                i = pVar.d();
            } else {
                i = 0;
            }
            p pVar2 = this.H;
            if (pVar2 != null) {
                i2 = pVar2.e();
            } else {
                i2 = 0;
            }
            p pVar3 = this.H;
            if (pVar3 != null) {
                pVar3.j();
            }
            int d = this.H.d();
            int e = this.H.e();
            this.I.e(this.g, d, e, d - i, e - i2);
        }
        p(0);
    }

    public boolean r(MotionEvent motionEvent) {
        int i;
        View w;
        int i2;
        int a2 = j.a(motionEvent);
        int b = j.b(motionEvent);
        if (a2 == 0) {
            k();
        }
        if (this.F == null) {
            this.F = VelocityTracker.obtain();
        }
        this.F.addMovement(motionEvent);
        if (a2 != 0) {
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3) {
                        if (a2 != 5) {
                            if (a2 == 6) {
                                V(j.d(motionEvent, b));
                            }
                        } else {
                            int d = j.d(motionEvent, b);
                            float e = j.e(motionEvent, b);
                            float f = j.f(motionEvent, b);
                            Z(e, f, d);
                            int i3 = this.f14825a;
                            if (i3 == 0) {
                                int[] iArr = this.B;
                                if (iArr != null) {
                                    i2 = iArr[d];
                                } else {
                                    i2 = 0;
                                }
                                int i4 = this.f;
                                if ((i2 & i4) != 0) {
                                    this.I.i(i2 & i4, d);
                                }
                            } else if (i3 == 2 && (w = w((int) e, (int) f)) == this.g) {
                                q(w, d);
                            }
                        }
                    }
                } else {
                    int g = j.g(motionEvent);
                    for (int i5 = 0; i5 < g && this.x != null && this.y != null; i5++) {
                        int d2 = j.d(motionEvent, i5);
                        if (d2 < this.x.length && d2 < this.y.length) {
                            float e2 = j.e(motionEvent, i5);
                            float f2 = j.f(motionEvent, i5);
                            float f3 = e2 - this.x[d2];
                            float f4 = f2 - this.y[d2];
                            ab(f3, f4, d2);
                            if (this.f14825a == 1) {
                                break;
                            }
                            View w2 = w((int) this.x[d2], (int) this.y[d2]);
                            if (w2 != null && ad(w2, f3, f4) && q(w2, d2)) {
                                break;
                            }
                        }
                    }
                    aa(motionEvent);
                }
            }
            k();
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int d3 = j.d(motionEvent, 0);
            Z(x, y, d3);
            View w3 = w((int) x, (int) y);
            if (w3 == this.g && this.f14825a == 2) {
                q(w3, d3);
            }
            int[] iArr2 = this.B;
            if (iArr2 != null) {
                i = iArr2[d3];
            } else {
                i = 0;
            }
            int i6 = this.f;
            if ((i & i6) != 0) {
                this.I.i(i & i6, d3);
            }
        }
        if (this.f14825a != 1) {
            return false;
        }
        return true;
    }

    public void s(MotionEvent motionEvent) {
        float[] fArr;
        int i;
        int i2;
        int a2 = j.a(motionEvent);
        int b = j.b(motionEvent);
        if (a2 == 0) {
            k();
        }
        if (this.F == null) {
            this.F = VelocityTracker.obtain();
        }
        this.F.addMovement(motionEvent);
        int i3 = 0;
        if (a2 != 0) {
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3) {
                        if (a2 != 5) {
                            if (a2 == 6) {
                                int d = j.d(motionEvent, b);
                                if (this.f14825a == 1 && d == this.c) {
                                    int g = j.g(motionEvent);
                                    while (true) {
                                        if (i3 < g) {
                                            int d2 = j.d(motionEvent, i3);
                                            if (d2 != this.c) {
                                                View w = w((int) j.e(motionEvent, i3), (int) j.f(motionEvent, i3));
                                                View view = this.g;
                                                if (w == view && q(view, d2)) {
                                                    i2 = this.c;
                                                    break;
                                                }
                                            }
                                            i3++;
                                        } else {
                                            i2 = -1;
                                            break;
                                        }
                                    }
                                    if (i2 == -1) {
                                        ae();
                                    }
                                }
                                V(d);
                                return;
                            }
                            return;
                        }
                        int d3 = j.d(motionEvent, b);
                        float e = j.e(motionEvent, b);
                        float f = j.f(motionEvent, b);
                        Z(e, f, d3);
                        if (this.f14825a == 0) {
                            q(w((int) e, (int) f), d3);
                            int[] iArr = this.B;
                            if (iArr != null) {
                                i3 = iArr[d3];
                            }
                            int i4 = this.f;
                            if ((i3 & i4) != 0) {
                                this.I.i(i4 & i3, d3);
                                return;
                            }
                            return;
                        } else if (u((int) e, (int) f)) {
                            q(this.g, d3);
                            return;
                        } else {
                            return;
                        }
                    }
                    if (this.f14825a == 1) {
                        T(0.0f, 0.0f);
                    }
                    k();
                    return;
                } else if (this.f14825a == 1) {
                    int c = j.c(motionEvent, this.c);
                    float e2 = j.e(motionEvent, c);
                    float f2 = j.f(motionEvent, c);
                    float[] fArr2 = this.A;
                    if (fArr2 != null && (fArr = this.z) != null && (i = this.c) != -1 && i < fArr2.length && i < fArr.length) {
                        int i5 = (int) (e2 - fArr[i]);
                        int i6 = (int) (f2 - fArr2[i]);
                        View view2 = this.g;
                        if (view2 != null) {
                            af(view2.getLeft() + i5, this.g.getTop() + i6, i5, i6);
                        }
                        aa(motionEvent);
                        return;
                    }
                    return;
                } else {
                    int g2 = j.g(motionEvent);
                    while (i3 < g2 && this.y != null && this.x != null) {
                        int d4 = j.d(motionEvent, i3);
                        if (d4 < this.x.length && d4 < this.y.length) {
                            float e3 = j.e(motionEvent, i3);
                            float f3 = j.f(motionEvent, i3);
                            float f4 = e3 - this.x[d4];
                            float f5 = f3 - this.y[d4];
                            ab(f4, f5, d4);
                            if (this.f14825a != 1) {
                                View w2 = w((int) this.x[d4], (int) this.y[d4]);
                                if (ad(w2, f4, f5) && q(w2, d4)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i3++;
                    }
                    aa(motionEvent);
                    return;
                }
            }
            if (this.f14825a == 1) {
                ae();
            }
            k();
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int d5 = j.d(motionEvent, 0);
        View w3 = w((int) x, (int) y);
        Z(x, y, d5);
        q(w3, d5);
        int[] iArr2 = this.B;
        if (iArr2 != null) {
            i3 = iArr2[d5];
        }
        int i7 = this.f;
        if ((i3 & i7) != 0) {
            this.I.i(i7 & i3, d5);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static abstract class a {
        public abstract boolean b(View view, int i);

        public void c(int i) {
        }

        public int g(View view) {
            return 0;
        }

        public boolean j(int i) {
            return false;
        }

        public int l(int i) {
            return i;
        }

        public int m(View view) {
            return 0;
        }

        public void e(View view, int i, int i2, int i3, int i4) {
        }

        public void d(View view, int i) {
        }

        public void i(int i, int i2) {
        }

        public void k(int i, int i2) {
        }

        public void f(View view, float f, float f2) {
        }

        public int h(View view, int i, int i2) {
            return 0;
        }

        public int n(View view, int i, int i2) {
            return 0;
        }
    }
}
