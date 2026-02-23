package com.xunmeng.pinduoduo.lego.a;

import android.support.v7.widget.RecyclerView;
import android.util.SparseIntArray;
import android.view.View;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.alibaba.android.vlayout.a.b {
    private static boolean F;
    private static final int aw = View.MeasureSpec.makeMeasureSpec(0, 0);
    private int G;
    private int H;
    private int I;
    private boolean an;
    private boolean ao;
    private b ap;
    private int aq;
    private int ar;
    private float[] as;
    private View[] at;
    private int[] au;
    private int[] av;
    private boolean ax;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    static final class C0697a extends b {
        @Override // com.xunmeng.pinduoduo.lego.a.a.b
        public int b(int i, int i2) {
            return (i - this.d) % i2;
        }

        @Override // com.xunmeng.pinduoduo.lego.a.a.b
        public int a(int i) {
            return 1;
        }

        C0697a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static abstract class b {
        final SparseIntArray c = new SparseIntArray();
        private boolean k = false;
        int d = 0;

        public abstract int a(int i);

        public void h() {
            this.c.clear();
        }

        int i(int i, int i2) {
            if (!this.k) {
                return b(i, i2);
            }
            int i3 = this.c.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int b = b(i, i2);
            this.c.put(i, b);
            return b;
        }

        int j(int i) {
            int size = this.c.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (this.c.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 >= 0 && i4 < this.c.size()) {
                return this.c.keyAt(i4);
            }
            return -1;
        }

        public int b(int i, int i2) {
            int i3;
            int j;
            int a2 = a(i);
            if (a2 == i2) {
                return 0;
            }
            int i4 = this.d;
            if (this.k && this.c.size() > 0 && (j = j(i)) >= 0) {
                int i5 = j + 1;
                i3 = this.c.get(j) + a(j);
                i4 = i5;
            } else {
                i3 = 0;
            }
            while (i4 < i) {
                int a3 = a(i4);
                i3 += a3;
                if (i3 == i2) {
                    i3 = 0;
                } else if (i3 > i2) {
                    i3 = a3;
                }
                i4++;
            }
            if (a2 + i3 > i2) {
                return 0;
            }
            return i3;
        }

        public void e(boolean z) {
            this.k = z;
        }

        public void f(int i) {
            this.d = i;
        }

        public int g() {
            return this.d;
        }
    }

    public a(int i) {
        this(i, -1, -1);
    }

    private void aC(RecyclerView.k kVar, RecyclerView.State state, int i, int i2, boolean z, com.alibaba.android.vlayout.e eVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if (z) {
            i4 = i;
            i3 = 0;
            i5 = 1;
        } else {
            i3 = i - 1;
            i4 = -1;
            i5 = -1;
        }
        if (eVar.getOrientation() == 1 && eVar.p()) {
            i7 = i2 - 1;
            i6 = -1;
        } else {
            i6 = 1;
        }
        while (i3 != i4) {
            int aB = aB(kVar, state, eVar.getPosition(this.at[i3]));
            if (i6 == -1 && aB > 1) {
                this.au[i3] = i7 - (aB - 1);
            } else {
                this.au[i3] = i7;
            }
            i7 += aB * i6;
            i3 += i5;
        }
    }

    private void az() {
        View[] viewArr = this.at;
        if (viewArr == null || viewArr.length != this.G) {
            this.at = new View[this.G];
        }
        int[] iArr = this.au;
        if (iArr == null || iArr.length != this.G) {
            this.au = new int[this.G];
        }
        int[] iArr2 = this.av;
        if (iArr2 == null || iArr2.length != this.G) {
            this.av = new int[this.G];
        }
    }

    public void B(int i) {
        if (i == this.G) {
            return;
        }
        if (i >= 1) {
            this.G = i;
            this.ap.h();
            az();
            return;
        }
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
    }

    public void C(int i) {
        if (i < 0) {
            i = 0;
        }
        this.aq = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0236, code lost:
        if (r0 == com.xunmeng.pinduoduo.aop_defensor.p.b(i().b())) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0238, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x023a, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0256, code lost:
        if (r0 == com.xunmeng.pinduoduo.aop_defensor.p.b(i().b())) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0267, code lost:
        if (r0 == com.xunmeng.pinduoduo.aop_defensor.p.b(i().c())) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0269, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x026b, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0127, code lost:
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0155, code lost:
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0223, code lost:
        if (r0 == com.xunmeng.pinduoduo.aop_defensor.p.b(i().c())) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x026e -> B:71:0x01aa). Please submit an issue!!! */
    @Override // com.alibaba.android.vlayout.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D(android.support.v7.widget.RecyclerView.k r32, android.support.v7.widget.RecyclerView.State r33, com.alibaba.android.vlayout.VirtualLayoutManager.e r34, com.alibaba.android.vlayout.a.h r35, com.alibaba.android.vlayout.e r36) {
        /*
            Method dump skipped, instructions count: 1682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.a.a.D(android.support.v7.widget.RecyclerView$k, android.support.v7.widget.RecyclerView$State, com.alibaba.android.vlayout.VirtualLayoutManager$e, com.alibaba.android.vlayout.a.h, com.alibaba.android.vlayout.e):void");
    }

    public void E(int i) {
        if (i < 0) {
            i = 0;
        }
        this.ar = i;
    }

    @Override // com.alibaba.android.vlayout.c
    public void h(int i, int i2) {
        this.ap.f(i);
        this.ap.h();
    }

    public void z(b bVar) {
        if (bVar != null) {
            bVar.f(this.ap.g());
            this.ap = bVar;
        }
    }

    public a(int i, int i2, int i3, int i4) {
        this.G = 4;
        this.H = 0;
        this.I = 0;
        this.an = true;
        this.ao = false;
        this.ap = new C0697a();
        this.aq = 0;
        this.ar = 0;
        this.as = new float[0];
        this.ax = false;
        B(i);
        this.ap.e(true);
        q(i2);
        C(i3);
        E(i4);
    }

    private int aA(RecyclerView.k kVar, RecyclerView.State state, int i) {
        if (!state.isPreLayout()) {
            return this.ap.i(i, this.G);
        }
        int l = kVar.l(i);
        if (l == -1) {
            return 0;
        }
        return this.ap.i(l, this.G);
    }

    private int aB(RecyclerView.k kVar, RecyclerView.State state, int i) {
        if (!state.isPreLayout()) {
            return this.ap.a(i);
        }
        int l = kVar.l(i);
        if (l == -1) {
            return 0;
        }
        return this.ap.a(l);
    }

    private int ay(int i, int i2, int i3, float f) {
        if (!Float.isNaN(f) && f > 0.0f && i3 > 0) {
            return View.MeasureSpec.makeMeasureSpec((int) ((i3 / f) + 0.5f), 1073741824);
        }
        if (!Float.isNaN(P()) && P() > 0.0f) {
            return View.MeasureSpec.makeMeasureSpec((int) ((i2 / P()) + 0.5f), 1073741824);
        }
        if (i < 0) {
            return aw;
        }
        return View.MeasureSpec.makeMeasureSpec(i, 1073741824);
    }

    @Override // com.alibaba.android.vlayout.a.b
    public void S(com.alibaba.android.vlayout.e eVar) {
        super.S(eVar);
        this.ap.h();
    }

    @Override // com.alibaba.android.vlayout.c
    public void j(RecyclerView.State state, VirtualLayoutManager.a aVar, com.alibaba.android.vlayout.e eVar) {
        if (state.getItemCount() > 0 && !state.isPreLayout()) {
            int i = this.ap.i(aVar.f1288a, this.G);
            if (aVar.c) {
                while (i < this.G - 1 && aVar.f1288a < p.b(i().c())) {
                    aVar.f1288a++;
                    i = this.ap.i(aVar.f1288a, this.G);
                }
            } else {
                while (i > 0 && aVar.f1288a > 0) {
                    aVar.f1288a--;
                    i = this.ap.i(aVar.f1288a, this.G);
                }
            }
            this.ax = true;
        }
    }

    @Override // com.alibaba.android.vlayout.c
    public void v(com.alibaba.android.vlayout.e eVar) {
        super.v(eVar);
        this.ap.h();
    }

    @Override // com.alibaba.android.vlayout.a.j, com.alibaba.android.vlayout.c
    public int y(int i, boolean z, boolean z2, com.alibaba.android.vlayout.e eVar) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getOrientation() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z) {
            if (i == p() - 1) {
                if (z3) {
                    i4 = this.ai;
                    i5 = this.ae;
                } else {
                    i4 = this.ag;
                    i5 = this.ac;
                }
                return i4 + i5;
            }
        } else if (i == 0) {
            if (z3) {
                i2 = -this.ah;
                i3 = this.ad;
            } else {
                i2 = -this.af;
                i3 = this.ab;
            }
            return i2 - i3;
        }
        return super.y(i, z, z2, eVar);
    }

    public void A(boolean z) {
        this.an = z;
    }

    public a(int i, int i2, int i3) {
        this(i, i2, i3, i3);
    }
}
