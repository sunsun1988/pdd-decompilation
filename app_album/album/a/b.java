package com.xunmeng.pinduoduo.app_album.album.a;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static boolean h = a.v();

    public static void e(Map<String, String> map, int i, String str) {
        l.I(map, "version_change", com.xunmeng.pinduoduo.f.a.c.b(com.aimi.android.common.build.a.n));
        l.I(map, "market_model", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
        l.I(map, "channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30086).o(i).p(str).B(map).F());
    }

    public static String f(BaseMedia baseMedia) {
        Uri g;
        String str = baseMedia.path;
        if (h && (g = g(baseMedia)) != null && !Uri.EMPTY.equals(g)) {
            return g.toString();
        }
        return str;
    }

    public static Uri g(BaseMedia baseMedia) {
        if (baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.c) {
            return ((com.xunmeng.pinduoduo.app_album_resource.entity.c) baseMedia).b;
        }
        if (baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d) {
            return ((com.xunmeng.pinduoduo.app_album_resource.entity.d) baseMedia).c;
        }
        return null;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.xunmeng.pinduoduo.sensitive_api.c.l(str);
    }

    public static String b(String str) {
        return com.xunmeng.pinduoduo.sensitive_api.l.a(str);
    }

    public static String c(String str) {
        int n;
        if (TextUtils.isEmpty(str) || (n = l.n(str, 46)) < 0) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.a(str, n + 1).toUpperCase();
    }

    public static int d(String str) {
        if (TextUtils.isEmpty(str)) {
            return 2;
        }
        if (!str.contains("camera") && !str.contains("Camera")) {
            return 2;
        }
        return 1;
    }
}
