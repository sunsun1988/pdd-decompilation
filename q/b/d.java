package com.xunmeng.pinduoduo.q.b;

import android.app.PddActivityThread;
import android.content.Intent;
import android.os.Build;
import android.os.PddSystemProperties;
import android.text.TextUtils;
import com.aimi.android.common.util.n;
import com.android.efix.PatchRunningInfo;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private Map<String, Long> d;
    private long e;
    private final Map<String, String> f;
    private final String g;
    private final Map<String, Long> h;
    private final Map<String, Long> i;
    private final Map<String, String> j;
    private a k;

    private void l() {
        if (AbTest.isTrue("ab_cold_start_report_platform_6770", false)) {
            String str = PddSystemProperties.get("ro.mediatek.platform", com.pushsdk.a.d);
            String str2 = PddSystemProperties.get("ro.soc.model", com.pushsdk.a.d);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2) && !l.R("kirin", str2)) {
                    str = str2;
                } else {
                    str = PddSystemProperties.get("ro.hardware", com.pushsdk.a.d);
                    if (l.R("qcom", str)) {
                        str = PddSystemProperties.get("ro.board.platform", com.pushsdk.a.d);
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                str = "none";
            }
            l.I(this.f, "board_platform_info", str.toLowerCase());
        }
    }

    private void m(Long l, Map<String, Long> map) {
        Long l2 = (Long) l.h(this.d, "home_activity_create_start");
        if (l2 != null && l != null) {
            l.I(map, "splash_startup_ct", Long.valueOf(p.c(l2) - p.c(l)));
        }
    }

    private void n(Long l, Map<String, Long> map) {
        Long l2 = (Long) l.h(this.d, "home_activity_create_start");
        if (l2 != null && l != null) {
            l.I(map, "home_startup_ct", Long.valueOf(p.c(l) - p.c(l2)));
        }
    }

    private void o(Map<String, Long> map) {
        Long l = (Long) l.h(this.d, "home_activity_create_start");
        Long l2 = (Long) l.h(this.d, "home_activity_visible_new");
        if (l != null && l2 != null) {
            l.I(map, "virtual_home_startup_ct", Long.valueOf(p.c(l2) - p.c(l)));
        }
    }

    private void r(Map<String, Long> map) {
        Map<String, Long> map2 = this.h;
        if (map2 != null && !map2.isEmpty() && l.M(this.h) < 200) {
            map.putAll(this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(Map<String, Long> map) {
        boolean z;
        int i = com.aimi.android.common.build.a.g;
        if (i == com.aimi.android.common.build.a.e) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (AbTest.instance().isFlowControl("ab_control_main_version_sample_4880", false)) {
                Logger.logI("ColdStart.ColdStartTaskKibanaReporter", i + "冷启动上报成功", "0");
                ITracker.PMMReport().customReport(new c.a().q(10086L).n(this.f).o(map).v());
            }
        } else if (AbTest.instance().isFlowControl("ab_control_gray_version_sample_4880", false)) {
            Logger.logI("ColdStart.ColdStartTaskKibanaReporter", i + "冷启动上报成功", "0");
            ITracker.PMMReport().customReport(new c.a().q(10086L).n(this.f).o(map).v());
        }
        a aVar = this.k;
        if (aVar != null) {
            aVar.g();
        }
    }

    private void t(Map<String, Long> map) {
        Object obj;
        Long l = (Long) l.h(map, "home_activity_visible");
        Long l2 = (Long) l.h(map, "diff_app_to_splash");
        boolean z = true;
        if (l != null && p.c(l) <= VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT && l2 != null && p.c(l2) <= 1000) {
            Iterator V = l.V(Arrays.asList("splash_create_start_1", "home_activity_create_end_1", "home_activity_resume_start_1", "privacy_dialog", "permission_denied", "permission_dialog_click", "permission_granted", "permission_never_ask", "fragment_activity_created_start_1", "permission_request_permission_dialog_show"));
            while (V.hasNext()) {
                if (map.containsKey((String) V.next())) {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Map<String, String> map2 = this.f;
        String str = "1";
        if (z) {
            obj = "1";
        } else {
            obj = "0";
        }
        l.I(map2, "is_add_apm", obj);
        Map<String, String> map3 = this.f;
        if (!map.containsKey("splash_jump_home")) {
            str = "0";
        }
        l.I(map3, "isJumpHome", str);
        if (NewBaseApplication.b != null && AbTest.isTrue("ab_start_report_device_level_6670", false)) {
            l.I(this.f, "device_level", String.valueOf(com.xunmeng.pinduoduo.apm.common.utils.c.l(NewBaseApplication.b)));
        }
    }

    private void v(Map<String, Long> map) {
        String str = "1";
        if (com.aimi.android.common.build.a.p) {
            l.I(this.f, "is_patch_apk", "1");
        } else {
            l.I(this.f, "is_patch_apk", "0");
        }
        if (!TextUtils.isEmpty(PatchRunningInfo.PATCH_TAG)) {
            l.I(this.f, "patch_tag", PatchRunningInfo.PATCH_TAG);
        }
        if (!TextUtils.isEmpty(PatchRunningInfo.PATCH_VID)) {
            String tag = AbTest.getTag(PatchRunningInfo.PATCH_VID);
            if (!TextUtils.isEmpty(tag)) {
                l.I(this.f, "patch_vid", tag);
            }
        }
        l.I(this.f, "apkArch", n.k(PddActivityThread.getApplication()));
        Map<String, String> map2 = this.f;
        if (!n.j()) {
            str = "0";
        }
        l.I(map2, "isCpu64Bit", str);
    }

    public void b() {
        Map<String, Long> map = this.d;
        boolean z = true;
        boolean z2 = false;
        if (map != null && !map.isEmpty() && this.e > 0 && !TextUtils.isEmpty(this.g)) {
            int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("coldStartUp.app_cold_start_kibana_report_max_num", "300"));
            Logger.logI("ColdStart.ColdStartTaskKibanaReporter", "app_cold_start_kibana_report_max_num:" + a2, "0");
            if (a2 <= 0) {
                a2 = 300;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l.M(this.d) > a2) {
                Logger.logI("ColdStart.ColdStartTaskKibanaReporter", "elapsedRealTimeMap.size() = " + l.M(this.d) + "> maxNum", "0");
                z = false;
            }
            if (!this.d.containsKey("splash_jump_home")) {
                z = false;
            }
            Long l = (Long) l.h(this.d, "app_create_end");
            Long l2 = (Long) l.h(this.d, "splash_create_start");
            Long l3 = (Long) l.h(this.d, "home_activity_visible");
            m(l, linkedHashMap);
            n(l3, linkedHashMap);
            o(linkedHashMap);
            if (l != null && l2 != null && l3 != null) {
                l.I(linkedHashMap, "diff_app_to_splash", Long.valueOf(p.c(l2) - p.c(l)));
                z2 = z;
            } else {
                Logger.logI("ColdStart.ColdStartTaskKibanaReporter", "appCreateEndTime = " + l + ", splashCreateStartTime = " + l2 + ", homeActivityVisible = " + l3, "0");
            }
            for (Map.Entry<String, Long> entry : this.d.entrySet()) {
                long c = p.c(entry.getValue());
                long j = c - this.e;
                if (j < 0) {
                    Logger.logE("ColdStart.ColdStartTaskKibanaReporter", "diffTime < 0, ignore this key = " + entry.getValue(), "0");
                } else if (l.R("home_cold_start", this.g) && l3 != null && c > p.c(l3)) {
                    Logger.logE("ColdStart.ColdStartTaskKibanaReporter", "is not home cold start or time > homeActivityVisible, time = " + c, "0");
                } else {
                    l.I(linkedHashMap, entry.getKey(), Long.valueOf(j));
                }
            }
            v(linkedHashMap);
            r(linkedHashMap);
            l();
            q(linkedHashMap);
            if (z2) {
                p(linkedHashMap);
            }
            this.d.clear();
            return;
        }
        Logger.logI("ColdStart.ColdStartTaskKibanaReporter", h.h("param invalid, startProcessTime = %s, coldStartType = %s", Long.valueOf(this.e), this.g), "0");
    }

    public d(Map<String, Long> map, Map<String, String> map2, Map<String, Long> map3, Map<String, Long> map4, Map<String, String> map5, long j, String str) {
        this.d = map;
        this.e = j;
        this.f = map2;
        this.g = str;
        this.h = map3;
        this.i = map4;
        this.j = map5;
    }

    private void p(final Map<String, Long> map) {
        t(map);
        if (l.R("home_cold_start", this.g)) {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Startup).postDelayed("ColdStartTaskKibanaReporter#reportKibana", new Runnable() { // from class: com.xunmeng.pinduoduo.q.b.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.s(map);
                }
            }, com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("coldStartUp.delay_kibana_report_time_5100", "1000"), 1000));
            u(map);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000736f", "0");
        }
    }

    private void q(Map<String, Long> map) {
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            Logger.logI("ColdStart.ColdStartTaskKibanaReporter", entry.getKey() + ":" + entry.getValue(), "0");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736g", "0");
        for (Map.Entry<String, String> entry2 : this.f.entrySet()) {
            Logger.logI("ColdStart.ColdStartTaskKibanaReporter", entry2.getKey() + ":" + entry2.getValue(), "0");
        }
    }

    private void u(Map<String, Long> map) {
        if (!AbTest.instance().isFlowControl("ab_report_benchmark_data_4850", false)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
            sb.append("&");
        }
        for (Map.Entry<String, Long> entry2 : this.i.entrySet()) {
            long c = p.c(entry2.getValue()) - this.e;
            if (c < 0) {
                Logger.logE("ColdStart.ColdStartTaskKibanaReporter", "diffTime < 0, ignore this key = " + entry2.getValue(), "0");
            } else {
                sb.append(entry2.getKey());
                sb.append("=");
                sb.append(c);
                sb.append("&");
            }
        }
        for (Map.Entry<String, String> entry3 : this.j.entrySet()) {
            sb.append(entry3.getKey());
            sb.append("=");
            sb.append(entry3.getValue());
            sb.append("&");
        }
        for (Map.Entry<String, String> entry4 : this.f.entrySet()) {
            sb.append(entry4.getKey());
            sb.append("=");
            sb.append(entry4.getValue());
            sb.append("&");
        }
        sb.append("currentTimeStamp");
        sb.append("=");
        sb.append(System.currentTimeMillis());
        sb.append("&");
        sb.append("appVersion");
        sb.append("=");
        sb.append(com.aimi.android.common.build.a.h);
        sb.append("&");
        sb.append("appVersionCode");
        sb.append("=");
        sb.append(com.aimi.android.common.build.a.g);
        sb.append("&");
        sb.append("internalVersion");
        sb.append("=");
        sb.append(com.aimi.android.common.build.a.n);
        byte[] b = b.b(sb.toString());
        Intent intent = new Intent();
        intent.setClassName("com.xunmeng.eagle.startup", "com.xunmeng.eagle.startup.ColdStartupService");
        if (b != null) {
            intent.putExtra("cold_startup_bytes", b);
        }
        intent.setAction("com.xunmeng.pinduoduo.benchmark.coldstartup");
        if (Build.VERSION.SDK_INT >= 26) {
            com.xunmeng.pinduoduo.sa.aop.c.b(PddActivityThread.getApplication(), intent, "com.xunmeng.pinduoduo.coldstart.reporter.b_0#g");
        } else {
            com.xunmeng.pinduoduo.sa.aop.c.a(PddActivityThread.getApplication(), intent, "com.xunmeng.pinduoduo.coldstart.reporter.b_0#g");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736k", "0");
    }

    public void a(a aVar) {
        this.k = aVar;
    }
}
