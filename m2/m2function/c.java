package com.xunmeng.pinduoduo.m2.m2function;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static void d(final com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        final com.xunmeng.pinduoduo.m2.core.ah ahVar;
        com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(ar.n(0, fVar).aQ(), BaseFragment.EXTRA_KEY_PUSH_URL);
        if (ahVar2 == null) {
            ar.k(fVar);
            return;
        }
        final String aO = ahVar2.aO();
        if (ar.m(fVar) > 1) {
            ahVar = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(1, fVar));
        } else {
            ahVar = null;
        }
        if (ahVar != null) {
            com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.c.3
                @Override // java.lang.Runnable
                public void run() {
                    String resourceFromSourceCache = GlideUtils.getResourceFromSourceCache(com.xunmeng.pinduoduo.lego.v8.core.c.this.bI(), aO);
                    if (!TextUtils.isEmpty(resourceFromSourceCache) && com.xunmeng.pinduoduo.aop_defensor.l.G(new File(resourceFromSourceCache))) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(resourceFromSourceCache, options);
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new com.xunmeng.pinduoduo.m2.core.ah("width"), new com.xunmeng.pinduoduo.m2.core.ah(options.outWidth));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new com.xunmeng.pinduoduo.m2.core.ah("height"), new com.xunmeng.pinduoduo.m2.core.ah(options.outHeight));
                        final com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr = {com.xunmeng.pinduoduo.m2.core.ah.ba(hashMap)};
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.c.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    fVar.Q(ahVar, ahVarArr);
                                } catch (Exception e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                            }
                        });
                        return;
                    }
                    final com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr2 = {com.xunmeng.pinduoduo.m2.core.ah.bk()};
                    com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.c.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                fVar.Q(ahVar, ahVarArr2);
                            } catch (Exception e) {
                                ThrowableExtension.printStackTrace(e);
                            }
                        }
                    });
                }
            });
        }
        com.bumptech.glide.a.a isInMemoryCache = GlideUtils.isInMemoryCache(cVar.bI(), aO);
        if (isInMemoryCache.a()) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new com.xunmeng.pinduoduo.m2.core.ah("width"), new com.xunmeng.pinduoduo.m2.core.ah(isInMemoryCache.b()));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new com.xunmeng.pinduoduo.m2.core.ah("height"), new com.xunmeng.pinduoduo.m2.core.ah(isInMemoryCache.c()));
            ar.h(com.xunmeng.pinduoduo.m2.core.ah.ba(hashMap), fVar);
            return;
        }
        ar.k(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.xunmeng.el.v8.core.f r16, com.xunmeng.pinduoduo.lego.v8.core.c r17) {
        /*
            r0 = r16
            r1 = r17
            r2 = 0
            com.xunmeng.pinduoduo.m2.core.ah r3 = com.xunmeng.pinduoduo.m2.core.ar.n(r2, r0)
            int r4 = com.xunmeng.pinduoduo.m2.core.ar.m(r16)
            r5 = 0
            r6 = 1
            if (r4 <= r6) goto L16
            com.xunmeng.pinduoduo.m2.core.ah r4 = com.xunmeng.pinduoduo.m2.core.ar.n(r6, r0)
            goto L17
        L16:
            r4 = r5
        L17:
            int r7 = r3.aJ
            com.xunmeng.pinduoduo.m2.core.ah r7 = com.xunmeng.pinduoduo.m2.core.ah.bf(r7, r0)
            if (r4 == 0) goto L35
            java.util.Map r4 = r4.aQ()
            if (r4 == 0) goto L2e
            java.lang.String r5 = "destination"
            java.lang.Object r4 = com.xunmeng.pinduoduo.aop_defensor.l.h(r4, r5)
            r5 = r4
            com.xunmeng.pinduoduo.m2.core.ah r5 = (com.xunmeng.pinduoduo.m2.core.ah) r5
        L2e:
            if (r5 == 0) goto L35
            int r4 = r5.bt()
            goto L36
        L35:
            r4 = 0
        L36:
            r5 = 3
            java.lang.String[] r8 = new java.lang.String[r5]
            java.lang.String r9 = "url"
            r8[r2] = r9
            java.lang.String r9 = "watermark"
            r8[r6] = r9
            java.lang.String r9 = "imageSize"
            r10 = 2
            r8[r10] = r9
            r9 = 4
            java.lang.String[] r11 = new java.lang.String[r9]
            java.lang.String r12 = "width"
            r11[r2] = r12
            java.lang.String r12 = "height"
            r11[r6] = r12
            java.lang.String r6 = "radius"
            r11[r10] = r6
            java.lang.String r6 = "sigma"
            r11[r5] = r6
            java.lang.String[] r6 = new java.lang.String[r5]
            double[] r10 = new double[r9]
            r12 = 0
        L5e:
            int r13 = r3.aJ
            if (r12 >= r13) goto Lb2
            java.lang.Object[] r13 = r3.aE
            r13 = r13[r12]
            com.xunmeng.pinduoduo.m2.core.ah r13 = (com.xunmeng.pinduoduo.m2.core.ah) r13
            java.util.Map r13 = r13.aQ()
            java.lang.String r14 = ""
            if (r1 == 0) goto La6
            r15 = 0
        L71:
            if (r15 >= r5) goto L89
            r2 = r8[r15]
            java.lang.Object r2 = com.xunmeng.pinduoduo.aop_defensor.l.h(r13, r2)
            com.xunmeng.pinduoduo.m2.core.ah r2 = (com.xunmeng.pinduoduo.m2.core.ah) r2
            if (r2 == 0) goto L82
            java.lang.String r2 = r2.aO()
            goto L83
        L82:
            r2 = r14
        L83:
            r6[r15] = r2
            int r15 = r15 + 1
            r2 = 0
            goto L71
        L89:
            r2 = 0
        L8a:
            if (r2 >= r9) goto La2
            r14 = r11[r2]
            java.lang.Object r14 = com.xunmeng.pinduoduo.aop_defensor.l.h(r13, r14)
            com.xunmeng.pinduoduo.m2.core.ah r14 = (com.xunmeng.pinduoduo.m2.core.ah) r14
            if (r14 == 0) goto L9b
            double r14 = r14.br()
            goto L9d
        L9b:
            r14 = 0
        L9d:
            r10[r2] = r14
            int r2 = r2 + 1
            goto L8a
        La2:
            java.lang.String r14 = xmg.mobilebase.lego.a.j.b(r1, r6, r10, r4)
        La6:
            com.xunmeng.pinduoduo.m2.core.ah r2 = new com.xunmeng.pinduoduo.m2.core.ah
            r2.<init>(r14)
            r7.bN(r2)
            int r12 = r12 + 1
            r2 = 0
            goto L5e
        Lb2:
            com.xunmeng.pinduoduo.m2.core.ar.h(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.c.a(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c):void");
    }

    public static void c(final com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        final com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(1, fVar));
        if (ar.m(fVar) > 2) {
            ahVar = ar.n(2, fVar);
        } else {
            ahVar = null;
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar2 = ahVar;
        com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(n.aJ, fVar);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final int i = n.aJ;
        int i2 = 0;
        while (i2 < n.aJ) {
            final CopyOnWriteArrayList copyOnWriteArrayList3 = copyOnWriteArrayList;
            int i3 = i2;
            bf.bN(new com.xunmeng.pinduoduo.m2.core.ah(e(cVar, new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.m2.m2function.c.2
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    if (obj instanceof String) {
                        copyOnWriteArrayList2.add(new com.xunmeng.pinduoduo.m2.core.ah((String) obj));
                    }
                    if (atomicInteger.addAndGet(1) == i) {
                        final com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr = {com.xunmeng.pinduoduo.m2.core.ah.bh(copyOnWriteArrayList3), com.xunmeng.pinduoduo.m2.core.ah.bh(copyOnWriteArrayList2)};
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.c.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    fVar.Q(aM, ahVarArr);
                                } catch (Exception e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                            }
                        });
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.fchImg", "fetchImage success: " + obj2);
                    if (obj2 instanceof String) {
                        copyOnWriteArrayList3.add(new com.xunmeng.pinduoduo.m2.core.ah((String) obj2));
                    }
                    if (atomicInteger.addAndGet(1) == i) {
                        final com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr = {com.xunmeng.pinduoduo.m2.core.ah.bh(copyOnWriteArrayList3), com.xunmeng.pinduoduo.m2.core.ah.bh(copyOnWriteArrayList2)};
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.c.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    fVar.Q(aM, ahVarArr);
                                } catch (Exception e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                            }
                        });
                    }
                    return false;
                }
            }, (com.xunmeng.pinduoduo.m2.core.ah) n.aE[i3], ahVar2)));
            i2 = i3 + 1;
            copyOnWriteArrayList = copyOnWriteArrayList;
        }
        ar.h(bf, fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(com.xunmeng.pinduoduo.lego.v8.core.c r2, com.xunmeng.pinduoduo.glide.GlideUtils.Listener r3, com.xunmeng.pinduoduo.m2.core.ah r4, com.xunmeng.pinduoduo.m2.core.ah r5) {
        /*
            java.lang.String r0 = ""
            if (r2 == 0) goto Lb
            boolean r1 = h(r2, r4)
            if (r1 == 0) goto Lb
            return r0
        Lb:
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r2 = f(r2, r4)
            if (r2 == 0) goto L50
            r4 = 0
            if (r5 == 0) goto L2b
            java.util.Map r5 = r5.aQ()
            if (r5 == 0) goto L23
            java.lang.String r0 = "destination"
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.h(r5, r0)
            com.xunmeng.pinduoduo.m2.core.ah r5 = (com.xunmeng.pinduoduo.m2.core.ah) r5
            goto L24
        L23:
            r5 = 0
        L24:
            if (r5 == 0) goto L2b
            int r5 = r5.bt()
            goto L2c
        L2b:
            r5 = 0
        L2c:
            r0 = 1
            if (r5 == r0) goto L42
            r0 = 2
            if (r5 == r0) goto L38
            com.bumptech.glide.load.engine.DiskCacheStrategy r4 = com.bumptech.glide.load.engine.DiskCacheStrategy.ALL
            r2.diskCacheStrategy(r4)
            goto L47
        L38:
            com.bumptech.glide.load.engine.DiskCacheStrategy r5 = com.bumptech.glide.load.engine.DiskCacheStrategy.ALL
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r5 = r2.diskCacheStrategy(r5)
            r5.memoryCache(r4)
            goto L47
        L42:
            com.bumptech.glide.load.engine.DiskCacheStrategy r4 = com.bumptech.glide.load.engine.DiskCacheStrategy.NONE
            r2.diskCacheStrategy(r4)
        L47:
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r2 = r2.listener(r3)
            java.lang.String r2 = r2.preload()
            return r2
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.c.e(com.xunmeng.pinduoduo.lego.v8.core.c, com.xunmeng.pinduoduo.glide.GlideUtils$Listener, com.xunmeng.pinduoduo.m2.core.ah, com.xunmeng.pinduoduo.m2.core.ah):java.lang.String");
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        if (com.xunmeng.pinduoduo.m2.core.a.u()) {
            a(fVar, cVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (ar.m(fVar) > 1) {
            ahVar = ar.n(1, fVar);
        } else {
            ahVar = null;
        }
        com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(n.aJ, fVar);
        for (int i = 0; i < n.aJ; i++) {
            bf.bN(new com.xunmeng.pinduoduo.m2.core.ah(e(cVar, new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.m2.m2function.c.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.fchImg", "fetchImage success: " + obj2);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    return false;
                }
            }, (com.xunmeng.pinduoduo.m2.core.ah) n.aE[i], ahVar)));
        }
        ar.h(bf, fVar);
    }

    public static GlideUtils.Builder f(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        String str;
        double d;
        Map<Object, com.xunmeng.pinduoduo.m2.core.ah> aQ = ahVar.aQ();
        com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, BaseFragment.EXTRA_KEY_PUSH_URL);
        if (ahVar2 != null) {
            str = ahVar2.aO();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) || cVar.bI() == null) {
            return null;
        }
        GlideUtils.Builder priority = GlideUtils.with(cVar.bI()).priority(Priority.IMMEDIATE);
        com.xunmeng.pinduoduo.m2.core.ah ahVar3 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "watermark");
        if (ahVar3 != null) {
            priority.watermark(ahVar3.aO());
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar4 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "width");
        if (ahVar4 != null) {
            d = ahVar4.br();
            if (d > 0.0d) {
                d = com.xunmeng.pinduoduo.lego.v8.parser.d.b(d, cVar);
            }
        } else {
            d = 0.0d;
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar5 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "imageSize");
        if (ahVar5 != null) {
            String aO = ahVar5.aO();
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(aO)) {
                case -1008505828:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "full_screen")) {
                        c = 4;
                        break;
                    }
                    break;
                case -892206753:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "quarter_screen")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3005871:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "auto")) {
                        c = 0;
                        break;
                    }
                    break;
                case 827041348:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "third_screen")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1379043793:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "original")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1755901432:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "half_screen")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4) {
                                priority.imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN);
                            }
                        } else {
                            priority.imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN);
                        }
                    } else {
                        priority.imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
                    }
                } else {
                    priority.imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN);
                }
            } else if (d > 0.0d) {
                priority.width((int) d);
            }
        } else if (d > 0.0d) {
            priority.width((int) d);
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar6 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "radius");
        if (ahVar6 != null) {
            priority.gaussRadius((int) ahVar6.br());
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar7 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "sigma");
        if (ahVar7 != null) {
            priority.gaussSigma((int) ahVar7.br());
        }
        return priority.load(str);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 1) {
            ar.f(false, fVar);
            return;
        }
        GlideUtils.Builder f = f(cVar, ar.n(0, fVar));
        if (f != null) {
            ar.f(GlideUtils.isExistsLocalImageCache(cVar.bI(), f.getRealLoadUrl()), fVar);
            return;
        }
        ar.f(false, fVar);
    }

    private static boolean h(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        String str;
        int i;
        Map<Object, com.xunmeng.pinduoduo.m2.core.ah> aQ = ahVar.aQ();
        com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, BaseFragment.EXTRA_KEY_PUSH_URL);
        if (ahVar2 != null) {
            str = ahVar2.aO();
        } else {
            str = null;
        }
        int i2 = 0;
        if (!com.xunmeng.pinduoduo.lego.b.a.a(str) || cVar.bI() == null) {
            return false;
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar3 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "width");
        if (ahVar3 != null) {
            i = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar3.br(), cVar);
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar4 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "height");
        if (ahVar4 != null) {
            i2 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar4.br(), cVar);
        }
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.fchImg", "loadBase64 width: " + i + ", height is " + i2);
        GlideUtils.preloadBase64StringImageResource(cVar.bI(), str, i, i2);
        return true;
    }
}
