package com.xunmeng.pinduoduo.aop_defensor.report;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.g;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static volatile c d;
    private List<AopCrashEntity> e = new ArrayList();

    public static c b() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    d = new c();
                }
            }
        }
        return d;
    }

    public boolean a(int i, String str, Throwable th) {
        for (AopCrashEntity aopCrashEntity : this.e) {
            if (aopCrashEntity.isMatch(i, str, th)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Uy\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
                return true;
            }
        }
        return false;
    }

    private c() {
        f();
        a.f().e("aop_defensor.report_black_list", new g.a(this) { // from class: com.xunmeng.pinduoduo.aop_defensor.report.d
            private final c b;

            @Override // com.xunmeng.pinduoduo.aop_defensor.g.a
            public void a(String str, String str2) {
                this.b.c(str, str2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void f() {
        this.e = JSONFormatUtils.fromJson2List(a.f().c("aop_defensor.report_black_list", com.pushsdk.a.d), AopCrashEntity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void c(String str, String str2) {
        f();
    }
}
