package com.xunmeng.pinduoduo.goods.p;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.util.az;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private e d;
    private View[] e;
    private View[] f;
    private k[] g;
    private k[] h;
    private ViewTreeObserver.OnGlobalLayoutListener i;

    public void a(final e eVar, final h[] hVarArr, final h[] hVarArr2) {
        final int i;
        final View a2 = az.a(eVar.m);
        if (a2 == null) {
            String b = az.b(eVar.m);
            Logger.logI("GoodsDetail.PageLoadDetectorManager", "start decorView == null, reason: " + b, "0");
            return;
        }
        if (eVar.m != null) {
            i = l.q(eVar.m);
        } else {
            i = 0;
        }
        this.d = eVar;
        this.i = new ViewTreeObserver.OnGlobalLayoutListener(this, eVar, hVarArr, a2, i, hVarArr2) { // from class: com.xunmeng.pinduoduo.goods.p.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16115a;
            private final e b;
            private final h[] c;
            private final View d;
            private final int e;
            private final h[] f;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.f16115a.c(this.b, this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16115a = this;
                this.b = eVar;
                this.c = hVarArr;
                this.d = a2;
                this.e = i;
                this.f = hVarArr2;
            }
        };
        a2.getViewTreeObserver().addOnGlobalLayoutListener(this.i);
    }

    public void b() {
        View a2;
        e eVar = this.d;
        if (eVar != null && (a2 = az.a(eVar.m)) != null && this.i != null) {
            a2.getViewTreeObserver().removeGlobalOnLayoutListener(this.i);
            this.i = null;
        }
        k[] kVarArr = this.h;
        if (kVarArr != null) {
            for (k kVar : kVarArr) {
                if (kVar != null) {
                    kVar.j();
                }
            }
        }
        k[] kVarArr2 = this.g;
        if (kVarArr2 != null) {
            for (k kVar2 : kVarArr2) {
                if (kVar2 != null) {
                    kVar2.j();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(final e eVar, final h[] hVarArr, View view, final int i, final h[] hVarArr2) {
        String str;
        String str2;
        e eVar2 = eVar;
        if (eVar2.c == 0 && eVar2.f == 0) {
            if (this.e == null) {
                this.e = new View[hVarArr.length];
            }
            int i2 = 0;
            int i3 = 0;
            while (true) {
                View[] viewArr = this.e;
                str = "GoodsDetail.PageLoadDetectorManager";
                if (i3 >= viewArr.length) {
                    break;
                }
                if (viewArr[i3] == null) {
                    long nanoTime = System.nanoTime();
                    this.e[i3] = hVarArr[i3].a(view);
                    eVar2.i++;
                    eVar2.j = (eVar2.j + System.nanoTime()) - nanoTime;
                    if (this.e[i3] != null) {
                        Logger.logI("GoodsDetail.PageLoadDetectorManager", "[" + i + "] found successView " + i3, "0");
                        if (this.g == null) {
                            this.g = new k[hVarArr.length];
                        }
                        final int i4 = i3;
                        this.g[i3] = new k() { // from class: com.xunmeng.pinduoduo.goods.p.a.1
                            @Override // com.xunmeng.pinduoduo.goods.p.k
                            public void f() {
                                if (eVar.c == 0 && eVar.f == 0) {
                                    eVar.e = hVarArr[i4].b();
                                    eVar.d = i4;
                                    eVar.c = SystemClock.elapsedRealtime() - eVar.f16117a;
                                    Logger.logI("GoodsDetail.PageLoadDetectorManager", com.xunmeng.pinduoduo.aop_defensor.h.h("[%s] page success(%s | %s): %s", Integer.valueOf(i), Integer.valueOf(eVar.d), eVar.e, Long.valueOf(eVar.c)), "0");
                                }
                            }
                        };
                        this.g[i3].i(this.e[i3]);
                    } else {
                        Logger.logI("GoodsDetail.PageLoadDetectorManager", "[" + i + "] can not find successView " + i3, "0");
                    }
                }
                i3++;
            }
            if (this.f == null) {
                this.f = new View[hVarArr2.length];
            }
            while (true) {
                View[] viewArr2 = this.f;
                if (i2 < viewArr2.length) {
                    if (viewArr2[i2] == null) {
                        long nanoTime2 = System.nanoTime();
                        this.f[i2] = hVarArr2[i2].a(view);
                        eVar2.k++;
                        eVar2.l = (eVar2.l + System.nanoTime()) - nanoTime2;
                        if (this.f[i2] != null) {
                            Logger.logI(str, "[" + i + "] found failView " + i2, "0");
                            if (this.h == null) {
                                this.h = new k[hVarArr2.length];
                            }
                            final int i5 = i2;
                            str2 = str;
                            this.h[i2] = new k() { // from class: com.xunmeng.pinduoduo.goods.p.a.2
                                @Override // com.xunmeng.pinduoduo.goods.p.k
                                public void f() {
                                    if (eVar.c == 0 && eVar.f == 0) {
                                        eVar.h = hVarArr2[i5].b();
                                        eVar.g = i5;
                                        eVar.f = SystemClock.elapsedRealtime() - eVar.f16117a;
                                        Logger.logI("GoodsDetail.PageLoadDetectorManager", com.xunmeng.pinduoduo.aop_defensor.h.h("[%s] page failed(%s | %s): %s", Integer.valueOf(i), Integer.valueOf(eVar.g), eVar.h, Long.valueOf(eVar.f)), "0");
                                    }
                                }
                            };
                            this.h[i2].i(this.f[i2]);
                        } else {
                            str2 = str;
                            Logger.logI(str2, "[" + i + "] can not find failView " + i2, "0");
                        }
                    } else {
                        str2 = str;
                    }
                    i2++;
                    str = str2;
                    eVar2 = eVar;
                } else {
                    return;
                }
            }
        }
    }
}
