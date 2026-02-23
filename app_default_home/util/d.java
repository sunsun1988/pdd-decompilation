package com.xunmeng.pinduoduo.app_default_home.util;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7270a = ScreenUtil.dip2px(18.0f);
    public static final int b = ScreenUtil.dip2px(20.0f);

    public static void e(int i, String str, Map<String, String> map) {
        f(i, str, map, null);
    }

    @Deprecated
    public static void c(int i, String str, String str2) {
        HashMap hashMap = new HashMap(2);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(30016).d(i).c(NewBaseApplication.getContext()).f(str).b(true);
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_details", str2);
            b2.g(hashMap);
        }
        b2.l();
    }

    public static void d(int i, String str, String str2) {
        HashMap hashMap = new HashMap(1);
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_details", str2);
        }
        e(i, str, hashMap);
    }

    public static void f(int i, String str, Map<String, String> map, Map<String, Long> map2) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(30016).p(str).B(map).C(map2).i(NewBaseApplication.getContext()).F());
    }

    public static void h(HomeBodyData homeBodyData, com.xunmeng.pinduoduo.basekit.http.c.a aVar, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", "home_cell_response_case");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_type", "2");
        String str = "1";
        if (homeBodyData != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "response_is_empty", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "has_more", String.valueOf(homeBodyData.isHasMore()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "goods_count", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(homeBodyData.getBodyEntityList())));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "cards_count", 0L);
            if (homeBodyData.getOrg() != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "org", homeBodyData.getOrg());
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "response_is_empty", "1");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "goods_count", 0L);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "cards_count", 0L);
        }
        if (aVar != null) {
            long d = aVar.d();
            long f = aVar.f();
            long e = aVar.e();
            if (d == -1) {
                str = "0";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request_time_valid", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "request_time_cost", Long.valueOf(d));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "thread_switch_time", Long.valueOf(f));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "all_time_cost", Long.valueOf(d + f + e));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request_time_valid", "0");
        }
        com.xunmeng.pinduoduo.home.base.util.g.c(10782L, hashMap, hashMap2, null);
    }

    public static void g(String str, String str2) {
        com.xunmeng.pinduoduo.home.base.util.b.b(str, str2);
    }
}
