package com.xunmeng.pinduoduo.shake.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.util.ac;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static boolean a(String str) {
        List<String> whiteList = com.xunmeng.pinduoduo.shake.config.a.a().getWhiteList();
        if (ac.a(whiteList) || whiteList.contains(str)) {
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qv\u0005\u0007%s", "0", str);
        return false;
    }
}
