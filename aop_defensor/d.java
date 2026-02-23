package com.xunmeng.pinduoduo.aop_defensor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    public static PackageInfo a(PackageManager packageManager, String str, int i) throws PackageManager.NameNotFoundException {
        if (packageManager != null) {
            if (!TextUtils.isEmpty(str)) {
                if (!com.xunmeng.pinduoduo.aop_defensor.report.a.e() && !TextUtils.equals(str, NewBaseApplication.c().getPackageName())) {
                    PackageManager.NameNotFoundException nameNotFoundException = new PackageManager.NameNotFoundException("intercept PackageManager.getPackageInfo before privacy passed");
                    Logger.logI("AOP_PRIVACY", nameNotFoundException.getMessage(), "0");
                    HashMap hashMap = new HashMap();
                    hashMap.put("packageName", str);
                    hashMap.put("stack", f.a(nameNotFoundException));
                    com.xunmeng.pinduoduo.aop_defensor.report.b.a("PackageManager.getPackageInfo", hashMap, null);
                    throw nameNotFoundException;
                }
                try {
                    return packageManager.getPackageInfo(str, i);
                } catch (PackageManager.NameNotFoundException unused) {
                    throw new PackageManager.NameNotFoundException("PackageManager.getPackageInfo() due to Package manager has died");
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_MALL, "PackageManager.getPackageInfo() due to Package manager has died", e);
                    throw new PackageManager.NameNotFoundException("PackageManager.getPackageInfo() due to Package manager has died");
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "PackageManager.getPackageInfo() due to packageName is null", new NullPointerException("PackageManager.getPackageInfo() due to packageName is null"));
            throw new PackageManager.NameNotFoundException("PackageManager.getPackageInfo() due to packageName is null");
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "PackageManager.getPackageInfo() due to packageManager is null", new NullPointerException("PackageManager.getPackageInfo() due to packageManager is null"));
        throw new PackageManager.NameNotFoundException();
    }

    public static ApplicationInfo b(PackageManager packageManager, String str, int i) throws PackageManager.NameNotFoundException {
        if (packageManager != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    return packageManager.getApplicationInfo(str, i);
                } catch (PackageManager.NameNotFoundException unused) {
                    throw new PackageManager.NameNotFoundException("PackageManager.getApplicationInfo() due to Package manager has died");
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_MALL, "PackageManager.getApplicationInfo() due to Package manager has died", e);
                    throw new PackageManager.NameNotFoundException("PackageManager.getApplicationInfo() due to Package manager has died");
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "PackageManager.getApplicationInfo() due to packageName is null", new NullPointerException("PackageManager.getApplicationInfo() due to packageName is null"));
            throw new PackageManager.NameNotFoundException("PackageManager.getPackageInfo() due to packageName is null");
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "PackageManager.getApplicationInfo() due to packageManager is null", new NullPointerException("PackageManager.getApplicationInfo() due to packageManager is null"));
        throw new PackageManager.NameNotFoundException();
    }

    public static void c(Display display, Point point) {
        String str;
        if (display != null && point != null) {
            try {
                display.getSize(point);
                return;
            } catch (Exception e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "Display.getSize() due to DeadSystemException", e);
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Display.getSize() due to ");
        if (display == null) {
            str = "display";
        } else {
            str = "point";
        }
        sb.append(str);
        sb.append(" is null");
        String sb2 = sb.toString();
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, sb2, new NullPointerException(sb2));
    }

    public static float d(Display display) {
        if (display != null) {
            try {
                return display.getRefreshRate();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "Display.getDisplayRefreshRate() due to DeadSystemException", e);
                return 60.0f;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "Display.getDisplayRefreshRate() due to display is null", new NullPointerException("Display.getDisplayRefreshRate() due to display is null"));
        return 60.0f;
    }

    public static void e(Display display, DisplayMetrics displayMetrics) {
        String str;
        if (display != null && displayMetrics != null) {
            try {
                display.getMetrics(displayMetrics);
                return;
            } catch (Exception e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "Display.getMetrics() due to DeadSystemException", e);
                return;
            }
        }
        if (display == null) {
            str = "Display.getMetrics() due to display is null";
        } else {
            str = "Display.getMetrics() due to metrics is null";
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, str, new NullPointerException(str));
    }

    public static int f(Context context, String str) {
        String str2;
        if (context != null && str != null) {
            try {
                return context.checkCallingOrSelfPermission(str);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "Context.checkCallingOrSelfPermission() due to DeadSystemException", e);
                return -1;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Context.checkCallingOrSelfPermission() due to ");
        if (context == null) {
            str2 = "context";
        } else {
            str2 = "permission";
        }
        sb.append(str2);
        sb.append(" is null");
        String sb2 = sb.toString();
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, sb2, new NullPointerException(sb2));
        return -1;
    }

    public static int g(Context context, String str) {
        String str2;
        if (context != null && str != null) {
            try {
                return ContextCompat.checkSelfPermission(context, str);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "ContextCompat.checkSelfPermission() due to DeadSystemException", e);
                return -1;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ContextCompat.checkSelfPermission() due to ");
        if (context == null) {
            str2 = "context";
        } else {
            str2 = "permission";
        }
        sb.append(str2);
        sb.append(" is null");
        String sb2 = sb.toString();
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, sb2, new NullPointerException(sb2));
        return -1;
    }

    public static NetworkInfo h(ConnectivityManager connectivityManager) {
        if (connectivityManager != null) {
            try {
                return connectivityManager.getActiveNetworkInfo();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "ConnectivityManager.getActiveNetworkInfo() due to DeadSystemException", e);
                return null;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "ConnectivityManager.getActiveNetworkInfo() due to connectivityManager is null", new NullPointerException("ConnectivityManager.getActiveNetworkInfo() due to connectivityManager is null"));
        return null;
    }

    public static List<ActivityManager.RunningAppProcessInfo> i(ActivityManager activityManager) {
        if (activityManager != null) {
            try {
                return activityManager.getRunningAppProcesses();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, "ActivityManager.getRunningAppProcesses() due to DeadSystemException", e);
                return null;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "ActivityManager.getRunningAppProcesses() due to activityManager is null", new NullPointerException("ActivityManager.getRunningAppProcesses() due to activityManager is null"));
        return null;
    }
}
