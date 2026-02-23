package com.xunmeng.pinduoduo.login.entity;

import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static int a(Bundle bundle) {
        return k(bundle, "login_type", 0);
    }

    public static int b(String str) {
        return l(str, "login_type", 0);
    }

    public static int d(String str) {
        return l(str, "login_style", 0);
    }

    public static int e(String str) {
        return l(str, "login_page", 0);
    }

    public static int f(String str) {
        return l(str, "login_channel", -1);
    }

    public static int g(String str) {
        return l(str, "p_direct_return", 0);
    }

    public static int h(String str) {
        return l(str, "privacy_status", 0);
    }

    public static int i(String str) {
        return l(str, "is_switch_account_tab", 0);
    }

    public static int k(Bundle bundle, String str, int i) {
        if (bundle == null) {
            return i;
        }
        return bundle.getInt(str, i);
    }

    public static String c(String str) {
        return q.a(r.a(str), "login_scene");
    }

    public static String j(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str.contains(str2)) {
            try {
                return r.a(str).getQueryParameter(str2);
            } catch (Exception e) {
                Logger.i("LoginEntity", e);
            }
        }
        return str3;
    }

    public static int l(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str) && str.contains(str2)) {
            try {
                return Integer.parseInt(q.a(r.a(str), str2));
            } catch (Exception e) {
                Logger.i("LoginEntity", e);
            }
        }
        return i;
    }
}
