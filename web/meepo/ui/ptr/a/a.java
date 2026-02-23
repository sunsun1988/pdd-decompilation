package com.xunmeng.pinduoduo.web.meepo.ui.ptr.a;

import android.graphics.PointF;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private float O;
    private float P;
    private int S;

    /* renamed from: a  reason: collision with root package name */
    protected int f26053a = 0;
    private PointF N = new PointF();
    private int Q = 0;
    private int R = 0;
    private int T = 0;
    private float U = 0.0f;
    private float V = 0.0f;
    private float W = 0.0f;
    private float X = 0.0f;
    private float Y = 1.2f;
    public float b = 1.7f;
    private boolean Z = false;
    public int c = -1;
    private int aa = 0;

    public void f() {
        this.Z = false;
        this.U = 0.0f;
        this.V = 0.0f;
        this.W = 0.0f;
        this.X = 0.0f;
    }

    public void n(float f, float f2) {
        this.Z = true;
        this.T = this.Q;
        this.N.set(f, f2);
        this.U = f;
        this.V = f2;
    }

    public boolean A() {
        if (this.R == 0 && y()) {
            return true;
        }
        return false;
    }

    public boolean B() {
        if (this.R != 0 && E()) {
            return true;
        }
        return false;
    }

    public boolean C() {
        if (this.Q >= l()) {
            return true;
        }
        return false;
    }

    public boolean D() {
        if (this.Q != this.T) {
            return true;
        }
        return false;
    }

    public boolean E() {
        if (this.Q == 0) {
            return true;
        }
        return false;
    }

    public boolean F() {
        if (this.R < l() && this.Q >= l()) {
            return true;
        }
        return false;
    }

    public boolean G() {
        int i = this.R;
        int i2 = this.S;
        if (i < i2 && this.Q >= i2) {
            return true;
        }
        return false;
    }

    public boolean H() {
        if (this.Q > I()) {
            return true;
        }
        return false;
    }

    public int I() {
        int i = this.c;
        if (i < 0) {
            return this.S;
        }
        return i;
    }

    public boolean J(int i) {
        if (this.Q == i) {
            return true;
        }
        return false;
    }

    public boolean K(int i) {
        if (i < 0) {
            return true;
        }
        return false;
    }

    public float L() {
        return this.W - this.U;
    }

    public float M() {
        return this.X - this.V;
    }

    public void g() {
        this.aa = this.Q;
    }

    public boolean h() {
        if (this.Q >= this.aa) {
            return true;
        }
        return false;
    }

    protected void i(float f, float f2, float f3, float f4) {
        p(f3, f4 / this.b);
    }

    public void j(float f) {
        this.Y = f;
        this.f26053a = (int) (this.S * f);
    }

    public void m(int i) {
        this.Y = (this.S * 1.0f) / i;
        this.f26053a = i;
    }

    public final void o(float f, float f2) {
        i(f, f2, f - this.N.x, f2 - this.N.y);
        this.N.set(f, f2);
        this.W = f;
        this.X = f2;
    }

    protected void p(float f, float f2) {
        this.O = f;
        this.P = f2;
    }

    public final void t(int i) {
        int i2 = this.Q;
        this.R = i2;
        this.Q = i;
        u(i, i2);
    }

    public void v(int i) {
        this.S = i;
        w();
    }

    protected void w() {
        this.f26053a = (int) (this.Y * this.S);
    }

    public void x(a aVar) {
        this.Q = aVar.Q;
        this.R = aVar.R;
        this.S = aVar.S;
    }

    public boolean y() {
        if (this.Q > 0) {
            return true;
        }
        return false;
    }

    public boolean z() {
        if (this.Q < 0) {
            return true;
        }
        return false;
    }

    protected void u(int i, int i2) {
    }

    public boolean d() {
        return this.Z;
    }

    public float e() {
        return this.b;
    }

    public float k() {
        return this.Y;
    }

    public int l() {
        return this.f26053a;
    }

    public float q() {
        return this.P;
    }

    public int r() {
        return this.R;
    }

    public int s() {
        return this.Q;
    }
}
