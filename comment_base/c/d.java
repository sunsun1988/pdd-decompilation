package com.xunmeng.pinduoduo.comment_base.c;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.util.z;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public static int a(Activity activity) {
        if (activity == null) {
            return 0;
        }
        int displayHeight = ScreenUtil.getDisplayHeight(activity);
        int navBarHeight = ScreenUtil.getNavBarHeight(activity);
        if (RomOsUtil.b() && Build.VERSION.SDK_INT >= 17 && Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) == 1) {
            return displayHeight + navBarHeight;
        }
        return displayHeight;
    }

    public static boolean b(Context context) {
        Configuration configuration;
        int i;
        return (context == null || (configuration = context.getResources().getConfiguration()) == null || (i = configuration.smallestScreenWidthDp) == 0 || i >= 360) ? false : true;
    }

    public static boolean c(Context context) {
        if (ScreenUtil.getDisplayHeightV2(context) / ScreenUtil.getDisplayWidthV2(context) < 1.78d) {
            return true;
        }
        return false;
    }

    public static float d(Context context) {
        return (ScreenUtil.getDisplayWidthV2(context) * 16.0f) / 9.0f;
    }

    public static int e(Activity activity, float f) {
        float displayHeightV2 = ScreenUtil.getDisplayHeightV2(activity);
        float statusBarHeight = ScreenUtil.getStatusBarHeight(activity);
        if (Build.VERSION.SDK_INT >= 17) {
            displayHeightV2 = ScreenUtil.getFullScreenHeight(activity);
        }
        return (int) ((displayHeightV2 - statusBarHeight) - f);
    }

    public static boolean f(Activity activity) {
        if (!x.a(activity)) {
            return false;
        }
        float displayWidth = ScreenUtil.getDisplayWidth(activity);
        if (a(activity) / displayWidth > (((displayWidth / 9.0f) * 16.0f) + ScreenUtil.dip2px(86.0f)) / displayWidth) {
            return false;
        }
        if (z.a(activity)) {
            BarUtils.a(activity, -16777216);
            BarUtils.t(activity, false);
            return true;
        }
        return true;
    }
}
