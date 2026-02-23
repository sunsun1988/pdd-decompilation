package com.xunmeng.pinduoduo.sensitive_api;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class o {
    private static volatile h c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h a() {
        if (c == null) {
            synchronized (o.class) {
                if (c == null) {
                    try {
                        c = com.xunmeng.pinduoduo.sensitive_api.e.b.h().a().newInstance();
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
        }
        return c;
    }

    public static boolean b() {
        return false;
    }
}
