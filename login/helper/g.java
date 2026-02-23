package com.xunmeng.pinduoduo.login.helper;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g implements com.xunmeng.pinduoduo.api_login.interfaces.g {
    @Override // com.xunmeng.pinduoduo.api_login.interfaces.g
    public boolean a(String str) {
        if (com.aimi.android.common.auth.b.K()) {
            return false;
        }
        if (TextUtils.equals(str, "16")) {
            return com.xunmeng.pinduoduo.e.e.c("ab_login_bridge_login_view_home_6390", true);
        }
        if (TextUtils.equals(str, "17")) {
            return com.xunmeng.pinduoduo.e.e.c("ab_login_bridge_login_view_personal_6390", true);
        }
        if (TextUtils.equals(str, GalerieService.APPID_C)) {
            return com.xunmeng.pinduoduo.e.e.c("ab_login_view_chat_6390", true);
        }
        if (TextUtils.equals(str, "22")) {
            return com.xunmeng.pinduoduo.e.e.c("ab_login_view_live_6390", true);
        }
        if (TextUtils.equals(str, "23")) {
            return com.xunmeng.pinduoduo.e.e.c("ab_login_view_home_subscribe_5620", false);
        }
        if (TextUtils.equals(str, "38")) {
            return com.xunmeng.pinduoduo.e.e.c("ab_login_bar_personal_6240", true);
        }
        return com.xunmeng.pinduoduo.e.e.c("ab_login_view_show_6390", false);
    }
}
