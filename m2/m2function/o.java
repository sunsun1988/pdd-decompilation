package com.xunmeng.pinduoduo.m2.m2function;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Debug;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.lego.dependency.IMMKVProvider;
import com.xunmeng.pinduoduo.lego.v8.core.am;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    public static void B(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object f = com.xunmeng.el.v8.c.a.f(ar.n(0, fVar), null);
        if (f instanceof JSONObject) {
            com.xunmeng.pinduoduo.lego.dependency.a.g().ah(cVar, (JSONObject) f);
        }
        ar.k(fVar);
    }

    public static void C(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object f = com.xunmeng.el.v8.c.a.f(ar.n(0, fVar), null);
        if (f instanceof JSONObject) {
            if (fVar.ab()) {
                com.xunmeng.pinduoduo.m2.a aVar = fVar.j;
                aVar.a(fVar, "[clickTrack] stat_track:" + ((JSONObject) f).toString());
            }
            com.xunmeng.pinduoduo.lego.dependency.a.g().aj().d(cVar, (JSONObject) f);
            com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.El", "clickTrack: " + f.toString());
        }
        ar.k(fVar);
    }

    public static void D(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str = null;
        Object f = com.xunmeng.el.v8.c.a.f(ar.n(0, fVar), null);
        if (f instanceof JSONObject) {
            if (ar.m(fVar) > 1) {
                String ahVar = ar.n(1, fVar).toString();
                if (ar.m(fVar) > 2) {
                    str = ar.n(2, fVar).toString();
                }
                if (!TextUtils.isEmpty(ahVar)) {
                    if (fVar.ab()) {
                        com.xunmeng.pinduoduo.m2.a aVar = fVar.j;
                        aVar.a(fVar, "[track] data:" + ((JSONObject) f).toString() + " op:" + ahVar + " subOp:" + str);
                    }
                    JSONObject jSONObject = (JSONObject) f;
                    com.xunmeng.pinduoduo.lego.dependency.a.g().aj().c(cVar, jSONObject, ahVar, str);
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                    bw.c("LegoV8.fun_m2", 180001, "[track] data:" + jSONObject.toString() + " op:" + ahVar + " subOp:" + str);
                }
            } else {
                if (fVar.ab()) {
                    com.xunmeng.pinduoduo.m2.a aVar2 = fVar.j;
                    aVar2.a(fVar, "[track] data:" + ((JSONObject) f).toString());
                }
                JSONObject jSONObject2 = (JSONObject) f;
                com.xunmeng.pinduoduo.lego.dependency.a.g().aj().e(cVar, jSONObject2);
                com.xunmeng.pinduoduo.lego.v8.utils.d bw2 = cVar.bw();
                bw2.c("LegoV8.fun_m2", 180001, "[track] data:" + jSONObject2.toString());
            }
        }
        ar.k(fVar);
    }

    public static void E(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        IMMKVProvider al = com.xunmeng.pinduoduo.lego.dependency.a.g().al(ar.n(0, fVar).aO());
        com.xunmeng.pinduoduo.lego.v8.e.a.b().k(al);
        ar.j(al, fVar);
    }

    public static void F(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(am.a(ar.n(0, fVar).aO()), fVar);
    }

    public static void G(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String[] allKeys = ((IMMKVProvider) ar.n(0, fVar).az).getAllKeys();
        if (allKeys == null) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(allKeys.length, fVar);
        for (String str : allKeys) {
            bf.bN(new com.xunmeng.pinduoduo.m2.core.ah(str));
        }
        ar.h(bf, fVar);
    }

    public static void H(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.f(((IMMKVProvider) ar.n(0, fVar).az).contains(ar.n(1, fVar).aO()), fVar);
    }

    public static void I(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        IMMKVProvider iMMKVProvider = (IMMKVProvider) ar.n(0, fVar).az;
        String aO = ar.n(1, fVar).aO();
        if (ar.m(fVar) > 2) {
            ar.e(iMMKVProvider.getString(aO, ar.n(2, fVar).aO()), fVar);
        } else {
            ar.e(iMMKVProvider.getString(aO), fVar);
        }
    }

    public static void J(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        IMMKVProvider iMMKVProvider = (IMMKVProvider) ar.n(0, fVar).az;
        String aO = ar.n(1, fVar).aO();
        String aO2 = ar.n(2, fVar).aO();
        com.xunmeng.pinduoduo.lego.v8.e.a.b().l(iMMKVProvider, aO, aO2);
        iMMKVProvider.putString(aO, aO2);
        ar.j(iMMKVProvider, fVar);
    }

    public static void K(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        IMMKVProvider iMMKVProvider = (IMMKVProvider) ar.n(0, fVar).az;
        String aO = ar.n(1, fVar).aO();
        iMMKVProvider.remove(aO);
        com.xunmeng.pinduoduo.lego.v8.e.a.b().m(iMMKVProvider, aO);
        ar.j(iMMKVProvider, fVar);
    }

    public static void L(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        IMMKVProvider iMMKVProvider = (IMMKVProvider) ar.n(0, fVar).az;
        iMMKVProvider.clear();
        com.xunmeng.pinduoduo.lego.v8.e.a.b().n(iMMKVProvider);
        ar.j(iMMKVProvider, fVar);
    }

    public static void M(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ((IMMKVProvider) ar.n(0, fVar).az).apply();
        ar.k(fVar);
    }

    public static void N(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.f(((IMMKVProvider) ar.n(0, fVar).az).commit(), fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object aO;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(1, fVar));
        int i = n.aF;
        if (i != 2) {
            if (i != 4) {
                aO = null;
            } else {
                aO = Integer.valueOf(n.bt());
            }
        } else {
            aO = n.aO();
        }
        cVar.cn(aO, aM);
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        String aO = ar.n(0, fVar).aO();
        com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(1, fVar));
        int m = ar.m(fVar);
        com.xunmeng.pinduoduo.m2.core.ah ahVar2 = null;
        if (m >= 4) {
            ahVar2 = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(2, fVar));
            ahVar = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(3, fVar));
        } else if (m >= 3) {
            ahVar2 = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(2, fVar));
            ahVar = null;
        } else {
            ahVar = null;
        }
        cVar.bl().q(aO, aM, ahVar2, ahVar);
        ar.k(fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        cVar.bl().r(ar.n(0, fVar).aO());
        ar.k(fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        String aO = ar.n(0, fVar).aO();
        if (ar.m(fVar) >= 2) {
            ahVar = ar.n(1, fVar);
        } else {
            ahVar = null;
        }
        cVar.bl().s(aO, ahVar);
        ar.k(fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.el.v8.function.j.e(cVar, ar.n(0, fVar).aO());
        ar.k(fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String aO = ar.n(0, fVar).aO();
        if (!TextUtils.isEmpty(aO)) {
            if (!aO.startsWith("pinduoduo://com.xunmeng.pinduoduo/")) {
                aO = "pinduoduo://com.xunmeng.pinduoduo/" + aO;
            }
            Intent intent = new Intent("android.intent.action.VIEW", com.xunmeng.pinduoduo.aop_defensor.r.a(aO));
            if (!(cVar.bI() instanceof Activity)) {
                intent.addFlags(268435456);
            }
            com.xunmeng.pinduoduo.sa.aop.b.a(cVar.bI(), intent, "com.xunmeng.pinduoduo.m2.m2function.f_2#h");
        }
        ar.k(fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.f(com.xunmeng.pinduoduo.lego.dependency.a.g().d(ar.n(0, fVar).toString(), ar.m(fVar) >= 2 ? ar.n(1, fVar).bq() : false), fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.c(System.identityHashCode(ar.n(0, fVar)), fVar);
    }

    public static void y(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.f(!TextUtils.isEmpty(com.xunmeng.pinduoduo.lego.dependency.a.g().M(ar.n(0, fVar).toString())), fVar);
    }

    public static void z(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        ar.e(com.xunmeng.pinduoduo.lego.dependency.a.g().L(n2 + "." + n, com.pushsdk.a.d), fVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void P(com.xunmeng.el.v8.core.f r16, com.xunmeng.pinduoduo.lego.v8.core.c r17) {
        /*
            r1 = r16
            int r0 = com.xunmeng.pinduoduo.m2.core.ar.m(r16)
            r2 = 0
            r3 = 2
            java.lang.String r4 = "all"
            if (r0 <= 0) goto L21
            com.xunmeng.pinduoduo.m2.core.ah r0 = com.xunmeng.pinduoduo.m2.core.ar.n(r2, r1)
            int r5 = r0.aF
            r6 = 7
            if (r5 != r6) goto L16
            goto L21
        L16:
            int r5 = r0.aF
            if (r5 != r3) goto L1f
            java.lang.String r0 = r0.aO()
            goto L22
        L1f:
            r0 = 0
            goto L22
        L21:
            r0 = r4
        L22:
            if (r0 != 0) goto L28
            com.xunmeng.pinduoduo.m2.core.ar.k(r16)
            return
        L28:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lbc
            r5.<init>()     // Catch: java.lang.Exception -> Lbc
            com.xunmeng.pinduoduo.lego.dependency.j r6 = com.xunmeng.pinduoduo.lego.dependency.a.g()     // Catch: java.lang.Exception -> Lbc
            r7 = -1
            int r8 = r0.hashCode()     // Catch: java.lang.Exception -> Lbc
            r9 = 4
            r10 = 3
            r11 = 1
            java.lang.String r12 = "mem"
            java.lang.String r13 = "cpu"
            java.lang.String r14 = "battery"
            java.lang.String r15 = "isRestored"
            switch(r8) {
                case -1129896224: goto L64;
                case -331239923: goto L5c;
                case 96673: goto L55;
                case 98728: goto L4d;
                case 107989: goto L45;
                default: goto L44;
            }
        L44:
            goto L6c
        L45:
            boolean r0 = r0.equals(r12)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto L6c
            r2 = 2
            goto L6d
        L4d:
            boolean r0 = r0.equals(r13)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto L6c
            r2 = 1
            goto L6d
        L55:
            boolean r0 = r0.equals(r4)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto L6c
            goto L6d
        L5c:
            boolean r0 = r0.equals(r14)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto L6c
            r2 = 3
            goto L6d
        L64:
            boolean r0 = r0.equals(r15)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto L6c
            r2 = 4
            goto L6d
        L6c:
            r2 = -1
        L6d:
            if (r2 == 0) goto L98
            if (r2 == r11) goto L90
            if (r2 == r3) goto L88
            if (r2 == r10) goto L80
            if (r2 == r9) goto L78
            goto Lb4
        L78:
            boolean r0 = r17.aH()     // Catch: java.lang.Exception -> Lbc
            r5.put(r15, r0)     // Catch: java.lang.Exception -> Lbc
            goto Lb4
        L80:
            org.json.JSONObject r0 = r6.ap()     // Catch: java.lang.Exception -> Lbc
            r5.put(r14, r0)     // Catch: java.lang.Exception -> Lbc
            goto Lb4
        L88:
            org.json.JSONObject r0 = r6.ao()     // Catch: java.lang.Exception -> Lbc
            r5.put(r12, r0)     // Catch: java.lang.Exception -> Lbc
            goto Lb4
        L90:
            double r2 = r6.an()     // Catch: java.lang.Exception -> Lbc
            r5.put(r13, r2)     // Catch: java.lang.Exception -> Lbc
            goto Lb4
        L98:
            double r2 = r6.an()     // Catch: java.lang.Exception -> Lbc
            r5.put(r13, r2)     // Catch: java.lang.Exception -> Lbc
            org.json.JSONObject r0 = r6.ao()     // Catch: java.lang.Exception -> Lbc
            r5.put(r12, r0)     // Catch: java.lang.Exception -> Lbc
            org.json.JSONObject r0 = r6.ap()     // Catch: java.lang.Exception -> Lbc
            r5.put(r14, r0)     // Catch: java.lang.Exception -> Lbc
            boolean r0 = r17.aH()     // Catch: java.lang.Exception -> Lbc
            r5.put(r15, r0)     // Catch: java.lang.Exception -> Lbc
        Lb4:
            com.xunmeng.pinduoduo.m2.core.ah r0 = com.xunmeng.el.v8.c.a.e(r5)     // Catch: java.lang.Exception -> Lbc
            com.xunmeng.pinduoduo.m2.core.ar.h(r0, r1)     // Catch: java.lang.Exception -> Lbc
            return
        Lbc:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
            java.lang.String r2 = "M2CustomEx.getRuntimeInfo fail"
            r1.R(r2, r0)
            com.xunmeng.pinduoduo.m2.core.ar.k(r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.o.P(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c):void");
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null) {
            cVar.dh(true);
        }
        xmg.mobilebase.lego.c_m2.utils.a.b(cVar);
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n != null && cVar.bm() != null) {
            ar.c(cVar.bm().a(n), fVar);
        }
        ar.k(fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && cVar.by() != null && ar.m(fVar) > 0) {
            cVar.by().ad(ar.n(0, fVar).aO());
        }
        ar.k(fVar);
    }

    public static void n(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && cVar.by() != null && ar.m(fVar) > 0) {
            cVar.by().ae(ar.n(0, fVar).aO());
        }
        ar.k(fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && cVar.by() != null && ar.m(fVar) > 0) {
            Object f = com.xunmeng.el.v8.c.a.f(ar.n(0, fVar), null);
            com.xunmeng.pinduoduo.lego.v8.core.ac by = cVar.by();
            if (f instanceof JSONObject) {
                if (fVar.ab()) {
                    com.xunmeng.pinduoduo.m2.a aVar = fVar.j;
                    aVar.a(fVar, "[monitorWithTag] metrics:" + ((JSONObject) f).toString());
                }
                by.an((JSONObject) f);
            }
        }
        ar.k(fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        long j;
        long j2;
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        if (Build.VERSION.SDK_INT >= 23) {
            j = com.xunmeng.pinduoduo.aop_defensor.h.d(memoryInfo.getMemoryStat("summary.java-heap"));
            j2 = com.xunmeng.pinduoduo.aop_defensor.h.d(memoryInfo.getMemoryStat("summary.native-heap"));
        } else {
            j = memoryInfo.dalvikPrivateDirty;
            j2 = memoryInfo.nativePrivateDirty;
        }
        long j3 = (j + j2) * 1024;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "usedHeapSize", new com.xunmeng.pinduoduo.m2.core.ah(j3));
        PLog.logI("LegoV8.memory", "usedHeapSize: " + j3 + ", java=" + (j / 1024) + "M, native=" + (j2 / 1024) + "M", "0");
        ar.g(hashMap, fVar);
    }

    public static void v(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && cVar.by() != null) {
            cVar.by().W(cVar);
        }
        ar.k(fVar);
    }

    public static void w(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && cVar.by() != null) {
            cVar.by().X();
        }
        ar.k(fVar);
    }

    public static void A(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar.bP() == null) {
            cVar.bw().e("LegoV8.fun_m2", "call Lego_updateState, pageProvider is null");
            ar.k(fVar);
            return;
        }
        Object f = com.xunmeng.el.v8.c.a.f(ar.n(0, fVar), null);
        if (!(f instanceof JSONObject)) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.lego.dependency.a.g().ag(cVar, (JSONObject) f);
        ar.k(fVar);
    }

    public static void O(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 1) {
            ar.k(fVar);
            return;
        }
        String aO = ar.n(0, fVar).aO();
        if (fVar.ab()) {
            com.xunmeng.pinduoduo.m2.a aVar = fVar.j;
            aVar.a(fVar, "[preloadLDS] ssrApi:" + aO);
        }
        com.xunmeng.pinduoduo.lego.dependency.a.g().am(aO);
        ar.k(fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) > 0) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (cVar.bm() != null) {
                cVar.bm().b(n.bt());
            }
        } else if (cVar.bm() != null) {
            cVar.bm().c();
        }
        ar.k(fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.c(com.xunmeng.pinduoduo.lego.dependency.a.g().s(), fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        long br;
        if (ar.m(fVar) < 2) {
            ar.f(false, fVar);
            return;
        }
        HashMap<com.xunmeng.pinduoduo.m2.core.ah, com.xunmeng.pinduoduo.m2.core.ah> aP = ar.n(0, fVar).aP();
        JSONObject jSONObject = new JSONObject();
        for (com.xunmeng.pinduoduo.m2.core.ah ahVar : aP.keySet()) {
            com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aP, ahVar);
            if ("rule".equals(ahVar.aO())) {
                HashMap<com.xunmeng.pinduoduo.m2.core.ah, com.xunmeng.pinduoduo.m2.core.ah> aP2 = ahVar2.aP();
                JSONObject jSONObject2 = new JSONObject();
                for (com.xunmeng.pinduoduo.m2.core.ah ahVar3 : aP2.keySet()) {
                    com.xunmeng.pinduoduo.m2.core.ah ahVar4 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aP2, ahVar3);
                    String aO = ahVar3.aO();
                    aO.hashCode();
                    char c = 65535;
                    switch (aO.hashCode()) {
                        case 100571:
                            if (aO.equals(GestureAction.ACTION_END)) {
                                c = 0;
                                break;
                            }
                            break;
                        case 3522646:
                            if (aO.equals("salt")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 94851343:
                            if (aO.equals("count")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 109757538:
                            if (aO.equals(GestureAction.ACTION_START)) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 2:
                        case 3:
                            jSONObject2.put(ahVar3.aO(), ahVar4.br());
                            break;
                        case 1:
                            jSONObject2.put(ahVar3.aO(), ahVar4.aO());
                            break;
                    }
                }
                jSONObject.put("rule", jSONObject2);
            } else if ("whiteList".equals(ahVar.aO()) || "blackList".equals(ahVar.aO())) {
                if (ahVar2 != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < ahVar2.aJ; i++) {
                        jSONArray.put(((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[i]).br());
                    }
                    jSONObject.put(ahVar.aO(), jSONArray);
                }
            }
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(1, fVar);
        if (n.aF == 2) {
            br = Long.parseLong(n.aO());
        } else {
            br = (long) n.br();
        }
        ar.f(com.xunmeng.pinduoduo.lego.v8.b.d.b(jSONObject, Long.valueOf(br)), fVar);
    }

    public static void o(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str;
        int m = ar.m(fVar);
        if (cVar != null && cVar.by() != null && m > 0) {
            Object f = com.xunmeng.el.v8.c.a.f(ar.n(0, fVar), null);
            int i = 10278;
            if (m > 1) {
                str = ar.n(1, fVar).aO();
            } else {
                str = null;
            }
            if (m > 2) {
                i = ar.n(2, fVar).bt();
            }
            com.xunmeng.pinduoduo.lego.v8.core.ac by = cVar.by();
            if (f instanceof JSONObject) {
                if (fVar.ab()) {
                    fVar.j.a(fVar, "[monitor] param:" + ((JSONObject) f).toString());
                }
                by.ao(i, str, (JSONObject) f, null);
            }
        }
        ar.k(fVar);
    }

    public static void s(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().f()) {
            ar.c(1L, fVar);
        } else if (com.xunmeng.pinduoduo.lego.dependency.a.g().g()) {
            ar.c(2L, fVar);
        } else {
            ar.c(0L, fVar);
        }
    }

    public static void t(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.c(cVar.cF(), fVar);
    }

    public static void u(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Map<String, Object> cG = cVar.cG();
        HashMap hashMap = new HashMap();
        for (String str : cG.keySet()) {
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(cG, str);
            if (h instanceof Number) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, new com.xunmeng.pinduoduo.m2.core.ah(((Number) h).floatValue()));
            } else if (h instanceof String) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, new com.xunmeng.pinduoduo.m2.core.ah(h.toString()));
            }
        }
        ar.g(hashMap, fVar);
    }

    public static void x(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.c(cVar.cO(), fVar);
    }

    public static void a() {
    }
}
