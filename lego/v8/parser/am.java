package com.xunmeng.pinduoduo.lego.v8.parser;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.m2.core.at;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class am {

    /* renamed from: a  reason: collision with root package name */
    static Map<String, a> f16933a = new HashMap();
    final com.xunmeng.pinduoduo.lego.v8.core.c b;
    private final a[] f;
    private final com.xunmeng.pinduoduo.m2.core.ah g;

    private static a h(com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        a aVar = new a(cVar, true);
        aVar.fS(ahVar, cVar);
        return aVar;
    }

    private a i(int i) {
        a h = h((com.xunmeng.pinduoduo.m2.core.ah) this.g.aE[i], this.b);
        synchronized (this.f) {
            a[] aVarArr = this.f;
            a aVar = aVarArr[i];
            if (aVar != null) {
                return aVar;
            }
            aVarArr[i] = h;
            return h;
        }
    }

    public a d(int i) {
        synchronized (this.f) {
            a aVar = this.f[i];
            if (aVar != null) {
                return aVar;
            }
            return i(i);
        }
    }

    private am(a[] aVarArr, com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.f = aVarArr;
        this.g = ahVar;
        this.b = cVar;
    }

    public static am c(String str, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        final com.xunmeng.pinduoduo.m2.core.ah o = at.o(str);
        final am amVar = new am(new a[o.aJ], o, cVar);
        com.xunmeng.pinduoduo.lego.dependency.a.g().o("LegoClassStyleManager", new Runnable(o, amVar) { // from class: com.xunmeng.pinduoduo.lego.v8.parser.an

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.m2.core.ah f16934a;
            private final am b;

            @Override // java.lang.Runnable
            public void run() {
                am.e(this.f16934a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16934a = o;
                this.b = amVar;
            }
        });
        return amVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(com.xunmeng.pinduoduo.m2.core.ah ahVar, am amVar) {
        long currentTimeMillis = System.currentTimeMillis();
        PLog.logI("LegoClassStyleManager", "parser start, size=" + ahVar.aJ, "0");
        for (int i = 0; i < ahVar.aJ; i++) {
            amVar.i(i);
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        PLog.logI("LegoClassStyleManager", "parser end, cost " + (currentTimeMillis2 - currentTimeMillis), "0");
    }
}
