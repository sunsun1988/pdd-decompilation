package com.xunmeng.pinduoduo.social.common.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends SimpleItemAnimator implements c {
    private static TimeInterpolator z;
    private ArrayList<RecyclerView.ViewHolder> A = new ArrayList<>();
    private ArrayList<RecyclerView.ViewHolder> B = new ArrayList<>();
    private ArrayList<b> C = new ArrayList<>();
    private ArrayList<C0878a> D = new ArrayList<>();
    ArrayList<ArrayList<RecyclerView.ViewHolder>> d = new ArrayList<>();
    ArrayList<ArrayList<b>> e = new ArrayList<>();
    ArrayList<ArrayList<C0878a>> f = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> g = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> i = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> j = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> k = new ArrayList<>();
    Interpolator l;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0878a {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.ViewHolder f21770a;
        public RecyclerView.ViewHolder b;
        public int c;
        public int d;
        public int e;
        public int f;

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f21770a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
        }

        private C0878a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            this.f21770a = viewHolder;
            this.b = viewHolder2;
        }

        C0878a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this(viewHolder, viewHolder2);
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.ViewHolder f21771a;
        public int b;
        public int c;
        public int d;
        public int e;

        b(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.f21771a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    private void G(C0878a c0878a) {
        if (c0878a.f21770a != null) {
            H(c0878a, c0878a.f21770a);
        }
        if (c0878a.b != null) {
            H(c0878a, c0878a.b);
        }
    }

    private boolean H(C0878a c0878a, RecyclerView.ViewHolder viewHolder) {
        boolean z2 = false;
        if (c0878a.b == viewHolder) {
            c0878a.b = null;
        } else if (c0878a.f21770a != viewHolder) {
            return false;
        } else {
            c0878a.f21770a = null;
            z2 = true;
        }
        y(viewHolder);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z2);
        return true;
    }

    private void I(RecyclerView.ViewHolder viewHolder) {
        if (z == null) {
            z = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(z);
        endAnimation(viewHolder);
    }

    @Override // android.support.v7.widget.SimpleItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        r(viewHolder, viewHolder2, i, i2, i3, i4);
        this.D.add(new C0878a(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // android.support.v7.widget.SimpleItemAnimator
    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = (int) (i + viewHolder.itemView.getTranslationX());
        int translationY = (int) (i2 + viewHolder.itemView.getTranslationY());
        I(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.C.add(new b(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.e
    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        int v = l.v(this.C);
        while (true) {
            v--;
            if (v < 0) {
                break;
            } else if (((b) l.z(this.C, v)).f21771a == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                this.C.remove(v);
            }
        }
        F(this.D, viewHolder);
        if (this.A.remove(viewHolder)) {
            v(viewHolder);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.B.remove(viewHolder)) {
            c(viewHolder);
            dispatchAddFinished(viewHolder);
        }
        for (int v2 = l.v(this.f) - 1; v2 >= 0; v2--) {
            ArrayList arrayList = (ArrayList) l.z(this.f, v2);
            F(arrayList, viewHolder);
            if (arrayList.isEmpty()) {
                this.f.remove(v2);
            }
        }
        for (int v3 = l.v(this.e) - 1; v3 >= 0; v3--) {
            ArrayList arrayList2 = (ArrayList) l.z(this.e, v3);
            int v4 = l.v(arrayList2) - 1;
            while (true) {
                if (v4 < 0) {
                    break;
                } else if (((b) l.z(arrayList2, v4)).f21771a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    arrayList2.remove(v4);
                    if (arrayList2.isEmpty()) {
                        this.e.remove(v3);
                    }
                } else {
                    v4--;
                }
            }
        }
        for (int v5 = l.v(this.d) - 1; v5 >= 0; v5--) {
            ArrayList arrayList3 = (ArrayList) l.z(this.d, v5);
            if (arrayList3.remove(viewHolder)) {
                c(viewHolder);
                dispatchAddFinished(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.d.remove(v5);
                }
            }
        }
        this.j.remove(viewHolder);
        this.g.remove(viewHolder);
        this.k.remove(viewHolder);
        this.i.remove(viewHolder);
        s();
    }

    @Override // android.support.v7.widget.RecyclerView.e
    public void endAnimations() {
        int v = l.v(this.C);
        while (true) {
            v--;
            if (v < 0) {
                break;
            }
            b bVar = (b) l.z(this.C, v);
            View view = bVar.f21771a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(bVar.f21771a);
            this.C.remove(v);
        }
        for (int v2 = l.v(this.A) - 1; v2 >= 0; v2--) {
            dispatchRemoveFinished((RecyclerView.ViewHolder) l.z(this.A, v2));
            this.A.remove(v2);
        }
        for (int v3 = l.v(this.B) - 1; v3 >= 0; v3--) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) l.z(this.B, v3);
            c(viewHolder);
            dispatchAddFinished(viewHolder);
            this.B.remove(v3);
        }
        for (int v4 = l.v(this.D) - 1; v4 >= 0; v4--) {
            G((C0878a) l.z(this.D, v4));
        }
        this.D.clear();
        if (!isRunning()) {
            return;
        }
        for (int v5 = l.v(this.e) - 1; v5 >= 0; v5--) {
            ArrayList arrayList = (ArrayList) l.z(this.e, v5);
            for (int v6 = l.v(arrayList) - 1; v6 >= 0; v6--) {
                b bVar2 = (b) l.z(arrayList, v6);
                View view2 = bVar2.f21771a.itemView;
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                dispatchMoveFinished(bVar2.f21771a);
                arrayList.remove(v6);
                if (arrayList.isEmpty()) {
                    this.e.remove(arrayList);
                }
            }
        }
        for (int v7 = l.v(this.d) - 1; v7 >= 0; v7--) {
            ArrayList arrayList2 = (ArrayList) l.z(this.d, v7);
            for (int v8 = l.v(arrayList2) - 1; v8 >= 0; v8--) {
                RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) l.z(arrayList2, v8);
                c(viewHolder2);
                dispatchAddFinished(viewHolder2);
                arrayList2.remove(v8);
                if (arrayList2.isEmpty()) {
                    this.d.remove(arrayList2);
                }
            }
        }
        for (int v9 = l.v(this.f) - 1; v9 >= 0; v9--) {
            ArrayList arrayList3 = (ArrayList) l.z(this.f, v9);
            for (int v10 = l.v(arrayList3) - 1; v10 >= 0; v10--) {
                G((C0878a) l.z(arrayList3, v10));
                if (arrayList3.isEmpty()) {
                    this.f.remove(arrayList3);
                }
            }
        }
        t(this.j);
        t(this.i);
        t(this.g);
        t(this.k);
        dispatchAnimationsFinished();
    }

    @Override // android.support.v7.widget.RecyclerView.e
    public boolean isRunning() {
        if (this.B.isEmpty() && this.D.isEmpty() && this.C.isEmpty() && this.A.isEmpty() && this.i.isEmpty() && this.j.isEmpty() && this.g.isEmpty() && this.k.isEmpty() && this.e.isEmpty() && this.d.isEmpty() && this.f.isEmpty()) {
            return false;
        }
        return true;
    }

    public TimeInterpolator n() {
        Interpolator interpolator = this.l;
        if (interpolator == null) {
            return z;
        }
        return interpolator;
    }

    void p(final RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        final View view = viewHolder.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.i.add(viewHolder);
        animate.setDuration(getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.a.a.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i5 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i6 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                a.this.dispatchMoveFinished(viewHolder);
                a.this.i.remove(viewHolder);
                a.this.s();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                a.this.dispatchMoveStarting(viewHolder);
            }
        }).start();
    }

    void q(final C0878a c0878a) {
        final View view;
        final RecyclerView.ViewHolder viewHolder = c0878a.f21770a;
        View view2 = null;
        if (viewHolder == null) {
            view = null;
        } else {
            view = viewHolder.itemView;
        }
        final RecyclerView.ViewHolder viewHolder2 = c0878a.b;
        if (viewHolder2 != null) {
            view2 = viewHolder2.itemView;
        }
        final View view3 = view2;
        if (view != null) {
            final ViewPropertyAnimator w = w(viewHolder, c0878a);
            this.k.add(c0878a.f21770a);
            w.setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.a.a.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    w.setListener(null);
                    a.this.y(viewHolder);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    a.this.dispatchChangeFinished(c0878a.f21770a, true);
                    a.this.k.remove(c0878a.f21770a);
                    a.this.s();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    a.this.dispatchChangeStarting(c0878a.f21770a, true);
                }
            }).start();
        }
        if (view3 != null) {
            final ViewPropertyAnimator x = x(viewHolder2);
            this.k.add(c0878a.b);
            x.setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.a.a.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    x.setListener(null);
                    a.this.y(viewHolder2);
                    view3.setTranslationX(0.0f);
                    view3.setTranslationY(0.0f);
                    a.this.dispatchChangeFinished(c0878a.b, false);
                    a.this.k.remove(c0878a.b);
                    a.this.s();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    a.this.dispatchChangeStarting(c0878a.b, false);
                }
            }).start();
        }
    }

    public void r(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        I(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            I(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            viewHolder2.itemView.setAlpha(0.0f);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.e
    public void runPendingAnimations() {
        long j;
        long j2;
        boolean z2 = !this.A.isEmpty();
        boolean z3 = !this.C.isEmpty();
        boolean z4 = !this.D.isEmpty();
        boolean z5 = !this.B.isEmpty();
        if (!z2 && !z3 && !z5 && !z4) {
            return;
        }
        Iterator W = l.W(this.A);
        while (W.hasNext()) {
            E((RecyclerView.ViewHolder) W.next());
        }
        this.A.clear();
        if (z3) {
            final ArrayList<b> arrayList = new ArrayList<>();
            arrayList.addAll(this.C);
            this.e.add(arrayList);
            this.C.clear();
            Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.social.common.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator W2 = l.W(arrayList);
                    while (W2.hasNext()) {
                        b bVar = (b) W2.next();
                        a.this.p(bVar.f21771a, bVar.b, bVar.c, bVar.d, bVar.e);
                    }
                    arrayList.clear();
                    a.this.e.remove(arrayList);
                }
            };
            if (z2) {
                u.n(((b) l.z(arrayList, 0)).f21771a.itemView, runnable, getRemoveDuration());
            } else {
                runnable.run();
            }
        }
        if (z4) {
            final ArrayList<C0878a> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.D);
            this.f.add(arrayList2);
            this.D.clear();
            Runnable runnable2 = new Runnable() { // from class: com.xunmeng.pinduoduo.social.common.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator W2 = l.W(arrayList2);
                    while (W2.hasNext()) {
                        a.this.q((C0878a) W2.next());
                    }
                    arrayList2.clear();
                    a.this.f.remove(arrayList2);
                }
            };
            if (z2) {
                u.n(((C0878a) l.z(arrayList2, 0)).f21770a.itemView, runnable2, getRemoveDuration());
            } else {
                runnable2.run();
            }
        }
        if (z5) {
            final ArrayList<RecyclerView.ViewHolder> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.B);
            this.d.add(arrayList3);
            this.B.clear();
            Runnable runnable3 = new Runnable() { // from class: com.xunmeng.pinduoduo.social.common.a.a.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator W2 = l.W(arrayList3);
                    while (W2.hasNext()) {
                        a.this.o((RecyclerView.ViewHolder) W2.next());
                    }
                    arrayList3.clear();
                    a.this.d.remove(arrayList3);
                }
            };
            if (!z2 && !z3 && !z4) {
                runnable3.run();
                return;
            }
            long j3 = 0;
            if (z2) {
                j = getRemoveDuration();
            } else {
                j = 0;
            }
            if (z3) {
                j2 = getMoveDuration();
            } else {
                j2 = 0;
            }
            if (z4) {
                j3 = getChangeDuration();
            }
            u.n(((RecyclerView.ViewHolder) l.z(arrayList3, 0)).itemView, runnable3, j + Math.max(j2, j3));
        }
    }

    private void E(final RecyclerView.ViewHolder viewHolder) {
        final ViewPropertyAnimator u = u(viewHolder);
        this.j.add(viewHolder);
        u.setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.a.a.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                u.setListener(null);
                a.this.v(viewHolder);
                a.this.dispatchRemoveFinished(viewHolder);
                a.this.j.remove(viewHolder);
                a.this.s();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                a.this.dispatchRemoveStarting(viewHolder);
            }
        }).start();
    }

    private void F(List<C0878a> list, RecyclerView.ViewHolder viewHolder) {
        for (int u = l.u(list) - 1; u >= 0; u--) {
            C0878a c0878a = (C0878a) l.y(list, u);
            if (H(c0878a, viewHolder) && c0878a.f21770a == null && c0878a.b == null) {
                list.remove(c0878a);
            }
        }
    }

    @Override // android.support.v7.widget.SimpleItemAnimator
    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        I(viewHolder);
        a(viewHolder);
        this.B.add(viewHolder);
        return true;
    }

    @Override // android.support.v7.widget.SimpleItemAnimator
    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        I(viewHolder);
        this.A.add(viewHolder);
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.e
    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<Object> list) {
        if (list.isEmpty() && !super.canReuseUpdatedViewHolder(viewHolder, list)) {
            return false;
        }
        return true;
    }

    void o(final RecyclerView.ViewHolder viewHolder) {
        final ViewPropertyAnimator b2 = b(viewHolder);
        this.g.add(viewHolder);
        b2.setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.a.a.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                a.this.c(viewHolder);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                b2.setListener(null);
                a.this.dispatchAddFinished(viewHolder);
                a.this.g.remove(viewHolder);
                a.this.s();
                a.this.c(viewHolder);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                a.this.dispatchAddStarting(viewHolder);
            }
        }).start();
    }

    void s() {
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    void t(List<RecyclerView.ViewHolder> list) {
        for (int u = l.u(list) - 1; u >= 0; u--) {
            ((RecyclerView.ViewHolder) l.y(list, u)).itemView.animate().cancel();
        }
    }

    public a m(Interpolator interpolator) {
        this.l = interpolator;
        return this;
    }
}
