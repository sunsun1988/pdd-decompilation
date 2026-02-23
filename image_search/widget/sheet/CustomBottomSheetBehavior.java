package com.xunmeng.pinduoduo.image_search.widget.sheet;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.design.widget.CoordinatorLayout;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.u;
import android.support.v4.widget.t;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CustomBottomSheetBehavior<V extends View> extends CoordinatorLayout.b<V> {
    private float P;
    private float Q;
    private int R;
    private boolean ae;
    private int af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private a aj;
    private VelocityTracker ak;
    private int al;
    private final t.a am;
    int g;
    int i;
    boolean j;
    int n;
    t o;
    int p;
    WeakReference<V> q;
    WeakReference<View> r;
    int s;
    boolean t;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class b implements Runnable {
        private final View b;
        private final int c;

        b(View view, int i) {
            this.b = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CustomBottomSheetBehavior.this.o != null && CustomBottomSheetBehavior.this.o.o(true)) {
                u.m(this.b, this);
            } else {
                CustomBottomSheetBehavior.this.H(this.c);
            }
        }
    }

    private void an() {
        this.s = -1;
        VelocityTracker velocityTracker = this.ak;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.ak = null;
        }
    }

    void K(View view, int i) {
        int i2;
        if (i == 4) {
            i2 = this.i;
        } else if (i == 3) {
            i2 = this.g;
        } else if (this.j && i == 5) {
            i2 = this.p;
        } else {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        }
        a aVar = this.aj;
        if (aVar != null) {
            aVar.e(2);
        }
        t tVar = this.o;
        if (tVar != null && tVar.m(view, view.getLeft(), i2)) {
            H(2);
            u.m(view, new b(view, i));
            return;
        }
        H(i);
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public boolean b(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.ai = false;
        return (i & 2) != 0;
    }

    public final void w(int i) {
        WeakReference<V> weakReference;
        V v;
        boolean z = true;
        if (i == -1) {
            if (!this.ae) {
                this.ae = true;
            }
            z = false;
        } else {
            if (this.ae || this.R != i) {
                this.ae = false;
                this.R = Math.max(0, i);
                this.i = this.p - i;
            }
            z = false;
        }
        if (z && this.n == 4 && (weakReference = this.q) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b_1 extends AbsSavedState {
        public static final Parcelable.Creator<b_1> CREATOR = new Parcelable.ClassLoaderCreator<b_1>() { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.b_1.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: a */
            public b_1 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b_1(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public b_1 createFromParcel(Parcel parcel) {
                return new b_1(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public b_1[] newArray(int i) {
                return new b_1[i];
            }
        };

        /* renamed from: a  reason: collision with root package name */
        final int f16622a;

        public b_1(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f16622a = parcel.readInt();
        }

        public b_1(Parcelable parcelable, int i) {
            super(parcelable);
            this.f16622a = i;
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f16622a);
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public Parcelable B(CoordinatorLayout coordinatorLayout, V v) {
        return new b_1(super.B(coordinatorLayout, v), this.n);
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public void C(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        b_1 b_1Var = (b_1) parcelable;
        super.C(coordinatorLayout, v, b_1Var.e());
        if (b_1Var.f16622a != 1 && b_1Var.f16622a != 2) {
            this.n = b_1Var.f16622a;
        } else {
            this.n = 4;
        }
    }

    void H(int i) {
        V v;
        a aVar;
        if (this.n == i) {
            return;
        }
        this.n = i;
        WeakReference<V> weakReference = this.q;
        if (weakReference != null) {
            v = weakReference.get();
        } else {
            v = null;
        }
        if (v != null && (aVar = this.aj) != null) {
            aVar.c(v, i);
        }
    }

    boolean I(View view, float f) {
        if (this.ag) {
            return true;
        }
        if (view.getTop() >= this.i && Math.abs((view.getTop() + (f * 0.1f)) - this.i) / this.R > 0.5f) {
            return true;
        }
        return false;
    }

    void L(int i) {
        V v;
        a aVar;
        WeakReference<V> weakReference = this.q;
        if (weakReference != null) {
            v = weakReference.get();
        } else {
            v = null;
        }
        if (v != null && (aVar = this.aj) != null) {
            int i2 = this.i;
            if (i > i2) {
                aVar.d(v, (i2 - i) / (this.p - i2));
            } else {
                aVar.d(v, (i2 - i) / (i2 - this.g));
            }
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public void aa(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        View view2;
        WeakReference<View> weakReference = this.r;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (view != view2) {
            return;
        }
        int top = v.getTop();
        int i3 = top - i2;
        if (i2 > 0) {
            int i4 = this.g;
            if (i3 < i4) {
                iArr[1] = top - i4;
                u.ae(v, -iArr[1]);
                H(3);
            } else {
                iArr[1] = i2;
                u.ae(v, -i2);
                H(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.i;
            if (i3 > i5 && !this.j) {
                iArr[1] = top - i5;
                u.ae(v, -iArr[1]);
                H(4);
            } else {
                iArr[1] = i2;
                u.ae(v, -i2);
                H(1);
            }
        }
        L(v.getTop());
        this.ai = true;
    }

    public void u(View view) {
        this.r = new WeakReference<>(view);
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public boolean v(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        View view2;
        WeakReference<View> weakReference = this.r;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (view == view2 && (this.n != 3 || super.v(coordinatorLayout, v, view, f, f2))) {
            return true;
        }
        return false;
    }

    public final int x() {
        if (this.ae) {
            return -1;
        }
        return this.R;
    }

    public final void z(final int i) {
        if (i == this.n) {
            return;
        }
        WeakReference<V> weakReference = this.q;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.j && i == 5)) {
                this.n = i;
                return;
            }
            return;
        }
        final V v = weakReference.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && u.ai(v)) {
            v.post(new Runnable() { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.1
                @Override // java.lang.Runnable
                public void run() {
                    CustomBottomSheetBehavior.this.K(v, i);
                }
            });
        } else {
            K(v, i);
        }
    }

    public CustomBottomSheetBehavior() {
        this.n = 4;
        this.am = new t.a() { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.2
            @Override // android.support.v4.widget.t.a
            public void d(int i) {
                if (i == 1) {
                    CustomBottomSheetBehavior.this.H(1);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
            @Override // android.support.v4.widget.t.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void e(android.view.View r6, float r7, float r8) {
                /*
                    r5 = this;
                    r0 = 4
                    r1 = 3
                    r2 = 0
                    int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                    if (r3 >= 0) goto L27
                    float r3 = java.lang.Math.abs(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r4 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    float r4 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.N(r4)
                    int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                    if (r3 <= 0) goto L27
                    float r3 = java.lang.Math.abs(r8)
                    float r4 = java.lang.Math.abs(r7)
                    int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                    if (r3 <= 0) goto L27
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.g
                L25:
                    r0 = 3
                    goto L80
                L27:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    boolean r3 = r3.j
                    if (r3 == 0) goto L3b
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    boolean r3 = r3.I(r6, r8)
                    if (r3 == 0) goto L3b
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.p
                    r0 = 5
                    goto L80
                L3b:
                    int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                    if (r2 <= 0) goto L5e
                    float r2 = java.lang.Math.abs(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    float r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.N(r3)
                    int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                    if (r2 <= 0) goto L5e
                    float r8 = java.lang.Math.abs(r8)
                    float r7 = java.lang.Math.abs(r7)
                    int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
                    if (r7 <= 0) goto L5e
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.i
                    goto L80
                L5e:
                    int r7 = r6.getTop()
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r8 = r8.g
                    int r8 = r7 - r8
                    int r8 = java.lang.Math.abs(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r2 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r2 = r2.i
                    int r7 = r7 - r2
                    int r7 = java.lang.Math.abs(r7)
                    if (r8 >= r7) goto L7c
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.g
                    goto L25
                L7c:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.i
                L80:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$a r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.O(r8)
                    if (r8 == 0) goto L92
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$a r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.O(r8)
                    r1 = 1
                    r8.e(r1)
                L92:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    android.support.v4.widget.t r8 = r8.o
                    if (r8 == 0) goto Lb7
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    android.support.v4.widget.t r8 = r8.o
                    int r1 = r6.getLeft()
                    boolean r7 = r8.n(r1, r7)
                    if (r7 == 0) goto Lb7
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    r8 = 2
                    r7.H(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$b r7 = new com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$b
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    r7.<init>(r6, r0)
                    android.support.v4.view.u.m(r6, r7)
                    goto Lbc
                Lb7:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r6 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    r6.H(r0)
                Lbc:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.AnonymousClass2.e(android.view.View, float, float):void");
            }

            @Override // android.support.v4.widget.t.a
            public boolean b(View view, int i) {
                View view2;
                if (CustomBottomSheetBehavior.this.n == 1 || CustomBottomSheetBehavior.this.t) {
                    return false;
                }
                if ((CustomBottomSheetBehavior.this.n != 3 || CustomBottomSheetBehavior.this.s != i || CustomBottomSheetBehavior.this.r == null || (view2 = CustomBottomSheetBehavior.this.r.get()) == null || !view2.canScrollVertically(-1)) && CustomBottomSheetBehavior.this.q != null && CustomBottomSheetBehavior.this.q.get() == view) {
                    return true;
                }
                return false;
            }

            @Override // android.support.v4.widget.t.a
            public void c(View view, int i, int i2, int i3, int i4) {
                CustomBottomSheetBehavior.this.L(i2);
            }

            @Override // android.support.v4.widget.t.a
            public int f(View view, int i, int i2) {
                int i3;
                int i4 = CustomBottomSheetBehavior.this.g;
                if (CustomBottomSheetBehavior.this.j) {
                    i3 = CustomBottomSheetBehavior.this.p;
                } else {
                    i3 = CustomBottomSheetBehavior.this.i;
                }
                return android.support.v4.c.a.b(i, i4, i3);
            }

            @Override // android.support.v4.widget.t.a
            public int h(View view) {
                int i;
                int i2;
                if (CustomBottomSheetBehavior.this.j) {
                    i = CustomBottomSheetBehavior.this.p;
                    i2 = CustomBottomSheetBehavior.this.g;
                } else {
                    i = CustomBottomSheetBehavior.this.i;
                    i2 = CustomBottomSheetBehavior.this.g;
                }
                return i - i2;
            }

            @Override // android.support.v4.widget.t.a
            public int g(View view, int i, int i2) {
                return view.getLeft();
            }
        };
    }

    public CustomBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = 4;
        this.am = new t.a() { // from class: com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.2
            @Override // android.support.v4.widget.t.a
            public void d(int i) {
                if (i == 1) {
                    CustomBottomSheetBehavior.this.H(1);
                }
            }

            @Override // android.support.v4.widget.t.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void e(android.view.View r6, float r7, float r8) {
                /*
                    r5 = this;
                    r0 = 4
                    r1 = 3
                    r2 = 0
                    int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                    if (r3 >= 0) goto L27
                    float r3 = java.lang.Math.abs(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r4 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    float r4 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.N(r4)
                    int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                    if (r3 <= 0) goto L27
                    float r3 = java.lang.Math.abs(r8)
                    float r4 = java.lang.Math.abs(r7)
                    int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                    if (r3 <= 0) goto L27
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.g
                L25:
                    r0 = 3
                    goto L80
                L27:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    boolean r3 = r3.j
                    if (r3 == 0) goto L3b
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    boolean r3 = r3.I(r6, r8)
                    if (r3 == 0) goto L3b
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.p
                    r0 = 5
                    goto L80
                L3b:
                    int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                    if (r2 <= 0) goto L5e
                    float r2 = java.lang.Math.abs(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    float r3 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.N(r3)
                    int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                    if (r2 <= 0) goto L5e
                    float r8 = java.lang.Math.abs(r8)
                    float r7 = java.lang.Math.abs(r7)
                    int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
                    if (r7 <= 0) goto L5e
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.i
                    goto L80
                L5e:
                    int r7 = r6.getTop()
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r8 = r8.g
                    int r8 = r7 - r8
                    int r8 = java.lang.Math.abs(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r2 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r2 = r2.i
                    int r7 = r7 - r2
                    int r7 = java.lang.Math.abs(r7)
                    if (r8 >= r7) goto L7c
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.g
                    goto L25
                L7c:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    int r7 = r7.i
                L80:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$a r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.O(r8)
                    if (r8 == 0) goto L92
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$a r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.O(r8)
                    r1 = 1
                    r8.e(r1)
                L92:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    android.support.v4.widget.t r8 = r8.o
                    if (r8 == 0) goto Lb7
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    android.support.v4.widget.t r8 = r8.o
                    int r1 = r6.getLeft()
                    boolean r7 = r8.n(r1, r7)
                    if (r7 == 0) goto Lb7
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r7 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    r8 = 2
                    r7.H(r8)
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$b r7 = new com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior$b
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r8 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    r7.<init>(r6, r0)
                    android.support.v4.view.u.m(r6, r7)
                    goto Lbc
                Lb7:
                    com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior r6 = com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.this
                    r6.H(r0)
                Lbc:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.widget.sheet.CustomBottomSheetBehavior.AnonymousClass2.e(android.view.View, float, float):void");
            }

            @Override // android.support.v4.widget.t.a
            public boolean b(View view, int i) {
                View view2;
                if (CustomBottomSheetBehavior.this.n == 1 || CustomBottomSheetBehavior.this.t) {
                    return false;
                }
                if ((CustomBottomSheetBehavior.this.n != 3 || CustomBottomSheetBehavior.this.s != i || CustomBottomSheetBehavior.this.r == null || (view2 = CustomBottomSheetBehavior.this.r.get()) == null || !view2.canScrollVertically(-1)) && CustomBottomSheetBehavior.this.q != null && CustomBottomSheetBehavior.this.q.get() == view) {
                    return true;
                }
                return false;
            }

            @Override // android.support.v4.widget.t.a
            public void c(View view, int i, int i2, int i3, int i4) {
                CustomBottomSheetBehavior.this.L(i2);
            }

            @Override // android.support.v4.widget.t.a
            public int f(View view, int i, int i2) {
                int i3;
                int i4 = CustomBottomSheetBehavior.this.g;
                if (CustomBottomSheetBehavior.this.j) {
                    i3 = CustomBottomSheetBehavior.this.p;
                } else {
                    i3 = CustomBottomSheetBehavior.this.i;
                }
                return android.support.v4.c.a.b(i, i4, i3);
            }

            @Override // android.support.v4.widget.t.a
            public int h(View view) {
                int i;
                int i2;
                if (CustomBottomSheetBehavior.this.j) {
                    i = CustomBottomSheetBehavior.this.p;
                    i2 = CustomBottomSheetBehavior.this.g;
                } else {
                    i = CustomBottomSheetBehavior.this.i;
                    i2 = CustomBottomSheetBehavior.this.g;
                }
                return i - i2;
            }

            @Override // android.support.v4.widget.t.a
            public int g(View view, int i, int i2) {
                return view.getLeft();
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.H);
        TypedValue peekValue = obtainStyledAttributes.peekValue(2);
        if (peekValue != null && peekValue.data == -1) {
            w(peekValue.data);
        } else {
            w(obtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        obtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.Q = viewConfiguration.getScaledMaximumFlingVelocity();
        this.P = viewConfiguration.getScaledMinimumFlingVelocity();
    }

    public static <V extends View> CustomBottomSheetBehavior<V> M(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.d) {
            CoordinatorLayout.b p = ((CoordinatorLayout.d) layoutParams).p();
            if (p instanceof CustomBottomSheetBehavior) {
                return (CustomBottomSheetBehavior) p;
            }
            throw new IllegalArgumentException("The view is not associated with CustomBottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    View J(View view) {
        if (u.Z(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View J = J(viewGroup.getChildAt(i));
                if (J != null) {
                    return J;
                }
            }
            return null;
        }
        return null;
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public void Z(CoordinatorLayout coordinatorLayout, V v, View view) {
        VelocityTracker velocityTracker;
        int i;
        int i2 = 3;
        if (v.getTop() == this.g) {
            H(3);
            return;
        }
        WeakReference<View> weakReference = this.r;
        if (weakReference != null && view == weakReference.get() && this.ai && (velocityTracker = this.ak) != null) {
            velocityTracker.computeCurrentVelocity(1000, this.Q);
            float xVelocity = this.ak.getXVelocity(this.s);
            float yVelocity = this.ak.getYVelocity(this.s);
            if (yVelocity < 0.0f && Math.abs(yVelocity) > this.P && Math.abs(yVelocity) > Math.abs(xVelocity)) {
                i = this.g;
            } else if (this.j && I(v, yVelocity)) {
                i = this.p;
                i2 = 5;
            } else {
                if (yVelocity > 0.0f && Math.abs(yVelocity) > this.P && Math.abs(yVelocity) > Math.abs(xVelocity)) {
                    i = this.i;
                } else {
                    int top = v.getTop();
                    if (Math.abs(top - this.g) < Math.abs(top - this.i)) {
                        i = this.g;
                    } else {
                        i = this.i;
                    }
                }
                i2 = 4;
            }
            t tVar = this.o;
            if (tVar != null && tVar.m(v, v.getLeft(), i)) {
                H(2);
                u.m(v, new b(v, i2));
            } else {
                H(i2);
            }
            this.ai = false;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        int i2;
        if (u.N(coordinatorLayout) && !u.N(v)) {
            u.O(v, true);
        }
        int top = v.getTop();
        coordinatorLayout.o(v, i);
        this.p = coordinatorLayout.getHeight();
        if (this.ae) {
            if (this.af == 0) {
                this.af = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080062);
            }
            i2 = Math.max(this.af, this.p - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            i2 = this.R;
        }
        int max = Math.max(0, this.p - v.getHeight());
        this.g = max;
        int max2 = Math.max(this.p - i2, max);
        this.i = max2;
        int i3 = this.n;
        if (i3 == 3) {
            u.ae(v, this.g);
        } else if (this.j && i3 == 5) {
            u.ae(v, this.p);
        } else if (i3 == 4) {
            u.ae(v, max2);
        } else if (i3 == 1 || i3 == 2) {
            u.ae(v, top - v.getTop());
        }
        if (this.o == null) {
            this.o = t.h(coordinatorLayout, this.am);
        }
        this.q = new WeakReference<>(v);
        if (this.r == null) {
            this.r = new WeakReference<>(J(v));
        }
        return true;
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public boolean h(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        View view;
        boolean z;
        t tVar;
        if (!v.isShown()) {
            this.ah = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            an();
        }
        if (this.ak == null) {
            this.ak = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.ak;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        View view2 = null;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.t = false;
                this.s = -1;
                if (this.ah) {
                    this.ah = false;
                    return false;
                }
            }
        } else {
            int x = (int) motionEvent.getX();
            this.al = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.r;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            if (view != null && coordinatorLayout.B(view, x, this.al)) {
                this.s = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.t = true;
            }
            if (this.s == -1 && !coordinatorLayout.B(v, x, this.al)) {
                z = true;
            } else {
                z = false;
            }
            this.ah = z;
        }
        if (!this.ah && (tVar = this.o) != null && tVar.s(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.r;
        if (weakReference2 != null) {
            view2 = weakReference2.get();
        }
        if (actionMasked != 2 || view2 == null || this.ah || this.n == 1 || coordinatorLayout.B(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.o == null || Math.abs(this.al - motionEvent.getY()) <= this.o.b) {
            return false;
        }
        return true;
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.n == 1 && actionMasked == 0) {
            return true;
        }
        t tVar = this.o;
        if (tVar != null) {
            tVar.t(motionEvent);
        }
        if (actionMasked == 0) {
            an();
        }
        if (this.ak == null) {
            this.ak = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.ak;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (actionMasked == 2 && !this.ah && this.o != null && Math.abs(this.al - motionEvent.getY()) > this.o.b) {
            this.o.j(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.ah;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static abstract class a {
        public abstract void c(View view, int i);

        public abstract void d(View view, float f);

        public void e(int i) {
        }
    }

    public void y(a aVar) {
        this.aj = aVar;
    }

    public final int A() {
        return this.n;
    }
}
