package com.xunmeng.pinduoduo.app_widget.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    public static void a(int i, String str, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
            Logger.logI("WidgetErrorUtils", "errorCode == " + i + " , errorMsg == " + str + " params == null", "0");
        }
        ITracker.error().e(30305).d(i).f(str).g(map).l();
    }
}
