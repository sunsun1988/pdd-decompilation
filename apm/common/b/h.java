package com.xunmeng.pinduoduo.apm.common.b;

import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static String c(g gVar, boolean z) {
        String str;
        if (z) {
            str = "https://apm.pinduoduo.com/cmt/j.webp";
        } else {
            str = "https://apm.hutaojie.com/cmt/j.webp";
        }
        StringBuilder sb = new StringBuilder();
        com.xunmeng.pinduoduo.apm.common.e eVar = (com.xunmeng.pinduoduo.apm.common.e) com.xunmeng.pinduoduo.apm.common.utils.g.d(com.xunmeng.pinduoduo.apm.common.f.a("apm.base_common_config", null), com.xunmeng.pinduoduo.apm.common.e.class);
        if (eVar != null && !TextUtils.isEmpty(eVar.b)) {
            sb.append("(using config)");
            if (z) {
                str = eVar.b;
            } else {
                str = eVar.c;
            }
        } else {
            sb.append("(using default)");
        }
        sb.append(" url = ");
        sb.append(str);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Common", sb.toString());
        return str;
    }

    public static String d(g gVar, boolean z) {
        String str;
        if (z) {
            str = "https://apm.pinduoduo.com/mmr.gif";
        } else {
            str = "https://apm.hutaojie.com/mmr.gif";
        }
        StringBuilder sb = new StringBuilder();
        com.xunmeng.pinduoduo.apm.common.e eVar = (com.xunmeng.pinduoduo.apm.common.e) com.xunmeng.pinduoduo.apm.common.utils.g.d(com.xunmeng.pinduoduo.apm.common.f.a("apm.base_common_config", null), com.xunmeng.pinduoduo.apm.common.e.class);
        if (eVar != null && !TextUtils.isEmpty(eVar.d)) {
            sb.append("(using config)");
            if (z) {
                str = eVar.d;
            } else {
                str = eVar.e;
            }
        } else {
            sb.append("(using default)");
        }
        sb.append(" url = ");
        sb.append(str);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Common", sb.toString());
        return str;
    }

    public static String e(g gVar, boolean z) {
        String str;
        if (z) {
            str = "https://apm-a.pinduoduo.com/api/pmm/scene";
        } else {
            str = "https://apm.hutaojie.com/api/pmm/scene";
        }
        StringBuilder sb = new StringBuilder();
        com.xunmeng.pinduoduo.apm.common.e eVar = (com.xunmeng.pinduoduo.apm.common.e) com.xunmeng.pinduoduo.apm.common.utils.g.d(com.xunmeng.pinduoduo.apm.common.f.a("apm.base_common_config", null), com.xunmeng.pinduoduo.apm.common.e.class);
        if (eVar != null && !TextUtils.isEmpty(eVar.f)) {
            sb.append("(using config)");
            if (z) {
                str = eVar.f;
            } else {
                str = eVar.g;
            }
        } else {
            sb.append("(using default)");
        }
        sb.append(" url = ");
        sb.append(str);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Common", sb.toString());
        return str;
    }

    public static String g(g gVar) {
        com.xunmeng.pinduoduo.apm.common.e eVar = (com.xunmeng.pinduoduo.apm.common.e) com.xunmeng.pinduoduo.apm.common.utils.g.d(com.xunmeng.pinduoduo.apm.common.f.a("apm.base_common_config", null), com.xunmeng.pinduoduo.apm.common.e.class);
        if (eVar != null && !TextUtils.isEmpty(eVar.f6545a)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Common", "hprofBucketTag return " + eVar.f6545a);
            return eVar.f6545a;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Common", "hprofBucketTag return default demeton-leak");
        return "demeton-leak";
    }

    public static boolean b(g gVar) {
        return com.xunmeng.pinduoduo.apm.common.c.h().A();
    }

    public static long i(g gVar) {
        return System.currentTimeMillis();
    }

    public static String a(g gVar) {
        return com.pushsdk.a.d;
    }

    public static com.xunmeng.pinduoduo.common.upload.b.a f(g gVar) {
        return null;
    }

    public static String h(g gVar) {
        return com.pushsdk.a.d;
    }
}
