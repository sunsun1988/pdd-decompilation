package com.xunmeng.pinduoduo.permission.b;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.hardware.Camera;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.support.v4.app.s;
import android.support.v4.content.ContextCompat;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class d implements a {
    /* JADX INFO: Access modifiers changed from: protected */
    public int G(Context context, int i) {
        try {
            Integer num = (Integer) AppOpsManager.class.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(i), Integer.valueOf(Process.myUid()), context.getPackageName());
            if (num != null) {
                if (num.intValue() == 0) {
                    return 1;
                }
            }
            return 2;
        } catch (Exception e) {
            Logger.e("PermissionChecker", "BasePermissionChecker.checkByAppOpsManager: " + l.s(e), e);
            return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int H(Context context, String str, int i) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, TDnsSourceType.kDSourceSession);
            Integer num = (Integer) AppOpsManager.class.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(i), Integer.valueOf(applicationInfo.uid), applicationInfo.packageName);
            if (num != null) {
                if (num.intValue() == 0) {
                    return 1;
                }
            }
            return 2;
        } catch (Exception e) {
            Logger.e("PermissionChecker", "BasePermissionChecker.checkByAppOpsManager: " + l.s(e), e);
            return 3;
        }
    }

    public int A(Context context, String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return 1;
        }
        return E(context, str);
    }

    public int B(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT < 23) {
            return 1;
        }
        return F(context, str, str2);
    }

    public int C(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return E(context, "android.permission.CAMERA");
        }
        try {
            Camera.open().release();
            return 1;
        } catch (RuntimeException unused) {
            return 2;
        }
    }

    public int D(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            return H(context, str, 11);
        }
        return 1;
    }

    protected int E(Context context, String str) {
        try {
            if (ContextCompat.checkSelfPermission(context, str) == 0) {
                Logger.logI("PermissionChecker", str + ": granted", "0");
                return 1;
            }
            Logger.logI("PermissionChecker", str + ": denied", "0");
            return 2;
        } catch (Exception e) {
            Logger.e("PermissionChecker", "BasePermissionChecker.checkSelfPermission: " + l.s(e), e);
            return 3;
        }
    }

    protected boolean I() {
        if (com.aimi.android.common.build.a.v >= 33 && Build.VERSION.SDK_INT >= 33) {
            return true;
        }
        return false;
    }

    protected boolean J(Context context, String str) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(str, TDnsSourceType.kDSourceSession).targetSdkVersion < 33) {
                return false;
            }
            return true;
        } catch (Exception e) {
            Logger.e("PermissionChecker", "BasePermissionChecker.isTargetAbove32: " + l.s(e), e);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int d(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (Settings.canDrawOverlays(context.getApplicationContext())) {
                    return 1;
                }
                return 2;
            } catch (Exception e) {
                Logger.e("PermissionChecker", "BasePermissionChecker.checkOverlay: " + l.s(e), e);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            return G(context, 24);
        }
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int g(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return E(context, "android.permission.ACCESS_FINE_LOCATION");
        }
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int h(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return E(context, "android.permission.ACCESS_COARSE_LOCATION");
        }
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public Map<String, Integer> m(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "float_enable", Integer.valueOf(d(context)));
        l.I(linkedHashMap, "lock_enable", Integer.valueOf(e(context)));
        l.I(linkedHashMap, "read_phone_state", Integer.valueOf(t(context)));
        l.I(linkedHashMap, "read_contacts", Integer.valueOf(u(context)));
        l.I(linkedHashMap, "write_calendar", Integer.valueOf(w(context)));
        l.I(linkedHashMap, "access_fine_location", Integer.valueOf(g(context)));
        l.I(linkedHashMap, "access_coarse_location", Integer.valueOf(h(context)));
        l.I(linkedHashMap, "write_external_storage", Integer.valueOf(x(context)));
        if (I()) {
            l.I(linkedHashMap, "read_media_images", Integer.valueOf(A(context, "android.permission.READ_MEDIA_IMAGES")));
            l.I(linkedHashMap, "read_media_video", Integer.valueOf(A(context, "android.permission.READ_MEDIA_VIDEO")));
            l.I(linkedHashMap, "read_media_audio", Integer.valueOf(A(context, "android.permission.READ_MEDIA_AUDIO")));
        } else {
            l.I(linkedHashMap, "read_external_storage", Integer.valueOf(z(context)));
        }
        l.I(linkedHashMap, "notification_enable", Integer.valueOf(i(context)));
        l.I(linkedHashMap, "resident_notification", Integer.valueOf(j(context)));
        if (Build.VERSION.SDK_INT >= 23 || AbTest.instance().isFlowControl("ab_enable_camera_permission_track_lower_than_6_5200", false)) {
            l.I(linkedHashMap, "camera", Integer.valueOf(C(context)));
        }
        Logger.logI("PermissionChecker", "BasePermissionChecker.getAllPermissionStatus: " + JSONFormatUtils.toJson(linkedHashMap), "0");
        return linkedHashMap;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public Map<String, Integer> n(Context context, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "relate_start_enable", Integer.valueOf(p(context, str)));
        l.I(linkedHashMap, "float_enable", Integer.valueOf(q(context, str)));
        l.I(linkedHashMap, "lock_enable", Integer.valueOf(o(context, str)));
        l.I(linkedHashMap, "read_contacts", Integer.valueOf(v(context, str)));
        l.I(linkedHashMap, "write_external_storage", Integer.valueOf(y(context, str)));
        if (J(context, str)) {
            l.I(linkedHashMap, "read_media_images", Integer.valueOf(B(context, str, "android.permission.READ_MEDIA_IMAGES")));
            l.I(linkedHashMap, "read_media_video", Integer.valueOf(B(context, str, "android.permission.READ_MEDIA_VIDEO")));
            l.I(linkedHashMap, "read_media_audio", Integer.valueOf(B(context, str, "android.permission.READ_MEDIA_AUDIO")));
        } else {
            l.I(linkedHashMap, "read_external_storage", Integer.valueOf(B(context, str, "android.permission.READ_EXTERNAL_STORAGE")));
        }
        l.I(linkedHashMap, "notification_enable", Integer.valueOf(D(context, str)));
        l.I(linkedHashMap, "resident_notification", Integer.valueOf(r(context, str)));
        return linkedHashMap;
    }

    public int q(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            return H(context, str, 24);
        }
        return 1;
    }

    public int t(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return E(context, "android.permission.READ_PHONE_STATE");
        }
        return 3;
    }

    public int u(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return E(context, "android.permission.READ_CONTACTS");
        }
        return 3;
    }

    public int v(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return F(context, str, "android.permission.READ_CONTACTS");
        }
        return 3;
    }

    public int w(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return E(context, "android.permission.WRITE_CALENDAR");
        }
        return 3;
    }

    public int x(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return E(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return 1;
    }

    public int y(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return F(context, str, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return 1;
    }

    public int z(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return 1;
        }
        return A(context, "android.permission.READ_EXTERNAL_STORAGE");
    }

    protected int F(Context context, String str, String str2) {
        try {
            if (context.getPackageManager().checkPermission(str2, str) == 0) {
                return 1;
            }
            return 2;
        } catch (Exception e) {
            Logger.e("PermissionChecker", "BasePermissionChecker.checkPermission: " + l.s(e), e);
            return 3;
        }
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int i(Context context) {
        try {
            if (s.a(context).d()) {
                return 1;
            }
            return 2;
        } catch (Exception e) {
            Logger.e("PermissionChecker", "BasePermissionChecker.checkNotification: " + l.s(e), e);
            return 3;
        }
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int k(Context context) {
        return z(context);
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int l(Context context) {
        return z(context);
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int c(Context context) {
        return 3;
    }

    public int o(Context context, String str) {
        return 3;
    }

    public int p(Context context, String str) {
        return 3;
    }

    public int r(Context context, String str) {
        return 1;
    }
}
