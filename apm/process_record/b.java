package com.xunmeng.pinduoduo.apm.process_record;

import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static volatile b c;

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    public ProcessRecord b() {
        try {
            File c2 = c.c();
            if (c2 == null) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.ProcessRecordPlugin", "not get last process record file!");
                return null;
            }
            return c.d(c2);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.ProcessRecordPlugin", "getLastProcessRecord error!", th);
            return null;
        }
    }

    private b() {
    }
}
