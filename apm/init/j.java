package com.xunmeng.pinduoduo.apm.init;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    private static volatile j c;
    private com.xunmeng.pinduoduo.apm.b.c d = new com.xunmeng.pinduoduo.apm.b.c() { // from class: com.xunmeng.pinduoduo.apm.init.j.1
        @Override // com.xunmeng.pinduoduo.apm.b.c
        public void a(ExceptionBean exceptionBean) {
            if (Build.VERSION.SDK_INT < 21) {
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.OOM", "sdk version < 21, return.");
                return;
            }
            String exceptionName = exceptionBean.getExceptionName();
            if (TextUtils.isEmpty(exceptionName) || !com.xunmeng.pinduoduo.aop_defensor.l.R(exceptionName, OutOfMemoryError.class.getName())) {
                return;
            }
            String id = exceptionBean.getId();
            if (TextUtils.isEmpty(id)) {
                return;
            }
            String k = com.xunmeng.pinduoduo.apm.common.c.h().o().k();
            if (!TextUtils.isEmpty(k) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0", k)) {
                if (!com.xunmeng.pinduoduo.apm.common.c.h().u()) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.OOM", "dumpHprofEnableAfterOOM not main process, return.");
                    return;
                }
                boolean h = PddPapmHelper.h("ab_dump_hprof_after_oom_7090", false);
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.OOM", "dumpHprofEnableAfterOOM: " + h);
                if (!h) {
                    return;
                }
                com.xunmeng.pinduoduo.apm.leak.a.c(id);
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.OOM", "dumpHprofEnableAfterOOM has no userId, return.");
        }

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map d(Throwable th) {
            return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
        }

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map<String, String> b() {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.apm.b.c
        public void c() {
            com.xunmeng.pinduoduo.apm.b.d.a(this);
        }
    };

    public static j a() {
        if (c != null) {
            return c;
        }
        synchronized (j.class) {
            if (c != null) {
                return c;
            }
            c = new j();
            return c;
        }
    }

    private j() {
    }

    public com.xunmeng.pinduoduo.apm.b.c b() {
        return this.d;
    }
}
