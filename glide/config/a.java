package com.xunmeng.pinduoduo.glide.config;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static boolean a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        return AbTest.instance().isFlowControl(str, z);
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return Configuration.getInstance().getConfiguration(str, str2);
    }

    public static void c(String str, com.xunmeng.core.config.d dVar) {
        if (!TextUtils.isEmpty(str) && dVar != null) {
            Configuration.getInstance().registerListener(str, dVar);
        }
    }
}
