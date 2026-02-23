package com.xunmeng.pinduoduo.api_router.interfaces;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.basekit.c.g;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import org.json.JSONException;

/* loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static int e(ForwardProps forwardProps) {
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                return k.a(forwardProps.getProps()).optInt("activity_style_", 0);
            } catch (JSONException e) {
                Logger.e("RouterApi", e);
            }
        }
        return 0;
    }

    public static Uri c(String str, String str2) {
        if (str2 != null && str != null && str.endsWith(".html")) {
            Uri a2 = r.a(b(str2));
            return r.a(PageUrlJoint.pageUrlWithSuffix(str) + a2.getEncodedQuery());
        }
        return null;
    }

    public static boolean a(String str, String str2) {
        int m = l.m(str);
        int m2 = l.m(str2);
        if (m < m2) {
            return false;
        }
        return l.S(i.b(str, 0, m2), str2);
    }

    public static String b(String str) {
        if (!TextUtils.isEmpty(str) && !a(str, "http://") && !a(str, "https://")) {
            if (str.startsWith("/")) {
                return "pinduoduo://com.xunmeng.pinduoduo" + str;
            }
            return "pinduoduo://com.xunmeng.pinduoduo/" + str;
        }
        return str;
    }

    public static String d(ForwardProps forwardProps) {
        boolean z;
        if (!l.R("home", forwardProps.getType()) && !l.R("pdd_home", forwardProps.getType())) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (l.R("login", forwardProps.getType())) {
                return "LoginActivity";
            }
            if (l.R("pdd_live_play_room", forwardProps.getType()) && RomOsUtil.m() && g.g()) {
                return "NewPageFoldActivity";
            }
            String b = com.xunmeng.pinduoduo.api_router.interceptor.a.a().b(forwardProps);
            if (!TextUtils.isEmpty(b)) {
                return b;
            }
            int e = e(forwardProps);
            if (e != 1 && e != -10 && e != 6) {
                return "NewPageActivity";
            }
            return "NewPageMaskActivity";
        }
        return "MainFrameActivity";
    }
}
