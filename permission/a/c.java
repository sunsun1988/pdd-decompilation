package com.xunmeng.pinduoduo.permission.a;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static String a(boolean z, boolean z2) {
        if (!z) {
            String b = com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").b("is_ct_enabled");
            if (TextUtils.isEmpty(b)) {
                com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_ct_enabled", "0").apply();
                return "0";
            }
            return b;
        } else if (!z2) {
            com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_ct_enabled", "2").apply();
            return "2";
        } else {
            com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_ct_enabled", "1").apply();
            return "1";
        }
    }

    public static String b(boolean z, boolean z2) {
        if (!z) {
            String b = com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").b("is_stg_enabled");
            if (TextUtils.isEmpty(b)) {
                com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_stg_enabled", "0").apply();
                return "0";
            }
            return b;
        } else if (!z2) {
            com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_stg_enabled", "2").apply();
            return "2";
        } else {
            com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_stg_enabled", "1").apply();
            return "1";
        }
    }

    public static String c(boolean z, boolean z2) {
        if (!z) {
            String b = com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").b("is_loc_enabled");
            if (TextUtils.isEmpty(b)) {
                com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_loc_enabled", "0").apply();
                return "0";
            }
            return b;
        } else if (!z2) {
            com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_loc_enabled", "2").apply();
            return "2";
        } else {
            com.xunmeng.pinduoduo.ag.a.d("permission", true, "HX").putString("is_loc_enabled", "1").apply();
            return "1";
        }
    }
}
