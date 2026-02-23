package com.xunmeng.pinduoduo.permission.b.a;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends com.xunmeng.pinduoduo.permission.b.e {
    @Override // com.xunmeng.pinduoduo.permission.b.e
    public int b(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.b(context);
        }
        try {
            if (context.getPackageManager().getComponentEnabledSetting(new ComponentName("com.android.settings", "com.android.settings.Settings$DevelopmentSettingsActivity")) == 1) {
                return 1;
            }
            return 2;
        } catch (Exception unused) {
            return 3;
        }
    }
}
