package com.xunmeng.pinduoduo.web.prerender;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static boolean a(Fragment fragment) {
        if (fragment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000760R", "0");
            return false;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("USE_PRE_RENDER", false);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000760S", "0");
        return false;
    }

    public static void b(Fragment fragment, String str) {
        if (fragment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000760T", "0");
            return;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            PLog.logI("PreRenderParams", "updatePreRenderStatus, status : " + str, "0");
            arguments.putString("PRE_RENDER_STATUS", str);
        }
    }

    public static String c(Fragment fragment) {
        if (fragment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007617", "0");
            return "no_pre_render";
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments.getString("PRE_RENDER_STATUS", "no_pre_render");
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007618", "0");
        return "no_pre_render";
    }

    public static boolean f(Fragment fragment) {
        if (fragment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761u", "0");
            return false;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("pre_render_refresh_template", false);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000761v", "0");
        return false;
    }

    public static boolean d(Fragment fragment, String str) {
        if (a(fragment) && TextUtils.equals(c(fragment), str)) {
            return true;
        }
        return false;
    }

    public static boolean e(Fragment fragment, String str) {
        if (a(fragment) && !TextUtils.equals(c(fragment), str)) {
            return true;
        }
        return false;
    }
}
