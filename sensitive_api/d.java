package com.xunmeng.pinduoduo.sensitive_api;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.xunmeng.core.log.Logger;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    public static List<PackageInfo> a(PackageManager packageManager, int i, String str) {
        return e().b(packageManager, i, str);
    }

    public static List<ApplicationInfo> b(PackageManager packageManager, int i, String str) {
        return e().c(packageManager, i, str);
    }

    public static List<ResolveInfo> c(PackageManager packageManager, Intent intent, int i, String str) {
        return e().d(packageManager, intent, i, str);
    }

    public static Intent d(PackageManager packageManager, String str, String str2) {
        return e().e(packageManager, str, str2);
    }

    private static com.xunmeng.pinduoduo.sensitive_api.c.a e() {
        try {
            return com.xunmeng.pinduoduo.sensitive_api.e.b.h().d().newInstance();
        } catch (Exception e) {
            Logger.e("SAPDD", e);
            return null;
        }
    }
}
