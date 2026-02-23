package com.xunmeng.pinduoduo.lego.a;

import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.android.vlayout.a.h;
import com.alibaba.android.vlayout.a.j;
import com.alibaba.android.vlayout.a.k;
import com.alibaba.android.vlayout.a.o;
import com.alibaba.android.vlayout.g;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends o {
    private int E;
    private boolean F;
    private int G;
    private View H;
    private boolean I;
    private boolean an;
    private o.a ao;

    public d() {
        this(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ap(com.alibaba.android.vlayout.g r3, android.support.v7.widget.RecyclerView.k r4, int r5, int r6, com.alibaba.android.vlayout.e r7) {
        /*
            r2 = this;
            boolean r4 = com.alibaba.android.vlayout.VirtualLayoutManager.s
            android.view.View r4 = r2.H
            if (r4 == 0) goto L8f
            boolean r4 = r2.F
            r5 = 1
            if (r4 == 0) goto L4d
            int r4 = r7.getChildCount()
            int r4 = r4 - r5
        L10:
            if (r4 < 0) goto L8f
            android.view.View r6 = r7.getChildAt(r4)
            int r0 = r7.getPosition(r6)
            int r1 = r2.E
            if (r0 >= r1) goto L4a
            int r3 = r3.e(r6)
            com.alibaba.android.vlayout.c r4 = r7.r(r0)
            boolean r6 = r4 instanceof com.alibaba.android.vlayout.a.k
            if (r6 == 0) goto L32
            com.alibaba.android.vlayout.a.k r4 = (com.alibaba.android.vlayout.a.k) r4
            int r4 = r4.B(r7)
        L30:
            int r3 = r3 + r4
            goto L3e
        L32:
            boolean r6 = r4 instanceof com.alibaba.android.vlayout.a.j
            if (r6 == 0) goto L3e
            com.alibaba.android.vlayout.a.j r4 = (com.alibaba.android.vlayout.a.j) r4
            int r6 = r4.ai
            int r3 = r3 + r6
            int r4 = r4.ae
            goto L30
        L3e:
            int r4 = r2.G
            com.alibaba.android.vlayout.a.e r6 = r2.z
            int r6 = r6.b
            int r4 = r4 + r6
            if (r3 < r4) goto L8f
            r2.I = r5
            goto L8f
        L4a:
            int r4 = r4 + (-1)
            goto L10
        L4d:
            r4 = 0
        L4e:
            int r6 = r7.getChildCount()
            if (r4 >= r6) goto L8f
            android.view.View r6 = r7.getChildAt(r4)
            int r0 = r7.getPosition(r6)
            int r1 = r2.E
            if (r0 <= r1) goto L8c
            int r3 = r3.d(r6)
            com.alibaba.android.vlayout.c r4 = r7.r(r0)
            boolean r6 = r4 instanceof com.alibaba.android.vlayout.a.k
            if (r6 == 0) goto L74
            com.alibaba.android.vlayout.a.k r4 = (com.alibaba.android.vlayout.a.k) r4
            int r4 = r4.A(r7)
        L72:
            int r3 = r3 - r4
            goto L80
        L74:
            boolean r6 = r4 instanceof com.alibaba.android.vlayout.a.j
            if (r6 == 0) goto L80
            com.alibaba.android.vlayout.a.j r4 = (com.alibaba.android.vlayout.a.j) r4
            int r6 = r4.ah
            int r3 = r3 - r6
            int r4 = r4.ad
            goto L72
        L80:
            int r4 = r2.G
            com.alibaba.android.vlayout.a.e r6 = r2.z
            int r6 = r6.d
            int r4 = r4 + r6
            if (r3 < r4) goto L8f
            r2.I = r5
            goto L8f
        L8c:
            int r4 = r4 + 1
            goto L4e
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.a.d.ap(com.alibaba.android.vlayout.g, android.support.v7.widget.RecyclerView$k, int, int, com.alibaba.android.vlayout.e):void");
    }

    private void aq(g gVar, RecyclerView.k kVar, int i, int i2, com.alibaba.android.vlayout.e eVar) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int paddingLeft;
        int g;
        View view;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2 = this.F;
        if ((!z2 || i2 < this.E) && (z2 || i > this.E)) {
            eVar.e(this.H);
            eVar.q(this.H);
            this.H = null;
            return;
        }
        int f = gVar.f(this.H);
        int i15 = 0;
        if (eVar.getOrientation() == 1) {
            z = true;
        } else {
            z = false;
        }
        com.alibaba.android.vlayout.a.e eVar2 = this.z;
        if (z) {
            i3 = eVar2.b;
        } else {
            i3 = eVar2.f1291a;
        }
        com.alibaba.android.vlayout.a.e eVar3 = this.z;
        if (z) {
            i4 = eVar3.d;
        } else {
            i4 = eVar3.c;
        }
        int i16 = -1;
        if (z) {
            if (eVar.p()) {
                g = eVar.n() - eVar.getPaddingRight();
                paddingLeft = g - gVar.g(this.H);
            } else {
                paddingLeft = eVar.getPaddingLeft();
                g = gVar.g(this.H) + paddingLeft;
            }
            if (this.F) {
                i13 = eVar.getChildCount() - 1;
                view = null;
                while (i13 >= 0) {
                    view = eVar.getChildAt(i13);
                    int position = eVar.getPosition(view);
                    if (position < this.E) {
                        i12 = gVar.e(view);
                        com.alibaba.android.vlayout.c r = eVar.r(position);
                        if (r instanceof k) {
                            i14 = ((k) r).B(eVar);
                        } else {
                            if (r instanceof j) {
                                j jVar = (j) r;
                                i12 += jVar.ai;
                                i14 = jVar.ae;
                            }
                            i11 = i12 + f;
                            this.I = true;
                            i6 = i12;
                            i16 = i13;
                        }
                        i12 += i14;
                        i11 = i12 + f;
                        this.I = true;
                        i6 = i12;
                        i16 = i13;
                    } else {
                        i13--;
                    }
                }
                i6 = 0;
                i11 = 0;
            } else {
                view = null;
                for (int i17 = 0; i17 < eVar.getChildCount(); i17++) {
                    view = eVar.getChildAt(i17);
                    int position2 = eVar.getPosition(view);
                    if (position2 > this.E) {
                        int d = gVar.d(view);
                        com.alibaba.android.vlayout.c r2 = eVar.r(position2);
                        if (r2 instanceof k) {
                            i10 = ((k) r2).A(eVar);
                        } else {
                            if (r2 instanceof j) {
                                j jVar2 = (j) r2;
                                d -= jVar2.ah;
                                i10 = jVar2.ad;
                            }
                            i11 = d;
                            i12 = i11 - f;
                            i13 = i17 + 1;
                            this.I = true;
                            i6 = i12;
                            i16 = i13;
                        }
                        d -= i10;
                        i11 = d;
                        i12 = i11 - f;
                        i13 = i17 + 1;
                        this.I = true;
                        i6 = i12;
                        i16 = i13;
                    }
                }
                i6 = 0;
                i11 = 0;
            }
            if (view == null || i16 < 0) {
                this.I = false;
            }
            if (!eVar.getReverseLayout() && this.F) {
                if (i6 < gVar.h() + this.G + i3) {
                    this.I = false;
                }
            } else if (i11 > (gVar.i() - this.G) - i4) {
                this.I = false;
            }
            if (!this.I) {
                if (!eVar.getReverseLayout() && this.F) {
                    i6 = gVar.h() + this.G + i3;
                    i11 = i6 + f;
                } else {
                    i11 = (gVar.i() - this.G) - i4;
                    i6 = i11 - f;
                }
            }
            i5 = g;
            i8 = paddingLeft;
            i7 = i11;
        } else {
            int paddingTop = eVar.getPaddingTop();
            int g2 = gVar.g(this.H) + paddingTop;
            if (this.I) {
                if (this.F) {
                    for (int childCount = eVar.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = eVar.getChildAt(childCount);
                        if (eVar.getPosition(childAt) < this.E) {
                            i15 = gVar.e(childAt);
                            i9 = i15 + f;
                            break;
                        }
                    }
                    i9 = 0;
                    i6 = paddingTop;
                    i8 = i15;
                    i7 = g2;
                    i5 = i9;
                } else {
                    for (int i18 = 0; i18 < eVar.getChildCount(); i18++) {
                        View childAt2 = eVar.getChildAt(i18);
                        if (eVar.getPosition(childAt2) > this.E) {
                            int d2 = gVar.d(childAt2);
                            i15 = d2 - f;
                            i9 = d2;
                            break;
                        }
                    }
                    i9 = 0;
                    i6 = paddingTop;
                    i8 = i15;
                    i7 = g2;
                    i5 = i9;
                }
            } else if (!eVar.getReverseLayout() && this.F) {
                int h = gVar.h() + this.G + i3;
                i5 = f + h;
                i6 = paddingTop;
                i7 = g2;
                i8 = h;
            } else {
                int i19 = (gVar.i() - this.G) - i4;
                i5 = i19;
                i6 = paddingTop;
                i7 = g2;
                i8 = i19 - f;
            }
        }
        U(this.H, i8, i6, i5, i7, eVar);
        if (this.I) {
            if (i16 >= 0) {
                if (this.H.getParent() == null) {
                    eVar.b(this.H, i16);
                }
                this.H = null;
                return;
            }
            return;
        }
        eVar.showView(this.H);
        eVar.i(this.H);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ar(com.alibaba.android.vlayout.g r19, android.support.v7.widget.RecyclerView.k r20, int r21, int r22, com.alibaba.android.vlayout.e r23) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.a.d.ar(com.alibaba.android.vlayout.g, android.support.v7.widget.RecyclerView$k, int, int, com.alibaba.android.vlayout.e):void");
    }

    @Override // com.alibaba.android.vlayout.a.o
    public boolean B() {
        return !this.I;
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.a.b
    public void D(RecyclerView.k kVar, RecyclerView.State state, VirtualLayoutManager.e eVar, h hVar, com.alibaba.android.vlayout.e eVar2) {
        boolean z;
        int paddingTop;
        int g;
        int b;
        int b2;
        int i;
        int aj;
        int paddingLeft;
        int g2;
        int i2;
        int i3;
        if (f(eVar.c())) {
            return;
        }
        View view = this.H;
        if (view == null) {
            view = eVar.m(kVar);
        } else {
            eVar.e();
        }
        View view2 = view;
        if (view2 == null) {
            hVar.b = true;
            return;
        }
        as(view2, eVar2);
        if (eVar2.getOrientation() == 1) {
            z = true;
        } else {
            z = false;
        }
        g j = eVar2.j();
        hVar.f1292a = j.f(view2);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view2.getLayoutParams();
        this.I = true;
        int g3 = (eVar.g() - hVar.f1292a) + eVar.j();
        if (eVar2.getOrientation() == 1) {
            if (eVar2.p()) {
                g2 = (eVar2.n() - eVar2.getPaddingRight()) - this.ag;
                paddingLeft = g2 - j.g(view2);
            } else {
                paddingLeft = this.af + eVar2.getPaddingLeft();
                g2 = j.g(view2) + paddingLeft;
            }
            if (eVar.i() == -1) {
                i2 = eVar.b() - this.ai;
                i3 = eVar.b() - hVar.f1292a;
            } else if (this.F) {
                i3 = this.ah + eVar.b();
                i2 = eVar.b() + hVar.f1292a;
            } else {
                i2 = ((j.i() - this.ai) - this.G) - this.z.d;
                i3 = i2 - hVar.f1292a;
            }
            if (!eVar2.getReverseLayout() && this.F) {
                if ((g3 < this.G + this.z.b && eVar.h() == -1) || i3 < this.ah + this.G + this.z.b) {
                    this.I = false;
                    this.H = view2;
                    int h = j.h() + this.ah + this.G + this.z.b;
                    b2 = g2;
                    i = paddingLeft;
                    paddingTop = h;
                    g = hVar.f1292a + h;
                } else {
                    if (VirtualLayoutManager.s) {
                        Log.i("Sticky", "remainingSpace: " + g3 + "    offset: " + this.G);
                    }
                    b2 = g2;
                    i = paddingLeft;
                    g = i2;
                    paddingTop = i3;
                }
            } else {
                if ((g3 < this.G + this.z.d && eVar.h() == 1) || i2 > this.ai + this.G + this.z.d) {
                    this.I = false;
                    this.H = view2;
                    int i4 = ((j.i() - this.ai) - this.G) - this.z.d;
                    b2 = g2;
                    i = paddingLeft;
                    g = i4;
                    paddingTop = i4 - hVar.f1292a;
                }
                b2 = g2;
                i = paddingLeft;
                g = i2;
                paddingTop = i3;
            }
        } else {
            paddingTop = eVar2.getPaddingTop();
            g = j.g(view2) + paddingTop + this.ah;
            if (eVar.i() == -1) {
                b2 = eVar.b() - this.ag;
                b = eVar.b() - hVar.f1292a;
            } else {
                b = this.af + eVar.b();
                b2 = eVar.b() + hVar.f1292a;
            }
            if (!eVar2.getReverseLayout() && this.F) {
                if (g3 < this.G + this.z.f1291a) {
                    this.I = false;
                    this.H = view2;
                    i = j.h() + this.G + this.z.f1291a;
                    b2 = hVar.f1292a;
                }
                i = b;
            } else {
                if (g3 < this.G + this.z.c) {
                    this.I = false;
                    this.H = view2;
                    int i5 = (j.i() - this.G) - this.z.c;
                    b2 = i5;
                    i = i5 - hVar.f1292a;
                }
                i = b;
            }
        }
        U(view2, i, paddingTop, b2, g, eVar2);
        int i6 = hVar.f1292a;
        if (z) {
            aj = ak();
        } else {
            aj = aj();
        }
        hVar.f1292a = i6 + aj;
        if (state.isPreLayout()) {
            this.I = true;
        }
        if (this.I) {
            eVar2.d(eVar, view2);
            Y(hVar, view2);
            this.H = null;
        }
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.a.b, com.alibaba.android.vlayout.c
    public void q(int i) {
        if (i > 0) {
            super.q(1);
        } else {
            super.q(0);
        }
    }

    public d(boolean z) {
        this.E = -1;
        this.F = true;
        this.G = 0;
        this.H = null;
        this.I = false;
        this.an = false;
        this.F = z;
        q(1);
    }

    private void as(View view, com.alibaba.android.vlayout.e eVar) {
        boolean z;
        int m;
        int m2;
        VirtualLayoutManager.d dVar = (VirtualLayoutManager.d) view.getLayoutParams();
        if (eVar.getOrientation() == 1) {
            z = true;
        } else {
            z = false;
        }
        int n = ((eVar.n() - eVar.getPaddingLeft()) - eVar.getPaddingRight()) - aj();
        int o = ((eVar.o() - eVar.getPaddingTop()) - eVar.getPaddingBottom()) - ak();
        float f = dVar.b;
        if (z) {
            int m3 = eVar.m(n, dVar.width, false);
            if (!Float.isNaN(f) && f > 0.0f) {
                m2 = View.MeasureSpec.makeMeasureSpec((int) ((n / f) + 0.5f), 1073741824);
            } else if (!Float.isNaN(P()) && P() > 0.0f) {
                double P = n / P();
                Double.isNaN(P);
                m2 = View.MeasureSpec.makeMeasureSpec((int) (P + 0.5d), 1073741824);
            } else {
                m2 = eVar.m(o, dVar.height, true);
            }
            eVar.measureChildWithMargins(view, m3, m2);
            return;
        }
        int m4 = eVar.m(o, dVar.height, false);
        if (!Float.isNaN(f) && f > 0.0f) {
            double d = o * f;
            Double.isNaN(d);
            m = View.MeasureSpec.makeMeasureSpec((int) (d + 0.5d), 1073741824);
        } else if (!Float.isNaN(P()) && P() > 0.0f) {
            double P2 = o * P();
            Double.isNaN(P2);
            m = View.MeasureSpec.makeMeasureSpec((int) (P2 + 0.5d), 1073741824);
        } else {
            m = eVar.m(n, dVar.width, true);
        }
        eVar.measureChildWithMargins(view, m, m4);
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.a.b
    public void S(com.alibaba.android.vlayout.e eVar) {
        super.S(eVar);
        View view = this.H;
        if (view != null) {
            eVar.q(view);
            eVar.e(this.H);
            this.H = null;
        }
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.a.b, com.alibaba.android.vlayout.c
    public void t(RecyclerView.k kVar, RecyclerView.State state, com.alibaba.android.vlayout.e eVar) {
        super.t(kVar, state, eVar);
        View view = this.H;
        if (view != null && eVar.f(view)) {
            eVar.e(this.H);
            kVar.p(this.H);
            this.H = null;
        }
        this.I = false;
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.a.b, com.alibaba.android.vlayout.c
    public void u(RecyclerView.k kVar, RecyclerView.State state, int i, int i2, int i3, com.alibaba.android.vlayout.e eVar) {
        int i4;
        super.u(kVar, state, i, i2, i3, eVar);
        if (this.E < 0) {
            return;
        }
        g j = eVar.j();
        if (!this.I && (i4 = this.E) >= i && i4 <= i2) {
            ap(j, kVar, i, i2, eVar);
        }
        if (this.I || state.isPreLayout()) {
            state.isPreLayout();
            View view = this.H;
            if (view != null) {
                eVar.e(view);
            } else if (this.ao != null) {
                if (this.an && !B()) {
                    o.a aVar = this.ao;
                    int i5 = this.E;
                    aVar.b(i5, eVar.findViewByPosition(i5));
                    this.an = false;
                    return;
                } else if (!this.an && B()) {
                    this.ao.a(this.E, this.H);
                    this.an = true;
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        View view2 = this.H;
        if (!this.I && view2 != null) {
            if (view2.getParent() == null) {
                eVar.i(this.H);
            } else {
                aq(j, kVar, i, i2, eVar);
            }
        } else {
            ar(j, kVar, i, i2, eVar);
        }
        if (this.ao != null) {
            if (this.an && !B()) {
                this.ao.b(this.E, view2);
                this.an = false;
            } else if (!this.an && B()) {
                this.ao.a(this.E, this.H);
                this.an = true;
            }
        }
    }

    @Override // com.alibaba.android.vlayout.a.o
    public void A(int i) {
        this.G = i;
    }

    @Override // com.alibaba.android.vlayout.a.o
    public void C(o.a aVar) {
        this.ao = aVar;
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.a.b
    public boolean T() {
        return false;
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.c
    public View n() {
        return this.H;
    }

    @Override // com.alibaba.android.vlayout.a.o, com.alibaba.android.vlayout.c
    public void h(int i, int i2) {
        this.E = i;
    }
}
