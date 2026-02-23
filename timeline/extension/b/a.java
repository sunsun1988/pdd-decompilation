package com.xunmeng.pinduoduo.timeline.extension.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static String c = "";

    public static String b() {
        String v = com.aimi.android.common.auth.b.v();
        if (TextUtils.isEmpty(v)) {
            PLog.logI("PDDNameWrapper", "nickName is empty selfNickName is " + c, "0");
            return c;
        }
        return v;
    }

    public static void a(String str) {
        c = str;
    }
}
