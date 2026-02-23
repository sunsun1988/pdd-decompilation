package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private static volatile f d;
    private final com.xunmeng.pinduoduo.sensitive_api_impl.d.a<String> e;
    private final com.xunmeng.pinduoduo.sensitive_api_impl.d.d f;
    private final com.xunmeng.pinduoduo.sensitive_api_impl.d.d g;

    public static f a() {
        if (d == null) {
            synchronized (f.class) {
                if (d == null) {
                    d = new f();
                }
            }
        }
        return d;
    }

    private boolean h() {
        return Boolean.parseBoolean(this.g.b());
    }

    private boolean i() {
        return Boolean.parseBoolean(this.f.b());
    }

    private f() {
        com.xunmeng.pinduoduo.sensitive_api_impl.d.a<String> aVar = new com.xunmeng.pinduoduo.sensitive_api_impl.d.a<>("sensitive_api.external_file_white_list_6700", String.class, com.pushsdk.a.d);
        this.e = aVar;
        com.xunmeng.pinduoduo.sensitive_api_impl.d.d dVar = new com.xunmeng.pinduoduo.sensitive_api_impl.d.d("ab_sensitive_api_disable_create_external_file_6700", "false");
        this.f = dVar;
        com.xunmeng.pinduoduo.sensitive_api_impl.d.d dVar2 = new com.xunmeng.pinduoduo.sensitive_api_impl.d.d("ab_sensitive_api_disable_rename_external_file_6700", "false");
        this.g = dVar2;
        dVar.a();
        dVar2.a();
        aVar.a(null);
    }

    public boolean b(String str, String str2, String str3) {
        if (!h()) {
            return false;
        }
        boolean z = !this.e.b().contains(str3);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Oa\u0005\u0007%s\u0005\u0007%s", "0", str3, Boolean.valueOf(z));
        return z;
    }

    public boolean c(String str, String str2) {
        if (!i()) {
            return false;
        }
        boolean z = !this.e.b().contains(str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ob\u0005\u0007%s\u0005\u0007%s", "0", str2, Boolean.valueOf(z));
        return z;
    }
}
