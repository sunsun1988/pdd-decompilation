package com.xunmeng.pinduoduo.permission.b.a;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends com.xunmeng.pinduoduo.permission.b.d {
    private int K(int i) {
        if (i != 0) {
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return 3;
                    }
                }
            }
            return 2;
        }
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int e(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return G(context, 10020);
        }
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int f(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return G(context, 10021);
        }
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int j(Context context) {
        if (Build.VERSION.SDK_INT > 23) {
            return G(context, 10026);
        }
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.d, com.xunmeng.pinduoduo.permission.b.a
    public int k(Context context) {
        if (Build.VERSION.SDK_INT < 19) {
            return z(context);
        }
        if (z(context) != 1) {
            return 2;
        }
        if (!s(RomOsUtil.k())) {
            return z(context);
        }
        try {
            Object systemService = context.getSystemService("appops");
            int intValue = ((Integer) systemService.getClass().getMethod("checkOp", Integer.TYPE, Integer.TYPE, String.class).invoke(systemService, 10034, Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue();
            Logger.logI("MiuiPermissionChecker", "gallaryPermission:" + intValue, "0");
            return K(intValue);
        } catch (Throwable unused) {
            return 3;
        }
    }

    @Override // com.xunmeng.pinduoduo.permission.b.d, com.xunmeng.pinduoduo.permission.b.a
    public int l(Context context) {
        if (Build.VERSION.SDK_INT < 19) {
            return z(context);
        }
        if (z(context) != 1) {
            return 2;
        }
        if (!s(RomOsUtil.k())) {
            return z(context);
        }
        try {
            Object systemService = context.getSystemService("appops");
            int intValue = ((Integer) systemService.getClass().getMethod("checkOp", Integer.TYPE, Integer.TYPE, String.class).invoke(systemService, 10035, Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue();
            Logger.logI("MiuiPermissionChecker", "socialPermission:" + intValue, "0");
            return K(intValue);
        } catch (Throwable unused) {
            return 3;
        }
    }

    @Override // com.xunmeng.pinduoduo.permission.b.d
    public int o(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return H(context, str, 10020);
        }
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.d
    public int r(Context context, String str) {
        if (Build.VERSION.SDK_INT > 23) {
            return H(context, str, 10026);
        }
        return 3;
    }

    public boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Logger.logI("MiuiPermissionChecker", "check miui version: " + str, "0");
            if (com.xunmeng.pinduoduo.basekit.commonutil.b.e(str.substring(1), 0) < 125) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int a(Context context) {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int b(Context context) {
        return 3;
    }
}
