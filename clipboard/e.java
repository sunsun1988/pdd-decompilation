package com.xunmeng.pinduoduo.clipboard;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static Class<com.xunmeng.pinduoduo.clipboard.a.a> b;
    private static volatile com.xunmeng.pinduoduo.clipboard.a.a c;

    public static com.xunmeng.pinduoduo.clipboard.a.a a() {
        if (c == null) {
            synchronized (com.xunmeng.pinduoduo.clipboard.a.a.class) {
                if (c == null) {
                    try {
                        c = b.newInstance();
                    } catch (Exception e) {
                        Logger.e("Clipboard.ClipboardContext", "exception in get ClipboardProvider", e);
                    }
                }
            }
        }
        if (c == null) {
            c = new com.xunmeng.pinduoduo.clipboard.a.b();
        }
        return c;
    }

    private static void d() {
        b = g.class;
    }

    static {
        d();
    }
}
