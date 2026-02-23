package com.xunmeng.pinduoduo.apm.init;

import android.app.Application;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class o implements com.xunmeng.pinduoduo.apm.risk.c.c {
    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public boolean a() {
        return PddPapmHelper.j("ab_risk_plugin_enable_620", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public boolean b() {
        return PddPapmHelper.j("ab_detect_fd_leak_enable_620", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public boolean c() {
        return PddPapmHelper.j("ab_risk_dynamic_so_enable_620", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public boolean d(String str) {
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        if (com.aimi.android.common.util.k.r(n, str)) {
            try {
                com.aimi.android.common.util.k.n(n, str);
                com.xunmeng.pinduoduo.apm.common.b.f("Papm.Risk.DynSoManager", "%s so load success!", str);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.apm.init.o.1
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str2, String str3) {
                String str4 = r2;
                Object[] objArr = new Object[2];
                objArr[0] = str2;
                if (str3 == null) {
                    str3 = com.pushsdk.a.d;
                }
                objArr[1] = str3;
                com.xunmeng.pinduoduo.apm.common.b.k(str4, "%s so fetch fail, msg:%s", objArr);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str2) {
                com.xunmeng.pinduoduo.apm.common.b.f(r2, "%s so fetch success", str2);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z, List list) {
                v.a(this, z, list);
            }
        });
        return false;
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public int e() {
        return com.xunmeng.pinduoduo.apm.risk.c.d.a(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public int f() {
        return com.xunmeng.pinduoduo.apm.risk.c.d.b(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public int g() {
        return com.xunmeng.pinduoduo.apm.risk.c.d.c(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public boolean h() {
        return com.xunmeng.pinduoduo.apm.risk.c.d.d(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public boolean i() {
        return com.xunmeng.pinduoduo.apm.risk.c.d.e(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.c
    public boolean j() {
        return com.xunmeng.pinduoduo.apm.risk.c.d.f(this);
    }
}
