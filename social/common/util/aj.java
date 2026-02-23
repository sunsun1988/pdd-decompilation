package com.xunmeng.pinduoduo.social.common.util;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj {
    public static void a(int i, int i2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007505\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        bk.b(i, i2);
    }

    public static String b(String str) {
        String configuration = Configuration.getInstance().getConfiguration("timeline.social_cdn_res_component_host", "https://promotion.pddpic.com/upload/timeline/");
        return configuration + str;
    }
}
