package com.xunmeng.pinduoduo.event.error;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static b b;

    private static b c() {
        b bVar = b;
        if (bVar != null) {
            return bVar;
        }
        synchronized (a.class) {
            if (b == null) {
                Class<? extends b> cls = com.xunmeng.pinduoduo.event.a.a().c;
                if (cls != null) {
                    try {
                        b = cls.newInstance();
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
                if (b == null) {
                    b = (b) com.xunmeng.pinduoduo.event.b.a.a(b.class);
                }
            }
        }
        return b;
    }

    public static void a(int i, Map<String, String> map) {
        c().a(i, map);
    }
}
