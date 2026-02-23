package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall;

import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static String a(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        if (com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(str2).f().isIdentifierMaicai(str2)) {
            str3 = "/api/prairie/chat/";
        } else {
            str3 = "/api/rainbow/chat/";
        }
        sb.append(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()));
        sb.append(str3);
        sb.append(str);
        return sb.toString();
    }

    public static boolean c(String str) {
        if (!TextUtils.equals(str, "900000") && !TextUtils.equals(str, "900001")) {
            return false;
        }
        return true;
    }

    public static void b(long j, String str) {
        if (e(j)) {
            ToastUtil.showCustomToast(str);
        }
    }

    public static boolean d() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_datasdk_use_new_group_call_6070", false);
    }

    private static boolean e(long j) {
        if (j != 900000 && j != 900001) {
            return false;
        }
        return true;
    }
}
