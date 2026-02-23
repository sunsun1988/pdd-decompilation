package com.xunmeng.pinduoduo.pmm.a;

import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.pmm.interceptor.PMMInterceptorType;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static a v;
    private d w;
    private boolean x = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pmm.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0782a {
        void a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {
        @SerializedName("drop_expired_timestamp")

        /* renamed from: a  reason: collision with root package name */
        public int f19334a;
        @SerializedName("drop_begin_version")
        public int b;
        @SerializedName("drop_end_version")
        public int c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class c {

        /* renamed from: a  reason: collision with root package name */
        static a f19335a = new a();
    }

    public static a a() {
        if (v == null) {
            v = c.f19335a;
        }
        return v;
    }

    public void b(final InterfaceC0782a interfaceC0782a) {
        if (!this.x) {
            c();
            Configuration.getInstance().registerListener("pdd_report.report_config", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.pmm.a.a.1
                @Override // com.xunmeng.core.config.d
                public void onConfigChanged(String str, String str2, String str3) {
                    if (TextUtils.equals(str, "pdd_report.report_config")) {
                        a.this.c();
                        interfaceC0782a.a();
                    }
                }
            });
            this.x = true;
        }
    }

    public int d() {
        d dVar = this.w;
        if (dVar != null) {
            return dVar.b;
        }
        return 15;
    }

    public int e() {
        d dVar = this.w;
        if (dVar != null) {
            return dVar.c;
        }
        return 30;
    }

    public int f() {
        d dVar = this.w;
        if (dVar != null) {
            return dVar.h;
        }
        return 15;
    }

    public int g() {
        d dVar = this.w;
        if (dVar != null) {
            return dVar.i;
        }
        return 120;
    }

    public int h() {
        d dVar = this.w;
        if (dVar != null) {
            return dVar.d;
        }
        return 10;
    }

    public String i() {
        d dVar = this.w;
        if (dVar != null && !TextUtils.isEmpty(dVar.e)) {
            return dVar.e;
        }
        return "libcmtreport.so";
    }

    public int j() {
        d dVar = this.w;
        if (dVar != null && dVar.f > 0) {
            return dVar.f;
        }
        return 2;
    }

    public int k() {
        d dVar = this.w;
        if (dVar != null && dVar.g > 0) {
            return dVar.g;
        }
        return 2048;
    }

    public int l() {
        d dVar = this.w;
        if (dVar != null && dVar.j > 0) {
            return dVar.j;
        }
        return 60;
    }

    public int m() {
        d dVar = this.w;
        if (dVar != null && dVar.k > 0) {
            return dVar.k;
        }
        return 300;
    }

    public boolean n(String str) {
        List<String> list;
        d dVar = this.w;
        if (dVar != null && (list = dVar.l) != null) {
            return list.contains(str);
        }
        return false;
    }

    public int o() {
        d dVar = this.w;
        if (dVar != null && dVar.m > 0) {
            return dVar.m;
        }
        return 100;
    }

    public int p() {
        d dVar = this.w;
        if (dVar != null && dVar.n > 0) {
            return dVar.n;
        }
        return BotDateUtil.DAY;
    }

    public int q() {
        d dVar = this.w;
        if (dVar != null && dVar.o > 0) {
            return dVar.o;
        }
        return 300;
    }

    public boolean r(PMMInterceptorType pMMInterceptorType) {
        List<String> list;
        d dVar = this.w;
        if (dVar != null && (list = dVar.p) != null) {
            return list.contains(pMMInterceptorType.getDesc());
        }
        return false;
    }

    public boolean s(String str) {
        List<String> list;
        d dVar = this.w;
        if (dVar != null && (list = dVar.r) != null) {
            return list.contains(str);
        }
        return false;
    }

    public b t(int i, String str) {
        Map map;
        d dVar = this.w;
        if (dVar != null && dVar.s != null && (map = (Map) l.h(dVar.s, String.valueOf(i))) != null) {
            return (b) l.h(map, str);
        }
        return null;
    }

    public Pair<Boolean, Integer> u() {
        List<e> list;
        try {
            d dVar = this.w;
            if (dVar != null && (list = dVar.q) != null && !list.isEmpty()) {
                long realLocalTimeV2 = ((TimeStamp.getRealLocalTimeV2() + 28800000) % 86400000) / 1000;
                for (e eVar : list) {
                    if (realLocalTimeV2 >= eVar.f19337a && realLocalTimeV2 <= eVar.b) {
                        return new Pair<>(true, Integer.valueOf(new Random().nextInt((eVar.c - eVar.d) + 1) + eVar.d));
                    }
                }
            }
        } catch (Throwable th) {
            Logger.logE("PddReport.PddReportConfiguration", "isHitPeakPeriod throw: " + l.r(th), "0");
        }
        return new Pair<>(false, 10);
    }

    public void c() {
        String configuration = Configuration.getInstance().getConfiguration("pdd_report.report_config", "{\n    \"report_count\": 15,\n    \"report_interval\": 30,\n    \"init_delay\": 10,\n    \"background_report_count\": 30,\n    \"background_report_interval\": 7200,\n    \"crash_keyword\": \"libcmtreport.so\",\n    \"crash_limit\": 2,\n    \"flush_paths\": [\n        \"/api/pmm/api\",\n        \"/api/pmm/page\",\n        \"/api/pmm/static\",\n        \"/api/pmm/defined\",\n        \"/api/pmm/front_err\",\n        \"/api/cmt/app\"\n    ],\n    \"max_value_length\": 10240,\n    \"background_allow_interval_wifi\": 300,\n    \"background_allow_interval_mobile\": 60,\n    \"storage_size_limit\": 100,\n    \"storage_expires\": 86400,\n    \"interceptor_white_list\": [\n        \"exp\"\n    ]\n}");
        Logger.logI("PddReport.PddReportConfiguration", "parsePddReportConfig, reportConfigStr:" + configuration, "0");
        this.w = (d) JSONFormatUtils.fromJson(configuration, d.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("flush_paths")

        /* renamed from: a  reason: collision with root package name */
        List<String> f19336a;
        @SerializedName("report_count")
        int b;
        @SerializedName("report_interval")
        int c;
        @SerializedName("init_delay")
        int d;
        @SerializedName("crash_keyword")
        String e;
        @SerializedName("crash_limit")
        int f;
        @SerializedName("max_value_length")
        int g;
        @SerializedName("background_report_count")
        int h;
        @SerializedName("background_report_interval")
        int i;
        @SerializedName("background_allow_interval_wifi")
        int j;
        @SerializedName("background_allow_interval_mobile")
        int k;
        @SerializedName("background_allow_white_list")
        List<String> l;
        @SerializedName("storage_size_limit")
        int m;
        @SerializedName("storage_expires")
        int n;
        @SerializedName("cache_report_count")
        int o;
        @SerializedName("interceptor_white_list")
        List<String> p;
        @SerializedName("peak_period_list")
        List<e> q;
        @SerializedName("report_internal_version_list")
        List<String> r;
        @SerializedName("data_drop_configs")
        Map<String, Map<String, b>> s;

        d() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class e {
        @SerializedName("zero_of_time_begin")

        /* renamed from: a  reason: collision with root package name */
        long f19337a;
        @SerializedName("zero_of_time_end")
        long b;
        @SerializedName("max_delay")
        int c;
        @SerializedName("min_delay")
        int d;

        e() {
        }
    }
}
