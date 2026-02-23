package com.xunmeng.pinduoduo.sensitive_api.c;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface a {
    String a();

    List<PackageInfo> b(PackageManager packageManager, int i, String str);

    List<ApplicationInfo> c(PackageManager packageManager, int i, String str);

    List<ResolveInfo> d(PackageManager packageManager, Intent intent, int i, String str);

    Intent e(PackageManager packageManager, String str, String str2);
}
