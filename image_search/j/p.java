package com.xunmeng.pinduoduo.image_search.j;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.image_search.new_version.at;
import java.util.Collections;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {
    private static final int e = com.xunmeng.pinduoduo.app_search_common.b.a.g;
    private static final int f = com.xunmeng.pinduoduo.app_search_common.b.a.k;
    private static final int g = com.xunmeng.pinduoduo.app_search_common.b.a.n;
    private static final double h = Math.pow(ScreenUtil.getDisplayDensity() * 80.0f, 2.0d);
    private final Rect i;
    private int j;
    private Rect k;
    private Rect m = new Rect();
    private Random l = new Random();
    private Set<com.xunmeng.pinduoduo.image_search.entity.d> n = Collections.newSetFromMap(new ConcurrentHashMap());
    private Set<com.xunmeng.pinduoduo.image_search.entity.d> o = Collections.newSetFromMap(new ConcurrentHashMap());
    private Set<com.xunmeng.pinduoduo.image_search.entity.d> p = Collections.newSetFromMap(new ConcurrentHashMap());
    private Set<com.xunmeng.pinduoduo.image_search.entity.d> q = Collections.newSetFromMap(new ConcurrentHashMap());
    private int r = (this.l.nextInt(400) * 2) + 400;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00aa, code lost:
        if (r8 <= 0) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(long r8, android.graphics.Rect r10, android.graphics.Canvas r11, android.graphics.Paint r12) {
        /*
            r7 = this;
            r0 = 1
            r12.setAntiAlias(r0)
            int r1 = r7.j
            r12.setColor(r1)
            java.util.Set<com.xunmeng.pinduoduo.image_search.entity.d> r1 = r7.p
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = 0
        L11:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r1.next()
            com.xunmeng.pinduoduo.image_search.entity.d r4 = (com.xunmeng.pinduoduo.image_search.entity.d) r4
            if (r4 == 0) goto L49
            boolean r5 = r4.e()
            if (r5 == 0) goto L26
            goto L49
        L26:
            int r3 = r4.d()
            r12.setAlpha(r3)
            int r3 = r4.g()
            float r3 = (float) r3
            int r5 = r4.h()
            float r5 = (float) r5
            float r6 = r4.i()
            r11.drawCircle(r3, r5, r6, r12)
            boolean r3 = r4.k()
            if (r3 == 0) goto L47
            r4.b(r8)
        L47:
            r3 = 1
            goto L11
        L49:
            java.util.Set<com.xunmeng.pinduoduo.image_search.entity.d> r5 = r7.q
            r5.add(r4)
            goto L11
        L4f:
            java.util.Set<com.xunmeng.pinduoduo.image_search.entity.d> r1 = r7.o
            java.util.Iterator r1 = r1.iterator()
        L55:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L93
            java.lang.Object r4 = r1.next()
            com.xunmeng.pinduoduo.image_search.entity.d r4 = (com.xunmeng.pinduoduo.image_search.entity.d) r4
            if (r4 == 0) goto L8d
            boolean r5 = r4.e()
            if (r5 != 0) goto L8d
            boolean r5 = r4.k()
            if (r5 == 0) goto L70
            goto L8d
        L70:
            int r3 = r4.d()
            r12.setAlpha(r3)
            int r3 = r4.g()
            float r3 = (float) r3
            int r5 = r4.h()
            float r5 = (float) r5
            float r6 = r4.i()
            r11.drawCircle(r3, r5, r6, r12)
            r4.b(r8)
            r3 = 1
            goto L55
        L8d:
            java.util.Set<com.xunmeng.pinduoduo.image_search.entity.d> r5 = r7.q
            r5.add(r4)
            goto L55
        L93:
            int r11 = r7.v()
            if (r11 == 0) goto Lac
            java.util.Set<com.xunmeng.pinduoduo.image_search.entity.d> r12 = r7.n
            int r12 = r12.size()
            int r12 = r12 / 2
            if (r11 >= r12) goto Lbc
            int r11 = r7.r
            long r11 = (long) r11
            long r11 = r11 - r8
            int r8 = (int) r11
            r7.r = r8
            if (r8 > 0) goto Lbc
        Lac:
            java.util.Random r8 = r7.l
            r9 = 400(0x190, float:5.6E-43)
            int r8 = r8.nextInt(r9)
            int r8 = r8 * 2
            int r8 = r8 + r9
            r7.r = r8
            r7.s(r2, r10)
        Lbc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.j.p.d(long, android.graphics.Rect, android.graphics.Canvas, android.graphics.Paint):boolean");
    }

    private void s(boolean z, Rect rect) {
        int i;
        int i2;
        if (!z) {
            int i3 = 1;
            if (rect.width() > 0) {
                i2 = rect.width();
            } else {
                i2 = 1;
            }
            if (rect.height() > 0) {
                i3 = rect.height();
            }
            for (com.xunmeng.pinduoduo.image_search.entity.d dVar : this.q) {
                dVar.a(this.l.nextInt(i2) + rect.left, this.l.nextInt(i3) + rect.top, 400);
            }
            this.q.clear();
        }
        int i4 = 0;
        for (com.xunmeng.pinduoduo.image_search.entity.d dVar2 : this.n) {
            if (!dVar2.j() && !dVar2.e()) {
                if (dVar2.k()) {
                    i = i4 + 1;
                    if (i4 % 4 == 0) {
                        this.p.add(dVar2);
                        i4 = i;
                    } else {
                        i4 = i;
                    }
                }
                if (!dVar2.k()) {
                    i = i4 + 1;
                    if (i4 % 4 == 0) {
                        this.o.add(dVar2);
                    }
                    i4 = i;
                }
            }
        }
    }

    private void t(Set<com.xunmeng.pinduoduo.image_search.entity.d> set, int i, Rect rect) {
        if (set != null && rect != null) {
            int size = set.size();
            if (size >= i) {
                for (com.xunmeng.pinduoduo.image_search.entity.d dVar : set) {
                    u(dVar, rect);
                }
                return;
            }
            int width = rect.width();
            int height = rect.height();
            if (width > 0 && height > 0) {
                while (size < i) {
                    set.add(com.xunmeng.pinduoduo.image_search.entity.d.c(f, g, e, new Point(this.l.nextInt(width) + rect.left, this.l.nextInt(height) + rect.top), 400));
                    size++;
                }
            }
        }
    }

    private int v() {
        for (com.xunmeng.pinduoduo.image_search.entity.d dVar : this.o) {
            if (!dVar.j() && (dVar.e() || dVar.k())) {
                this.q.add(dVar);
            }
        }
        for (com.xunmeng.pinduoduo.image_search.entity.d dVar2 : this.p) {
            if (!dVar2.j() && dVar2.e()) {
                this.q.add(dVar2);
            } else if (!dVar2.k()) {
                this.o.add(dVar2);
            }
        }
        this.p.removeAll(this.o);
        this.o.removeAll(this.q);
        this.p.removeAll(this.q);
        return this.p.size();
    }

    public void a(Rect rect) {
        Rect rect2 = new Rect(rect);
        int i = f;
        rect2.inset(i, i);
        Rect rect3 = new Rect(this.i);
        this.k = rect3;
        rect3.intersect(rect2);
        Set<com.xunmeng.pinduoduo.image_search.entity.d> set = this.n;
        double width = rect.width() * rect.height();
        double d = h;
        Double.isNaN(width);
        t(set, Math.max((int) (width / d), 24), rect);
        s(true, rect);
    }

    public boolean c(long j, Canvas canvas, Paint paint) {
        return d(j, this.k, canvas, paint);
    }

    public p(Context context, int i) {
        this.j = i;
        this.i = new Rect(com.xunmeng.pinduoduo.app_search_common.b.a.I, com.xunmeng.pinduoduo.app_search_common.b.a.I, ScreenUtil.getDisplayWidth(context) - com.xunmeng.pinduoduo.app_search_common.b.a.I, ScreenUtil.getDisplayHeight(context) - com.xunmeng.pinduoduo.app_search_common.b.a.I);
    }

    private void u(com.xunmeng.pinduoduo.image_search.entity.d dVar, Rect rect) {
        Point f2 = dVar.f();
        if (!rect.contains(f2.x, f2.y)) {
            f2.offset(rect.centerX() - f2.x, rect.centerY() - f2.y);
        }
    }

    public boolean b(long j, at atVar, Canvas canvas, Paint paint) {
        atVar.f().round(this.m);
        return d(j, this.m, canvas, paint);
    }
}
