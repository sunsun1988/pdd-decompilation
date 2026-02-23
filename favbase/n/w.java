package com.xunmeng.pinduoduo.favbase.n;

import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public static final String f15212a = "w";

    private static void k(int i, String str) {
        l(i, str, null);
    }

    public static void b(String str) {
        PLog.logI(f15212a, str, "0");
    }

    public static void c(Context context) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("sku layer open fail;net_connect_state:");
        if (com.aimi.android.common.util.j.l(context)) {
            str = "true";
        } else {
            str = "false";
        }
        sb.append(str);
        String sb2 = sb.toString();
        b(sb2);
        k(4690, sb2);
    }

    public static void d() {
        b("drop data");
        k(4691, "drop data");
    }

    public static void f(Context context, boolean z, boolean z2, long j) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("即将请求批量删除接口;net_connect_state:");
        if (com.aimi.android.common.util.j.l(context)) {
            str = "true";
        } else {
            str = "false";
        }
        sb.append(str);
        sb.append(";是否有下架商品:");
        sb.append(z);
        sb.append(";是否有为null商品:");
        sb.append(z2);
        sb.append("为null商品数量:");
        sb.append(j);
        String sb2 = sb.toString();
        b(sb2);
        k(475002, sb2);
    }

    public static void g(String str, String str2) {
        String str3 = "method：" + str + ",errorMsg：" + str2;
        b(str3);
        k(504000, str3);
    }

    public static void h(String str) {
        k(4693, "GoodsHolderV3 create not hit cache ,key is " + str);
    }

    public static void i(String str) {
        k(4694, "GoodsHolderV3 create find cache ,key is " + str);
    }

    public static void j() {
        k(4695, "GoodsHolderV3 brandinfo not enough space");
    }

    private static void l(int i, String str, Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(30012).p(str).B(map).F());
    }

    public static void e(String str) {
        b(str);
        k(4692, str);
    }

    private w() {
    }
}
