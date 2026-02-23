package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.entity.RemoteConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
    public static boolean c(String str) {
        return TextUtils.equals("cpdd_risk_common_live_apv", str);
    }

    public static boolean d(Context context) {
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            return !((Activity) context).isFinishing();
        }
        if (!(context instanceof ContextWrapper)) {
            return true;
        }
        return d(((ContextWrapper) context).getBaseContext());
    }

    public static com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.c a(String str) {
        if (b(str)) {
            return new com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.b();
        }
        return new com.xunmeng.pinduoduo.face_anti_spoofing_ui.b.a();
    }

    public static boolean b(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("cpdd")) {
            return true;
        }
        return false;
    }

    public static boolean e(String str) {
        String configuration = Configuration.getInstance().getConfiguration("face_anti_spoofing.remote_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(configuration)) {
            return false;
        }
        try {
            RemoteConfig remoteConfig = (RemoteConfig) JSONFormatUtils.fromJson(configuration, RemoteConfig.class);
            if (remoteConfig == null || remoteConfig.notVisibilityPICCLogoFaceAppIdList == null) {
                return false;
            }
            if (!remoteConfig.notVisibilityPICCLogoFaceAppIdList.contains(str)) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
