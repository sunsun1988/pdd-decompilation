package com.xunmeng.pinduoduo.apm.common;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    public static String a(String str, String str2) {
        try {
            return Configuration.getInstance().getConfiguration(str, str2);
        } catch (Throwable th) {
            b.j("Papm.PapmHelper", "getConfiguration error:", th);
            return str2;
        }
    }
}
