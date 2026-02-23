package com.xunmeng.pinduoduo.lego.v8.g;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.f.b;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static final float[] r = {0.42f, 0.0f, 1.0f, 1.0f};
    private static final float[] s = {0.0f, 0.0f, 0.58f, 1.0f};
    private static final float[] t = {0.42f, 0.0f, 0.58f, 1.0f};
    private static final float[] u = {0.25f, 0.1f, 0.25f, 1.0f};

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<com.xunmeng.pinduoduo.lego.v8.core.c> f16869a;
        private final int b;
        private final Interpolator c;
        private final Parser.Node d;
        private final String e;
        private final Map<Parser.Node, Parser.Node> f;
        private final Map<Parser.Node, Parser.Node> g;
        private long h;
        private boolean i = false;
        private boolean j = false;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.i = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.i && !this.j) {
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16869a.get();
                if (cVar == null) {
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.animate", "LegoAnimationListener.onAnimationEnd: legoContext gc");
                    return;
                }
                try {
                    this.j = true;
                    cVar.cj().d(this.b);
                    cVar.cf().s(this.d, new ArrayList());
                } catch (Exception e) {
                    cVar.bw().e("LegoV8.animate", "execute bezier animate onEnd error", e);
                }
            }
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16869a.get();
            if (cVar == null) {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.animate", "LegoAnimationListener.onAnimationUpdate: legoContext gc");
                return;
            }
            float elapsedRealtime = (float) (SystemClock.elapsedRealtime() - this.h);
            if (valueAnimator.getDuration() > 0) {
                f = elapsedRealtime / ((float) valueAnimator.getDuration());
            } else {
                f = 0.0f;
            }
            com.xunmeng.pinduoduo.lego.v8.component.a bH = cVar.bH(this.e);
            if (bH != null) {
                bH.mergeAttribute(Parser.Node.newMapNode(com.xunmeng.pinduoduo.lego.v8.a.a.b(this.c.getInterpolation(Math.min(f, 1.0f)), this.f, this.g)), cVar);
            }
            if (f >= 1.0f) {
                onAnimationEnd(valueAnimator);
                valueAnimator.cancel();
            }
        }

        public a(int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar, Interpolator interpolator, String str, Map<Parser.Node, Parser.Node> map, Map<Parser.Node, Parser.Node> map2, Parser.Node node) {
            this.h = -1L;
            this.b = i;
            this.f16869a = new WeakReference<>(cVar);
            this.c = interpolator;
            this.d = node;
            this.e = str;
            this.f = map;
            this.g = map2;
            this.h = SystemClock.elapsedRealtime();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.h = SystemClock.elapsedRealtime();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private Parser.Node f16870a;
        private com.xunmeng.pinduoduo.lego.v8.core.c c;
        private String d;
        private Parser.Node e;
        private com.xunmeng.el.v8.core.f f;
        private int g;
        private long b = -1;
        private List<List<a>> h = new ArrayList();

        private void i() {
            List<Parser.Node> list = this.f16870a.q;
            if (list == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            int i = 0;
            int i2 = 0;
            while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                a aVar = new a();
                List<Parser.Node> list2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2)).q;
                aVar.b = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i)).c();
                aVar.c = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 1)).d();
                aVar.e = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 2)).getHashMap();
                aVar.f = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 3)).getHashMap();
                Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 4);
                int i3 = i2;
                aVar.d = new f((float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node.q, i)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node.q, 1)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node.q, 2)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node.q, 3)).c());
                aVar.g = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 5)).c();
                aVar.h = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 6)).c();
                aVar.i = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 7)).c();
                aVar.j = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 8)).c();
                aVar.k = aVar.i + (aVar.g / 2.0d);
                aVar.l = aVar.j + (aVar.h / 2.0d);
                aVar.f16871a = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 9)).toInt();
                int i4 = aVar.f16871a;
                List list3 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, Integer.valueOf(i4));
                if (list3 == null) {
                    list3 = new ArrayList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Integer.valueOf(i4), list3);
                }
                list3.add(aVar);
                i2 = i3 + 1;
                i = 0;
            }
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            Collections.sort(arrayList);
            Collections.reverse(arrayList);
            for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i5++) {
                this.h.add((List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i5)));
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                this.c.cj().d(this.g);
                this.f.P(this.e, new ArrayList());
            } catch (Exception e) {
                this.c.bw().e("LegoV8.animate", "execute bezier animate onEnd error", e);
            }
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f;
            boolean z;
            com.xunmeng.pinduoduo.lego.v8.component.a bH = this.c.bH(this.d);
            ArrayList arrayList = new ArrayList();
            if (this.h != null && bH != null) {
                int i = 0;
                boolean z2 = false;
                float f2 = 1.0f;
                while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h)) {
                    List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i);
                    ArrayList arrayList2 = new ArrayList();
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                        double d = 0.0d;
                        boolean z3 = z2;
                        float f3 = f2;
                        double d2 = 0.0d;
                        double d3 = 0.0d;
                        double d4 = 0.0d;
                        int i2 = 0;
                        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                            a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                            d4 = aVar.k;
                            double d5 = aVar.l;
                            double d6 = aVar.g;
                            double d7 = aVar.h;
                            double currentPlayTime = valueAnimator.getCurrentPlayTime();
                            double d8 = aVar.b;
                            double d9 = aVar.c;
                            Double.isNaN(currentPlayTime);
                            Double.isNaN(d9);
                            HashMap<Parser.Node, Parser.Node> b = com.xunmeng.pinduoduo.lego.v8.a.a.b(aVar.d.getInterpolation(Math.min((float) (d8 + (currentPlayTime / d9)), 1.0f)), aVar.e, aVar.f);
                            arrayList2.add(b);
                            if (aVar.f16871a == 0) {
                                boolean z4 = z3;
                                for (Map.Entry<Parser.Node, Parser.Node> entry : b.entrySet()) {
                                    if (entry.getKey().toInt() == 15) {
                                        f3 = (float) entry.getValue().c();
                                        z4 = true;
                                    }
                                }
                                z3 = z4;
                            }
                            i2++;
                            d2 = d5;
                            d = d6;
                            d3 = d7;
                        }
                        double[] a2 = com.xunmeng.pinduoduo.lego.v8.f.b.a(arrayList2, d / 2.0d, d3 / 2.0d);
                        b.a aVar2 = new b.a();
                        aVar2.f16868a = a2;
                        aVar2.b = d4;
                        aVar2.c = d2;
                        arrayList.add(aVar2);
                        i++;
                        z2 = z3;
                        f2 = f3;
                    } else {
                        return;
                    }
                }
                z = z2;
                f = f2;
            } else {
                f = 1.0f;
                z = false;
            }
            Parser.Node newMapNode = Parser.Node.newMapNode(com.xunmeng.pinduoduo.lego.v8.f.b.c(arrayList));
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node(84L), newMapNode);
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node(15L), new Parser.Node(f));
            }
            if (bH != null) {
                bH.mergeAttribute(Parser.Node.newMapNode(hashMap), this.c);
            }
        }

        public b(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str, Parser.Node node2, com.xunmeng.el.v8.core.f fVar, int i) {
            this.f16870a = node;
            this.c = cVar;
            this.d = str;
            this.e = node2;
            this.f = fVar;
            this.g = i;
            i();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.b = SystemClock.elapsedRealtime();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            int f16871a;
            double b;
            long c;
            Interpolator d;
            Map<Parser.Node, Parser.Node> e;
            Map<Parser.Node, Parser.Node> f;
            double g;
            double h;
            double i;
            double j;
            double k;
            double l;

            a() {
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.g.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0704c extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private ah f16872a;
        private com.xunmeng.pinduoduo.lego.v8.core.c c;
        private String d;
        private ah e;
        private com.xunmeng.el.v8.core.f f;
        private int g;
        private long b = -1;
        private List<List<a>> h = new ArrayList();

        private void i() {
            ah ahVar = this.f16872a;
            if (ahVar == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            char c = 0;
            int i = 0;
            while (i < ahVar.aJ) {
                ah ahVar2 = (ah) ahVar.aE[i];
                a aVar = new a();
                aVar.b = ((ah) ahVar2.aE[c]).br();
                aVar.c = ((ah) ahVar2.aE[1]).bu();
                aVar.e = ((ah) ahVar2.aE[2]).aP();
                aVar.f = ((ah) ahVar2.aE[3]).aP();
                ah ahVar3 = (ah) ahVar2.aE[4];
                int i2 = i;
                aVar.d = new f((float) ((ah) ahVar3.aE[c]).br(), (float) ((ah) ahVar3.aE[1]).br(), (float) ((ah) ahVar3.aE[2]).br(), (float) ((ah) ahVar3.aE[3]).br());
                aVar.g = ((ah) ahVar2.aE[5]).br();
                aVar.h = ((ah) ahVar2.aE[6]).br();
                aVar.i = ((ah) ahVar2.aE[7]).br();
                aVar.j = ((ah) ahVar2.aE[8]).br();
                aVar.k = aVar.i + (aVar.g / 2.0d);
                aVar.l = aVar.j + (aVar.h / 2.0d);
                aVar.f16873a = ((ah) ahVar2.aE[9]).bt();
                int i3 = aVar.f16873a;
                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, Integer.valueOf(i3));
                if (list == null) {
                    list = new ArrayList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Integer.valueOf(i3), list);
                }
                list.add(aVar);
                i = i2 + 1;
                c = 0;
            }
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            Collections.sort(arrayList);
            Collections.reverse(arrayList);
            for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i4++) {
                this.h.add((List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i4)));
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                this.c.cj().d(this.g);
                this.f.O(this.e, new ArrayList());
            } catch (Exception e) {
                this.c.bw().e("LegoV8.animate", "execute bezier animate onEnd error", e);
            }
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f;
            boolean z;
            com.xunmeng.pinduoduo.lego.v8.component.a bH = this.c.bH(this.d);
            ArrayList arrayList = new ArrayList();
            if (this.h != null && bH != null) {
                int i = 0;
                boolean z2 = false;
                float f2 = 1.0f;
                while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h)) {
                    List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i);
                    ArrayList arrayList2 = new ArrayList();
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                        double d = 0.0d;
                        boolean z3 = z2;
                        float f3 = f2;
                        double d2 = 0.0d;
                        double d3 = 0.0d;
                        double d4 = 0.0d;
                        int i2 = 0;
                        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                            a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                            d4 = aVar.k;
                            double d5 = aVar.l;
                            double d6 = aVar.g;
                            double d7 = aVar.h;
                            double currentPlayTime = valueAnimator.getCurrentPlayTime();
                            double d8 = aVar.b;
                            double d9 = aVar.c;
                            Double.isNaN(currentPlayTime);
                            Double.isNaN(d9);
                            HashMap<ah, ah> c = com.xunmeng.pinduoduo.lego.v8.a.a.c(aVar.d.getInterpolation(Math.min((float) (d8 + (currentPlayTime / d9)), 1.0f)), aVar.e, aVar.f);
                            arrayList2.add(c);
                            if (aVar.f16873a == 0) {
                                boolean z4 = z3;
                                for (Map.Entry<ah, ah> entry : c.entrySet()) {
                                    if (entry.getKey().bt() == 15) {
                                        f3 = (float) entry.getValue().br();
                                        z4 = true;
                                    }
                                }
                                z3 = z4;
                            }
                            i2++;
                            d2 = d5;
                            d = d6;
                            d3 = d7;
                        }
                        double[] b = com.xunmeng.pinduoduo.lego.v8.f.b.b(arrayList2, d / 2.0d, d3 / 2.0d);
                        b.a aVar2 = new b.a();
                        aVar2.f16868a = b;
                        aVar2.b = d4;
                        aVar2.c = d2;
                        arrayList.add(aVar2);
                        i++;
                        z2 = z3;
                        f2 = f3;
                    } else {
                        return;
                    }
                }
                z = z2;
                f = f2;
            } else {
                f = 1.0f;
                z = false;
            }
            Parser.Node newMapNode = Parser.Node.newMapNode(com.xunmeng.pinduoduo.lego.v8.f.b.c(arrayList));
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node(84L), newMapNode);
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node(15L), new Parser.Node(f));
            }
            if (bH != null) {
                bH.mergeAttribute(Parser.Node.newMapNode(hashMap), this.c);
            }
        }

        public C0704c(ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str, ah ahVar2, com.xunmeng.el.v8.core.f fVar, int i) {
            this.f16872a = ahVar;
            this.c = cVar;
            this.d = str;
            this.e = ahVar2;
            this.f = fVar;
            this.g = i;
            i();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.b = SystemClock.elapsedRealtime();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.lego.v8.g.c$c$a */
        /* loaded from: classes4.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            int f16873a;
            double b;
            long c;
            Interpolator d;
            Map<ah, ah> e;
            Map<ah, ah> f;
            double g;
            double h;
            double i;
            double j;
            double k;
            double l;

            a() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<com.xunmeng.pinduoduo.lego.v8.core.c> f16874a;
        private final int b;
        private final Interpolator c;
        private final ah d;
        private final String e;
        private final Map<ah, ah> f;
        private final Map<ah, ah> g;
        private long h;
        private boolean i = false;
        private boolean j = false;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.i = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.i && !this.j) {
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16874a.get();
                if (cVar == null) {
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.animate", "LegoAnimationListenerM2.onAnimationEnd: legoContext gc");
                    return;
                }
                try {
                    this.j = true;
                    cVar.cj().d(this.b);
                    cVar.cf().x(this.d, new ah[0]);
                } catch (Exception e) {
                    cVar.bw().e("LegoV8.animate", "execute bezier animate onEnd error", e);
                }
            }
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16874a.get();
            if (cVar == null) {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.animate", "LegoAnimationListenerM2.onAnimationUpdate: legoContext gc");
                return;
            }
            float elapsedRealtime = (float) (SystemClock.elapsedRealtime() - this.h);
            if (valueAnimator.getDuration() > 0) {
                f = elapsedRealtime / ((float) valueAnimator.getDuration());
            } else {
                f = 0.0f;
            }
            com.xunmeng.pinduoduo.lego.v8.component.a bH = cVar.bH(this.e);
            if (bH != null) {
                HashMap<ah, ah> d = com.xunmeng.pinduoduo.lego.v8.a.a.d(this.c.getInterpolation(Math.min(f, 1.0f)), this.f, this.g);
                ah be = ah.be(d.entrySet().size() * 2);
                for (Map.Entry<ah, ah> entry : d.entrySet()) {
                    be.bN(entry.getKey());
                    be.bN(entry.getValue());
                }
                if (cVar.aX()) {
                    com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(cVar, true);
                    aVar.fS(be, cVar);
                    bH.mergeAttribute(aVar);
                } else {
                    bH.mergeAttribute(be.bz(), cVar);
                }
            }
            if (f >= 1.0f) {
                onAnimationEnd(valueAnimator);
                valueAnimator.cancel();
            }
        }

        public d(int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar, Interpolator interpolator, String str, Map<ah, ah> map, Map<ah, ah> map2, ah ahVar) {
            this.h = -1L;
            this.b = i;
            this.f16874a = new WeakReference<>(cVar);
            this.c = interpolator;
            this.d = ahVar;
            this.e = str;
            this.f = map;
            this.g = map2;
            this.h = SystemClock.elapsedRealtime();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.h = SystemClock.elapsedRealtime();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class e {
        private final double b;
        private final double c;
        private final double d;
        private final double e;
        private final double f;

        public double a(double d) {
            double exp;
            double d2 = this.c;
            if (d2 < 1.0d) {
                exp = Math.exp((-d) * d2 * this.b) * ((this.e * Math.cos(this.d * d)) + (this.f * Math.sin(this.d * d)));
            } else {
                exp = (this.e + (this.f * d)) * Math.exp((-d) * this.b);
            }
            return 1.0d - exp;
        }

        public e(float f, float f2, float f3, float f4) {
            double sqrt = Math.sqrt(f2 / f);
            this.b = sqrt;
            double d = f3;
            Double.isNaN(d);
            double sqrt2 = d / (Math.sqrt(f2 * f) * 2.0d);
            this.c = sqrt2;
            if (sqrt2 < 1.0d) {
                double sqrt3 = Math.sqrt(1.0d - (sqrt2 * sqrt2)) * sqrt;
                this.d = sqrt3;
                this.e = 1.0d;
                double d2 = -f4;
                Double.isNaN(d2);
                this.f = ((sqrt2 * sqrt) + d2) / sqrt3;
                return;
            }
            this.d = 0.0d;
            this.e = 1.0d;
            double d3 = -f4;
            Double.isNaN(d3);
            this.f = d3 + sqrt;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class f implements Interpolator {
        private double f;
        private double g;
        private double h;
        private double i;
        private double j;
        private double k;

        double d(double d, double d2) {
            double d3 = d;
            for (int i = 0; i < 8; i++) {
                double a2 = a(d3) - d;
                if (Math.abs(a2) < d2) {
                    return d3;
                }
                double c = c(d3);
                if (Math.abs(c) < 1.0E-6d) {
                    break;
                }
                d3 -= a2 / c;
            }
            double d4 = 0.0d;
            double d5 = 1.0d;
            if (d < 0.0d) {
                return 0.0d;
            }
            if (d > 1.0d) {
                return 1.0d;
            }
            double d6 = d;
            while (d4 < d5) {
                double a3 = a(d6);
                if (Math.abs(a3 - d) < d2) {
                    return d6;
                }
                if (d > a3) {
                    d4 = d6;
                } else {
                    d5 = d6;
                }
                d6 = ((d5 - d4) * 0.5d) + d4;
            }
            return d6;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) e(f);
        }

        double a(double d) {
            return ((((this.f * d) + this.g) * d) + this.h) * d;
        }

        double b(double d) {
            return ((((this.i * d) + this.j) * d) + this.k) * d;
        }

        double c(double d) {
            return (((this.f * 3.0d * d) + (this.g * 2.0d)) * d) + this.h;
        }

        f(double d, double d2, double d3, double d4) {
            double d5 = d * 3.0d;
            this.h = d5;
            double d6 = ((d3 - d) * 3.0d) - d5;
            this.g = d6;
            this.f = (1.0d - d5) - d6;
            double d7 = d2 * 3.0d;
            this.k = d7;
            double d8 = ((d4 - d2) * 3.0d) - d7;
            this.j = d8;
            this.i = (1.0d - d7) - d8;
        }

        double e(double d) {
            return b(d(d, 1.0E-6d));
        }
    }

    public static Parser.Node a(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        return new Parser.Node(new LinearInterpolator().getInterpolation((float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 0)).n));
    }

    public static Parser.Node b(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        double d2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 0)).n;
        float[] fArr = r;
        return new Parser.Node(android.support.v4.view.b.f.a(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 2), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 3)).getInterpolation((float) d2));
    }

    public static Parser.Node c(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        double d2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 0)).n;
        float[] fArr = s;
        return new Parser.Node(android.support.v4.view.b.f.a(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 2), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 3)).getInterpolation((float) d2));
    }

    public static Parser.Node d(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        double d2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 0)).n;
        float[] fArr = t;
        return new Parser.Node(android.support.v4.view.b.f.a(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 2), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 3)).getInterpolation((float) d2));
    }

    public static Parser.Node e(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        double d2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 0)).n;
        float[] fArr = u;
        return new Parser.Node(android.support.v4.view.b.f.a(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 2), com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 3)).getInterpolation((float) d2));
    }

    public static Parser.Node h(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node;
        int a2;
        Parser.Node node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        Parser.Node node3 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
        Parser.Node node4 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2);
        Parser.Node node5 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 3);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 4) {
            node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 4);
        } else {
            node = null;
        }
        if (!TextUtils.isEmpty(node2.getString())) {
            LinearInterpolator linearInterpolator = new LinearInterpolator();
            long d2 = node3.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            com.xunmeng.pinduoduo.lego.v8.core.k cj = cVar.cj();
            cj.f(ofFloat, cVar);
            if (node != null) {
                a2 = cj.b(node.toInt(), ofFloat);
            } else {
                a2 = cj.a(ofFloat);
            }
            b bVar = new b(node5, cVar, node2.toString(), node4, fVar, a2);
            ofFloat.setDuration(d2);
            ofFloat.setInterpolator(linearInterpolator);
            ofFloat.addUpdateListener(bVar);
            ofFloat.addListener(bVar);
            ofFloat.start();
            return new Parser.Node(a2);
        }
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node n(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        return Parser.Node.newMapNode(com.xunmeng.pinduoduo.lego.v8.a.a.b((float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2)).c(), ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getHashMap(), ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).getHashMap()));
    }

    public static void o(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        HashMap<ah, ah> d2 = com.xunmeng.pinduoduo.lego.v8.a.a.d((float) ar.n(2, fVar).br(), ah.bG(ar.n(0, fVar)), ah.bG(ar.n(1, fVar)));
        ah bf = ah.bf(d2.entrySet().size() * 2, fVar);
        for (Map.Entry<ah, ah> entry : d2.entrySet()) {
            bf.bN(entry.getKey());
            bf.bN(entry.getValue());
        }
        ar.h(bf, fVar);
    }

    public static Parser.Node p(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        return new Parser.Node(new e((float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 3)).c()).a((float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 4)).c()));
    }

    public static void q(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.d(new e((float) ar.n(0, fVar).br(), (float) ar.n(1, fVar).br(), (float) ar.n(2, fVar).br(), (float) ar.n(3, fVar).br()).a((float) ar.n(4, fVar).br()), fVar);
    }

    public static Parser.Node j(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node;
        int a2;
        Parser.Node node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        Parser.Node node3 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
        Parser.Node node4 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2);
        Parser.Node node5 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 3);
        Parser.Node node6 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 4);
        Parser.Node node7 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 5);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 6) {
            node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 6);
        } else {
            node = null;
        }
        long d2 = node5.d();
        if (node6.q == null) {
            return new Parser.Node(0L);
        }
        f fVar2 = new f((float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node6.q, 0)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node6.q, 1)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node6.q, 2)).c(), (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node6.q, 3)).c());
        String string = node2.getString();
        if (!TextUtils.isEmpty(string)) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            com.xunmeng.pinduoduo.lego.v8.core.k cj = cVar.cj();
            cj.f(ofFloat, cVar);
            if (node != null) {
                a2 = cj.b(node.toInt(), ofFloat);
            } else {
                a2 = cj.a(ofFloat);
            }
            a aVar = new a(a2, cVar, fVar2, string, node3.getHashMap(), node4.getHashMap(), node7);
            ofFloat.setInterpolator(fVar2);
            if (d2 > 16) {
                d2 -= 16;
            }
            ofFloat.setDuration(d2);
            ofFloat.addUpdateListener(aVar);
            ofFloat.addListener(aVar);
            ofFloat.start();
            return new Parser.Node(a2);
        }
        return new Parser.Node(0L);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ah ahVar;
        int a2;
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        ah n3 = ar.n(2, fVar);
        ah n4 = ar.n(3, fVar);
        ah n5 = ar.n(4, fVar);
        ah aM = ah.aM(ar.n(5, fVar));
        if (ar.m(fVar) > 6) {
            ahVar = ar.n(6, fVar);
        } else {
            ahVar = null;
        }
        long bu = n4.bu();
        f fVar2 = new f((float) ((ah) n5.aE[0]).br(), (float) ((ah) n5.aE[1]).br(), (float) ((ah) n5.aE[2]).br(), (float) ((ah) n5.aE[3]).br());
        String aO = n.aO();
        if (!TextUtils.isEmpty(aO)) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            com.xunmeng.pinduoduo.lego.v8.core.k cj = cVar.cj();
            cj.f(ofFloat, cVar);
            if (ahVar != null) {
                a2 = cj.b(ahVar.bt(), ofFloat);
            } else {
                a2 = cj.a(ofFloat);
            }
            d dVar = new d(a2, cVar, fVar2, aO, ah.bG(n2), ah.bG(n3), aM);
            ofFloat.setInterpolator(fVar2);
            if (bu > 16) {
                bu -= 16;
            }
            ofFloat.setDuration(bu);
            ofFloat.addUpdateListener(dVar);
            ofFloat.addListener(dVar);
            ofFloat.start();
            ar.c(a2, fVar);
            return;
        }
        ar.c(0L, fVar);
    }

    public static Parser.Node l(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar == null) {
            return Parser.Node.undefinedNode();
        }
        return new Parser.Node(cVar.cj().c(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).toInt()));
    }

    public static void m(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar == null) {
            ar.k(fVar);
            return;
        }
        ar.c(cVar.cj().c(ar.n(0, fVar).bt()), fVar);
    }

    private static float v(double d2) {
        if (d2 < 0.0d) {
            return 0.0f;
        }
        if (d2 > 1.0d) {
            return 1.0f;
        }
        return (float) d2;
    }

    public static Parser.Node f(ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList) < 5) {
            com.xunmeng.pinduoduo.lego.log.d.e("LegoTimingFunction", "cubicBezier function receive arguments length = " + com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList) + ". Not support!");
            return new Parser.Node(0.0d);
        }
        return new Parser.Node(new f(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 0)).c(), ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 1)).c(), ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 2)).c(), ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 3)).c()).e(v(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, 4)).c())));
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int m = ar.m(fVar);
        if (m < 5) {
            com.xunmeng.pinduoduo.lego.log.d.e("LegoTimingFunction", "cubicBezier function receive arguments length = " + m + ". Not support!");
            ar.d(0.0d, fVar);
            return;
        }
        ar.d(new f(ar.n(0, fVar).br(), ar.n(1, fVar).br(), ar.n(2, fVar).br(), ar.n(3, fVar).br()).e(v(ar.n(4, fVar).br())), fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int a2;
        if (cVar.aX()) {
            cVar.bz().f(cVar, cVar.bI(), 151501, "__bezier.animate2 m2无实现");
        }
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        ah n3 = ar.n(2, fVar);
        ah n4 = ar.n(3, fVar);
        ah ahVar = null;
        if (ar.m(fVar) > 4) {
            ahVar = ar.n(4, fVar);
        }
        if (!TextUtils.isEmpty(n.aO())) {
            LinearInterpolator linearInterpolator = new LinearInterpolator();
            long bu = n2.bu();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            com.xunmeng.pinduoduo.lego.v8.core.k cj = cVar.cj();
            cj.f(ofFloat, cVar);
            if (ahVar != null) {
                a2 = cj.b(ahVar.bt(), ofFloat);
            } else {
                a2 = cj.a(ofFloat);
            }
            C0704c c0704c = new C0704c(n4, cVar, n.toString(), n3, fVar, a2);
            ofFloat.setDuration(bu);
            ofFloat.setInterpolator(linearInterpolator);
            ofFloat.addUpdateListener(c0704c);
            ofFloat.addListener(c0704c);
            ofFloat.start();
            ar.c(a2, fVar);
            return;
        }
        ar.k(fVar);
    }
}
