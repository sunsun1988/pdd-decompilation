package com.xunmeng.pinduoduo.apm.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static int f6502a = -5000;
    public static int b = -5001;
    public static int c = -5002;
    public static int d = -5003;

    public static void e(int i, String str, HashMap<String, String> hashMap) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Vk\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str, hashMap);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(111200).o(i).p(str).B(hashMap).F());
    }
}
