package com.xunmeng.pinduoduo.router.utils;

import android.os.Bundle;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.router.RouteRequest;
import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static String b(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    if (sb.length() > 0) {
                        sb.append("&");
                    }
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(entry.getValue());
                }
            }
        }
        return sb.toString();
    }

    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.api_router.interfaces.c.a(str, "http://") && !com.xunmeng.pinduoduo.api_router.interfaces.c.a(str, "https://")) {
            if (str.startsWith("/")) {
                return "pinduoduo://com.xunmeng.pinduoduo" + str;
            }
            return "pinduoduo://com.xunmeng.pinduoduo/" + str;
        }
        return str;
    }

    public static boolean c(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && VersionUtils.versionCompare(str, str2)) {
            return false;
        }
        if (!TextUtils.isEmpty(str3) && VersionUtils.versionCompare(str3, str)) {
            return false;
        }
        return true;
    }

    public static boolean d(String str, boolean z) {
        return AbTest.instance().getGrayValue(str, z);
    }

    public static boolean e(String str, String str2) {
        return j$$ExternalSynthetic0.m0(AbTest.instance().getExpValue(str, com.pushsdk.a.d), str2);
    }

    public static String f(RouteRequest routeRequest) {
        Bundle extras = routeRequest.getExtras();
        if (extras != null) {
            Serializable serializable = extras.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (serializable instanceof ForwardProps) {
                return ((ForwardProps) serializable).getType();
            }
            return null;
        }
        return null;
    }
}
