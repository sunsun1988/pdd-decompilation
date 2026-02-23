package com.xunmeng.pinduoduo.sa.e;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.LinkedHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    public static boolean b(String str) {
        return TextUtils.equals(str, "android:fine_location");
    }

    public static void a(String str, String str2, String str3, String str4, String str5, boolean z) {
        String str6;
        if (!com.xunmeng.pinduoduo.sensitive_api_impl.c.I()) {
            return;
        }
        if (z && b(str2) && !com.xunmeng.pinduoduo.sensitive_api_impl.c.o()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str2 == null) {
            str2 = "unknown";
        }
        l.I(linkedHashMap, "permission", str2);
        l.I(linkedHashMap, "foreground", String.valueOf(z));
        if (str == null) {
            str = "unknown";
        }
        l.I(linkedHashMap, "method", str);
        if (str3 == null) {
            str6 = "unknown";
        } else {
            str6 = str3;
        }
        l.I(linkedHashMap, "caller", str6);
        l.I(linkedHashMap, "process_name", AppUtils.d(NewBaseApplication.getContext()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (str3 == null) {
            str3 = "unknown";
        }
        l.I(linkedHashMap2, "caller", str3);
        if (str5 == null) {
            str5 = "unknown";
        }
        l.I(linkedHashMap2, "call_time", str5);
        if (str4 == null) {
            str4 = "unknown";
        }
        l.I(linkedHashMap2, "trace", str4);
        l.I(linkedHashMap2, "version", Build.VERSION.RELEASE);
        ITracker.PMMReport().customReport(new c.a().q(20024L).l(linkedHashMap).n(linkedHashMap2).v());
    }
}
