package com.xunmeng.pinduoduo.arch.vita.g;

import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.sensitive_api.storage.l;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static final File c = new File(l.a(PddActivityThread.getApplication(), SceneType.VITA), "patch");
    private final Map<String, b> b = new HashMap();

    public b a(String str) {
        b bVar;
        b bVar2 = (b) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, str);
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (str.intern()) {
            bVar = (b) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, str);
            if (bVar == null) {
                bVar = new b(str, c);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, str, bVar);
            }
        }
        return bVar;
    }

    public c() {
        File file = c;
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072us\u0005\u0007%b", "0", Boolean.valueOf(com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.arch.vita.e.c_0#<init>")));
        }
    }
}
