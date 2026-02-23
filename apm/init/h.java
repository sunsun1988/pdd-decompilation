package com.xunmeng.pinduoduo.apm.init;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.apm.common.protocol.BaseReportInfo;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.leak.LeakPayload;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import mecox.webkit.WebView;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h implements com.xunmeng.pinduoduo.apm.leak.a.e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6639a;

    private void w(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f6639a, false, 20308).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.", "tellAggregationServerFileUrl");
        String f = com.xunmeng.pinduoduo.apm.common.utils.g.f(BaseReportInfo.a.b().d(com.xunmeng.pinduoduo.apm.common.utils.g.f(new LeakPayload(str))).c("MEMORY_AGGREGATION").e(str2).f());
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.", "tellAggregationServerFileUrl content is : " + f);
        if (TextUtils.isEmpty(f)) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.d.b.d(f);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20232);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.j("ab_online_leak_monitor_5430", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20242);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_enable_leak_monitor_debug_7060", true);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20252);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.j("ab_online_leak_repair_5430", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20264);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_online_dump_hprof_7060", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public int f() {
        int a2;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20271);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String i = PddPapmHelper.i("papm_max_dump_support_os_version_97", "33");
        if (TextUtils.isEmpty(i) || (a2 = com.xunmeng.pinduoduo.apm.common.c.a.a(i)) == 0) {
            return 33;
        }
        return a2;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20272);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_crop_hprof_7060", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20278);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_crop_hprof_for_oom_7090", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public void i(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f6639a, false, 20287).f1422a && (view instanceof WebView)) {
            v((WebView) view);
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public HashSet<String> j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20292);
        if (c.f1422a) {
            return (HashSet) c.b;
        }
        HashSet<String> hashSet = new HashSet<>();
        String l = PddPapmHelper.l("Papm.apm_leak_black_list", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return hashSet;
        }
        try {
            JSONArray c2 = com.xunmeng.pinduoduo.aop_defensor.k.c(l);
            for (int i = 0; i < c2.length(); i++) {
                String optString = c2.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.", "leak detector black list className:" + optString);
                    hashSet.add(optString);
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return hashSet;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public Bitmap k(Drawable drawable) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{drawable}, this, f6639a, false, 20300);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        if (drawable instanceof com.bumptech.glide.load.resource.bitmap.j) {
            return ((com.bumptech.glide.load.resource.bitmap.j) drawable).c();
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public long l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20302);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        String l = PddPapmHelper.l("Papm.leak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 52428800L;
        }
        try {
            long optLong = com.xunmeng.pinduoduo.aop_defensor.k.a(l).optLong("zip_max_size");
            if (optLong == 0) {
                return 52428800L;
            }
            return optLong;
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 52428800L;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public void m(String... strArr) {
        if (com.android.efix.d.c(new Object[]{strArr}, this, f6639a, false, 20305).f1422a) {
            return;
        }
        Map<String, String> track = ITracker.event().with(com.xunmeng.pinduoduo.apm.common.c.h().n()).op(IEventTrack.Op.PERF).subOp("pdd_power_statistics").append("type", "99").append("biz_app", "pdd").append("pdd_id", com.xunmeng.pinduoduo.apm.common.protocol.a.a().h()).append("app_version", com.xunmeng.pinduoduo.apm.common.c.h().o().c()).append("system_version", Build.VERSION.SDK_INT).append("rom_version", RomOsUtil.k()).append("dump_timestamp", strArr[1]).append("hprof_url", strArr[0]).track();
        HashMap hashMap = new HashMap();
        String replace = UUID.randomUUID().toString().replace("-", com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "hprof_url", strArr[0]);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_timestamp", strArr[1]);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "traceId", replace);
        ITracker.PMMReport().customReport(new c.a().q(90569L).n(hashMap).v());
        if (PddPapmHelper.j("ab_papm_agg_63500", false)) {
            w(strArr[0], replace);
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.", "trackHprofFileUrl res: " + track);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public Map<String, String> n() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20309);
        if (c.f1422a) {
            return (Map) c.b;
        }
        try {
            str = com.xunmeng.pinduoduo.apollo.a.l().I().g("LEAK");
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Leak.", "customData error.", th);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "vids", str);
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public long o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20310);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        String l = PddPapmHelper.l("Papm.leak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 120000L;
        }
        try {
            long optLong = com.xunmeng.pinduoduo.aop_defensor.k.a(l).optLong("refMaxHoldTime");
            if (optLong == 0) {
                return 120000L;
            }
            return optLong;
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 120000L;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20311);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.j("ab_tell_server_hprof_file_url_by_cmt_6250", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20312);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_online_leak_enable_detect_vm_6720", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20313);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_online_leak_enable_detect_fra_view_6720", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20314);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("papm_enable_delete_large_zip_file_7010", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public void t(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f6639a, false, 20315).f1422a || TextUtils.isEmpty(str) || !PddPapmHelper.h("papm_enable_oom_hprof_report_wrong_6087", false)) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "hprof_url", str);
        com.xunmeng.pinduoduo.apm.crash.core.a.l().y(new Throwable(), hashMap);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.e
    public com.xunmeng.pinduoduo.apm.leak.a.f u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6639a, false, 20316);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.leak.a.f) c.b;
        }
        return new a();
    }

    private static void v(WebView webView) {
        if (com.android.efix.d.c(new Object[]{webView}, null, f6639a, true, 20295).f1422a) {
            return;
        }
        try {
            webView.clearCache(true);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "recycleWebView error.", th);
        }
        try {
            webView.clearHistory();
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "recycleWebView error.", th2);
        }
        try {
            webView.clearFormData();
        } catch (Throwable th3) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "recycleWebView error.", th3);
        }
        try {
            webView.clearMatches();
        } catch (Throwable th4) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "recycleWebView error.", th4);
        }
        try {
            webView.clearSslPreferences();
        } catch (Throwable th5) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "recycleWebView error.", th5);
        }
        try {
            webView.clearView();
        } catch (Throwable th6) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "recycleWebView error.", th6);
        }
        try {
            webView.destroy();
        } catch (Throwable th7) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "recycleWebView error.", th7);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class a implements com.xunmeng.pinduoduo.apm.leak.a.f {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6640a;

        private void k(final String str, final String str2, final Map<String, String> map) {
            if (com.android.efix.d.c(new Object[]{str, str2, map}, this, f6640a, false, 20233).f1422a) {
                return;
            }
            try {
                PapmThreadPool.b().h().post("PapmHprofTask#reporHprofTracker", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.h.a.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f6641a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f6641a, false, 20230).f1422a) {
                            return;
                        }
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put(str, str2);
                            ITracker.PMMReport().customReport(new c.a().q(91496L).l(hashMap).n(map).v());
                        } catch (Exception e) {
                            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "report task error", e);
                        }
                    }
                });
            } catch (Exception e) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.", "post report task error", e);
            }
        }

        private void l(String str, Map<String, String> map) {
            if (com.android.efix.d.c(new Object[]{str, map}, this, f6640a, false, 20238).f1422a || !PddPapmHelper.h("papm_enable_hprof_common_tracker_report_7010", true)) {
                return;
            }
            k("tag_hprof_common_tracker", str, map);
        }

        private void m(String str, Map<String, String> map) {
            if (com.android.efix.d.c(new Object[]{str, map}, this, f6640a, false, 20279).f1422a || !PddPapmHelper.h("papm_enable_oom_hprof_upload_tracker_report_7010", true)) {
                return;
            }
            k("tag_oom_hprof_upload_period", str, map);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void b(int i, long j) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Long(j)}, this, f6640a, false, 20240).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_start_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j));
            l("hprof_period_start_dump", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void c(int i, long j, long j2, boolean z) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Long(j), new Long(j2), new Byte(z ? (byte) 1 : (byte) 0)}, this, f6640a, false, 20244).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_result", String.valueOf(z));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_cost_time", String.valueOf(j2));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_finish_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j));
            l("hprof_period_finish_dump", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void d(int i, boolean z, long j, long j2, long j3) {
            double d;
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Long(j), new Long(j2), new Long(j3)}, this, f6640a, false, 20246).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "crop_result", String.valueOf(z));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_cost_time", String.valueOf(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "origin_hprof_size", String.valueOf(j2));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "crop_hprof_size", String.valueOf(j3));
            if (j2 == 0) {
                d = -1.0d;
            } else {
                double d2 = j3;
                double d3 = j2;
                Double.isNaN(d2);
                Double.isNaN(d3);
                d = d2 / d3;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "crop_ratio", String.valueOf(d));
            l("hprof_period_crop_hprof", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void e(int i, long j, long j2) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Long(j), new Long(j2)}, this, f6640a, false, 20247).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "file_size", String.valueOf(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "threshold", String.valueOf(j2));
            l("hprof_period_delete_because_too_large", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void f(int i, long j, long j2) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Long(j), new Long(j2)}, this, f6640a, false, 20256).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "delete_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "zip_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j2));
            l("hprof_period_delete_because_too_old", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void g(int i, long j, long j2) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Long(j), new Long(j2)}, this, f6640a, false, 20261).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "file_size", String.valueOf(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "start_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j2));
            l("hprof_period_start_upload", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void h(int i, boolean z, String str, long j, long j2, long j3) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), str, new Long(j), new Long(j2), new Long(j3)}, this, f6640a, false, 20273).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "success", String.valueOf(z));
            if (str == null) {
                str = "null";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "file", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "file_size", String.valueOf(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "upload_finish_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j2));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cost_time_ms", String.valueOf(j3));
            l("hprof_period_upload_success", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void i(long j, long j2) {
            if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f6640a, false, 20286).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "find_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j2));
            m("oom_hporf_upload_period_find_oom_hprof", hashMap);
        }

        @Override // com.xunmeng.pinduoduo.apm.leak.a.f
        public void j(long j, long j2) {
            if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f6640a, false, 20289).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "find_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_time", com.xunmeng.pinduoduo.apm.common.utils.b.g(j2));
            m("oom_hporf_upload_period_cancel_because_too_close", hashMap);
        }

        private a() {
        }
    }
}
