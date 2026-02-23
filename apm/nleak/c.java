package com.xunmeng.pinduoduo.apm.nleak;

import com.xunmeng.pinduoduo.apm.nleak.d;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.apm.nleak.b.b {
    private boolean b(com.xunmeng.pinduoduo.apm.nleak.b.d dVar) {
        if (g(dVar, "DefaultMonitorConfig callback == null")) {
            return false;
        }
        if (!dVar.b() && g(dVar.c(), "Not give so name for hook special so mode!")) {
            return false;
        }
        if (!dVar.d() && g(dVar.e(), "Not give method name for hook and method mode!")) {
            return false;
        }
        return true;
    }

    private boolean g(Object obj, String str) {
        if (obj == null) {
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.NLeak.Strategy", str);
            return true;
        }
        return false;
    }

    private void c(d.a aVar, com.xunmeng.pinduoduo.apm.nleak.b.d dVar) {
        aVar.a(dVar.o());
        com.xunmeng.pinduoduo.apm.common.b.a("Papm.NLeak.Strategy", "hook all so!");
    }

    private void d(d.a aVar, com.xunmeng.pinduoduo.apm.nleak.b.d dVar) {
        String[] c = dVar.c();
        aVar.c(c);
        com.xunmeng.pinduoduo.apm.common.b.a("Papm.NLeak.Strategy", "hook specified sos: " + Arrays.toString(c));
    }

    private void e(d.a aVar, com.xunmeng.pinduoduo.apm.nleak.b.d dVar) {
        aVar.d();
        com.xunmeng.pinduoduo.apm.common.b.a("Papm.NLeak.Strategy", "hookAllMethods");
    }

    private void f(d.a aVar, com.xunmeng.pinduoduo.apm.nleak.b.d dVar) {
        aVar.f(dVar.e());
        com.xunmeng.pinduoduo.apm.common.b.a("Papm.NLeak.Strategy", "hookSpecMethod");
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.b
    public d a(com.xunmeng.pinduoduo.apm.nleak.b.d dVar) {
        if (!b(dVar)) {
            return null;
        }
        d.a aVar = new d.a();
        if (dVar.b()) {
            c(aVar, dVar);
        } else {
            d(aVar, dVar);
        }
        if (dVar.d()) {
            e(aVar, dVar);
        } else {
            f(aVar, dVar);
        }
        aVar.h(dVar.g()).i(dVar.h()).g(dVar.i()).j(dVar.j()).k(dVar.k()).m(dVar.f()).l(dVar.l()).n(dVar.m()).o(dVar.n());
        return aVar.p();
    }
}
