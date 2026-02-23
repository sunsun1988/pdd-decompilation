package com.xunmeng.pinduoduo.chat.base.c;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class s {
    private static String b = "[一-龥]";

    public static void a(String str, String str2) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_exclude_privacy_info_5390", true) && !TextUtils.isEmpty(str2)) {
            str2 = Pattern.compile(b).matcher(str2).replaceAll(com.pushsdk.a.d);
        }
        PLog.logI(str, str2, "0");
    }
}
