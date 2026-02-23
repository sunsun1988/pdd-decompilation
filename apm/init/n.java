package com.xunmeng.pinduoduo.apm.init;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.ClipData;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.aimi.android.common.build.ServerEnv;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.init.services.IPapmDebugUtilService;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.patch.PddPatchUtils;
import com.xunmeng.pinduoduo.pmm.utils.PMMTransferUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ah;
import com.xunmeng.router.Router;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class n implements com.xunmeng.pinduoduo.apm.common.b.g {
    private String ai(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 7) {
                    if (i != 8) {
                        return "leave";
                    }
                    return "sync_get";
                }
                return "initiative";
            }
            return "update";
        }
        return "enter";
    }

    private void ae() {
        try {
            if (!PddPapmHelper.h("papm_enable_report_get_pdd_id_from_backup_6970", true)) {
                return;
            }
            ErrorReportParams.a aVar = new ErrorReportParams.a();
            aVar.q(100487);
            aVar.o(97001);
            aVar.p("get PddId from backup");
            ITracker.PMMReport().errorReport(aVar.F());
        } catch (Throwable th) {
            Logger.w("Papm.Callback", "reportGetPddIdFromBackup error!", th);
        }
    }

    private String af() {
        try {
            return !PddPapmHelper.h("papm_enable_get_pdd_id_from_sp_6970", false) ? com.pushsdk.a.d : new String(com.xunmeng.pinduoduo.secure.d.a.q(Base64.decode(com.xunmeng.pinduoduo.sp_monitor.a.a(NewBaseApplication.getContext(), "pdd_config_common", 4, "com.xunmeng.pinduoduo.apm.init.m_12#b").getString("pdd_id_v1", com.pushsdk.a.d), 0), "bANoelxRIifGL8dUr5zc2ncyYkebkUkd"));
        } catch (Throwable th) {
            Logger.w("Papm.Callback", "getPddIdFromSp error!", th);
            return com.pushsdk.a.d;
        }
    }

    private Map<String, String> ag(PageStack pageStack) {
        String str;
        String pageSn;
        String str2;
        String str3;
        HashMap hashMap = new HashMap();
        String str4 = com.pushsdk.a.d;
        if (pageStack != null) {
            try {
                str = pageStack.page_url;
                pageSn = pageStack.getPageSn();
                String pageType = pageStack.getPageType();
                if (!TextUtils.isEmpty(pageType)) {
                    str2 = ac(pageType);
                } else {
                    str2 = com.pushsdk.a.d;
                }
                str3 = pageStack.page_url;
                if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("unknow")) {
                    str = pageStack.getActivityName();
                    str3 = pageStack.getActivityName();
                }
            } catch (Throwable th) {
                Logger.i("Papm.Callback", "currentPageInfo throw throwable.", th);
            }
        } else {
            str = com.pushsdk.a.d;
            pageSn = str;
            str2 = pageSn;
            str3 = str2;
        }
        if (str != null) {
            str4 = str;
        }
        if (str4.contains("?")) {
            str4 = str4.substring(0, str4.indexOf("?"));
        }
        if (str4.contains("/") && !str4.endsWith("/")) {
            str4 = str4.substring(str4.lastIndexOf("/") + 1);
        }
        hashMap.put("lastPageUrl", str4);
        hashMap.put("lastPageUrlWithParams", str3);
        hashMap.put("lastPageSn", pageSn);
        hashMap.put("lastPageType", str2);
        PageStack r = com.xunmeng.pinduoduo.api_router.a.a.a().r();
        if (r != null) {
            hashMap.put("referPageSn", r.getPageSn());
        }
        Logger.logI("Papm.Callback", "currentPageInfo lastPageUrl: " + str4 + " lastPageSn: " + pageSn, "0");
        return hashMap;
    }

    private int ah() {
        String l = PddPapmHelper.l("apm.common_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 60;
        }
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(l).optInt("page_log_count");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 60;
        }
    }

    private Map<String, String> aj(Context context) {
        PackageManager packageManager;
        HashMap hashMap = new HashMap();
        try {
            packageManager = context.getPackageManager();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "package_info", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
        }
        if (packageManager == null) {
            return hashMap;
        }
        PackageInfo a2 = com.xunmeng.pinduoduo.aop_defensor.d.a(packageManager, context.getPackageName(), 0);
        if (a2 == null) {
            return hashMap;
        }
        hashMap.put("first_install_date", DateUtil.formatDate(a2.firstInstallTime));
        hashMap.put("last_update_date", DateUtil.formatDate(a2.lastUpdateTime));
        String installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
        if (!TextUtils.isEmpty(installerPackageName)) {
            hashMap.put("installer_name", installerPackageName);
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean F() {
        return PddPapmHelper.h("ab_papm_enable_ssl_error_check_8000", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean G() {
        return PddPapmHelper.h("ab_papm_enable_finalize_callback_async_9040", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void N(String str, String str2) {
        Logger.logD(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void P(String str, String str2, Object... objArr) {
        Logger.logD(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void Q(String str, String str2) {
        Logger.logI(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void S(String str, String str2, Object... objArr) {
        Logger.logI(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void T(String str, String str2) {
        Logger.logW(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void V(String str, String str2) {
        Logger.logE(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void X(String str, String str2, Object... objArr) {
        Logger.logE(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void Z(CharSequence charSequence) {
        com.xunmeng.pinduoduo.clipboard.f.i(ClipData.newPlainText(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, charSequence), getClass().getName());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2 A[Catch: all -> 0x0163, TryCatch #0 {all -> 0x0163, blocks: (B:11:0x0084, B:15:0x00ab, B:17:0x00b1, B:20:0x00c5, B:24:0x00d1, B:29:0x00dc, B:31:0x00e2, B:32:0x00eb, B:34:0x00f1, B:36:0x00f7, B:38:0x0103, B:40:0x010b, B:41:0x0121, B:22:0x00cb, B:42:0x0135), top: B:53:0x0084 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.String ad() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.init.n.ad():java.lang.String");
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String d() {
        if (com.aimi.android.common.build.a.S > 1) {
            return String.valueOf(com.aimi.android.common.build.a.S);
        }
        return com.xunmeng.pinduoduo.apm.common.utils.b.i(com.xunmeng.pinduoduo.apm.common.c.h().n());
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean i() {
        return ((IPapmDebugUtilService) Router.build("DefaultPapmDebugUtilService").getGlobalService(IPapmDebugUtilService.class)).isDebugging();
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean j() {
        if (!PddPapmHelper.h("ab_papm_enable_open_autotest_mode_6970", false) || !com.aimi.android.common.build.a.T) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String k() {
        String str;
        try {
            str = com.aimi.android.common.auth.b.g();
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            str = com.pushsdk.a.d;
        }
        return str == null ? com.pushsdk.a.d : str;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public Map<String, String> o() {
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return hashMap;
        }
        try {
            hashMap.put("market_model", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
            hashMap.put("board", Build.BOARD);
            hashMap.put("hardware", Build.HARDWARE);
            hashMap.put("incremental", Build.VERSION.INCREMENTAL);
            if (Build.VERSION.SDK_INT >= 21) {
                hashMap.put("abilist", Arrays.toString(Build.SUPPORTED_ABIS));
            } else {
                hashMap.put("abilist", Build.CPU_ABI);
            }
            hashMap.put("secure_rooted", String.valueOf(com.xunmeng.pinduoduo.secure_interface.d.a().w()));
        } catch (Throwable th) {
            Logger.e("Papm.Callback", th);
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String p(Context context) {
        return com.xunmeng.pinduoduo.sensitive_api.j.c.o(context, n.class.getName());
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public Map<String, String> r() {
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return hashMap;
        }
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        SharedPreferences a2 = com.xunmeng.pinduoduo.sp_monitor.a.a(n, "kenit_share_config", 4, "com.xunmeng.pinduoduo.apm.init.m_12#customDataMap");
        hashMap.putAll(com.xunmeng.pinduoduo.safemode.l.o(n));
        try {
            hashMap.put("ua", m());
            String R = com.xunmeng.pinduoduo.arch.config.m.j().R();
            if (!TextUtils.isEmpty(R)) {
                hashMap.put("configVersion", R);
            }
            hashMap.put("abVersion", String.valueOf(com.xunmeng.pinduoduo.apollo.a.l().C()));
            hashMap.put("is_login", String.valueOf(com.aimi.android.common.auth.b.K()));
            hashMap.put("volantis_interval_no", String.valueOf(com.xunmeng.pinduoduo.arch.foundation.c.c().e().d()));
            hashMap.put("local_time", DateUtil.getOrderTime(System.currentTimeMillis()));
            String s = com.aimi.android.common.build.b.s();
            if (!TextUtils.isEmpty(s)) {
                hashMap.put("processStartCompName", s);
            }
            Map<String, String> o = o();
            if (o != null && !o.isEmpty()) {
                hashMap.putAll(o);
            }
            long ab = ab();
            if (ab > 0) {
                hashMap.put("lastPageStayTime", String.valueOf(ab));
            }
            hashMap.put("channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
            hashMap.put("rom_version", RomOsUtil.k());
            hashMap.put("ota_version", com.xunmeng.pinduoduo.basekit.commonutil.c.c());
            hashMap.put("security_patch", com.xunmeng.pinduoduo.basekit.commonutil.c.d());
            hashMap.put("first_api_level", String.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.c.f()));
            hashMap.put("build_date", com.xunmeng.pinduoduo.basekit.commonutil.c.e());
            hashMap.put("is64Bit", String.valueOf(com.aimi.android.common.util.n.j()));
            hashMap.put("apk_arch", String.valueOf(com.aimi.android.common.util.n.k(PddActivityThread.currentApplication())));
            hashMap.put("interval_version", com.aimi.android.common.build.a.n);
            hashMap.put("installToken", DeviceUtil.getUUID(com.xunmeng.pinduoduo.apm.common.c.h().n()));
            hashMap.put("patch_version", String.valueOf(com.aimi.android.common.build.a.P));
            hashMap.put("max_freq_of_cpus", com.xunmeng.pinduoduo.apm.common.utils.c.m());
            hashMap.put("device_benchmark_level", String.valueOf(com.xunmeng.pinduoduo.apm.common.utils.c.l(n)));
            if (a2 != null) {
                hashMap.put("patch_seq", String.valueOf(a2.getInt("kenit_current_patch_seq", 0)));
                hashMap.put("download_patch_version", String.valueOf(a2.getInt("kenit_download_patch_version", 0)));
            }
        } catch (Throwable th) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VJ", "0", Log.getStackTraceString(th));
        }
        try {
            hashMap.put("version_change", com.xunmeng.pinduoduo.util.l.d(com.aimi.android.common.build.a.n));
        } catch (Throwable th2) {
            Logger.e("Papm.Callback", th2);
        }
        try {
            if (com.aimi.android.common.build.a.s) {
                hashMap.put("tiny_version", com.aimi.android.common.build.a.f);
            }
        } catch (Throwable th3) {
            Logger.e("Papm.Callback", th3);
        }
        try {
            String a3 = ah.a();
            if (!TextUtils.isEmpty(a3)) {
                hashMap.put("instrumentationChain", a3);
            }
        } catch (Throwable th4) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VJ", "0", Log.getStackTraceString(th4));
        }
        Map<String, String> aj = aj(n);
        if (aj != null && !aj.isEmpty()) {
            hashMap.putAll(aj);
        }
        try {
            hashMap.put("patchStatus", PddPatchUtils.d(n).name());
        } catch (Throwable th5) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VJ", "0", Log.getStackTraceString(th5));
        }
        try {
            Pair<String, String> currentPreRenderStatus = com.xunmeng.pinduoduo.bc.b.a().b().getCurrentPreRenderStatus();
            if (currentPreRenderStatus != null && !TextUtils.isEmpty((CharSequence) currentPreRenderStatus.first) && !TextUtils.isEmpty((CharSequence) currentPreRenderStatus.second)) {
                hashMap.put((String) currentPreRenderStatus.first, (String) currentPreRenderStatus.second);
            }
        } catch (Throwable th6) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VJ", "0", Log.getStackTraceString(th6));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "from_auto_test", String.valueOf(com.aimi.android.common.build.a.T));
        try {
            Map<String, String> c = com.xunmeng.pinduoduo.apm.common.protocol.a.a().c();
            if (!c.isEmpty()) {
                hashMap.putAll(c);
            }
        } catch (Throwable th7) {
            Logger.i("Papm.Callback", "customDataMap error.", th7);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "debugVersion", String.valueOf(com.xunmeng.pinduoduo.apm.common.protocol.a.a().j()));
        return hashMap;
    }

    public static String ac(String str) {
        char c;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -1832410925) {
            if (i == 117588 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "web")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "pdd_lego_v8_container")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                return "native";
            }
            return "h5";
        }
        return "lego";
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String A(boolean z) {
        return com.xunmeng.pinduoduo.apm.common.b.h.e(this, z);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public com.xunmeng.pinduoduo.common.upload.b.a B() {
        return com.xunmeng.pinduoduo.apm.common.b.h.f(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String C() {
        return com.xunmeng.pinduoduo.apm.common.b.h.g(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String D() {
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            return "log.pinduoduo.com";
        }
        return "file.hutaojie.com";
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void E() {
        com.xunmeng.pinduoduo.apm.process_record.a.a().b();
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String H() {
        return com.xunmeng.pinduoduo.apm.common.b.h.h(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void I(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, boolean z) {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return;
        }
        com.aimi.android.common.cmt.a.a().z(j, map, map2, map3, z);
        final boolean z2 = false;
        try {
            z2 = !PMMTransferUtil.b(j);
            if (z2) {
                if (!PddPapmHelper.H()) {
                    return;
                }
                ITracker.PMMReport().customReport(new c.a().q(j).l(map).n(map2).p(map3).v());
            }
        } catch (Throwable th) {
            Logger.w("Papm.Callback", "pmm report error", th);
        }
        if (j == 10332) {
            PapmThreadPool.b().h().postDelayed("PapmCrashTask#reportPmmDate", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.n.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (!PddPapmHelper.H()) {
                            return;
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("report_date", "report_date_all");
                        ITracker.PMMReport().customReport(new c.a().q(91401L).l(hashMap).v());
                        if (z2) {
                            hashMap.put("report_date", "report_date_cmt");
                            ITracker.PMMReport().customReport(new c.a().q(91401L).l(hashMap).v());
                        }
                    } catch (Throwable th2) {
                        Logger.w("Papm.Callback", "report cmt error!", th2);
                    }
                }
            }, 3000L);
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public ProcessBuilder J(List<String> list, String str) {
        return com.xunmeng.pinduoduo.sensitive_api.d.a.f(list, str);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public Process K(String[] strArr, String str) throws IOException {
        return com.xunmeng.pinduoduo.sensitive_api.d.a.d(strArr, str);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean L() {
        if (!PddPapmHelper.M()) {
            return com.xunmeng.pinduoduo.apm.common.utils.k.c();
        }
        return com.xunmeng.basiccomponent.connectivity.a.f.r(com.xunmeng.pinduoduo.apm.common.c.h().n());
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean M() {
        if (!PddPapmHelper.M()) {
            return com.xunmeng.pinduoduo.apm.common.utils.k.b();
        }
        return com.xunmeng.basiccomponent.connectivity.a.f.n(com.xunmeng.pinduoduo.apm.common.c.h().n());
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public long Y() {
        return com.xunmeng.pinduoduo.apm.common.b.h.i(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String a() {
        if (g()) {
            if (com.aimi.android.common.build.a.s) {
                return "59";
            }
            if (com.aimi.android.common.build.a.q) {
                return "33";
            }
            return GalerieService.APPID_C;
        } else if (com.aimi.android.common.build.a.s) {
            return "44";
        } else {
            if (com.aimi.android.common.build.a.q) {
                return "20";
            }
            return "1";
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String aa() {
        return com.aimi.android.common.build.b.s();
    }

    public long ab() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return -1L;
        }
        try {
            PageStack p = com.xunmeng.pinduoduo.api_router.a.a.a().p();
            if (p == null) {
                return -1L;
            }
            return SystemClock.elapsedRealtime() - p.createTime;
        } catch (Throwable th) {
            Logger.i("Papm.Callback", com.pushsdk.a.d, th);
            return -1L;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String e() {
        try {
            return com.xunmeng.pinduoduo.basekit.a.b.b().c();
        } catch (Throwable unused) {
            return EBizType.UNKNOWN_BIZCODE;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean g() {
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c() && !com.xunmeng.pinduoduo.apm.common.protocol.a.a().f()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean h() {
        if (!com.xunmeng.pinduoduo.bridge.a.e() && !com.aimi.android.common.build.a.T) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String l() {
        String af = af();
        if (!TextUtils.isEmpty(af)) {
            return af;
        }
        try {
            af = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
        if (TextUtils.isEmpty(af)) {
            af = PddPapmHelper.c("pddId");
            if (!TextUtils.isEmpty(af)) {
                ae();
            }
        }
        if (TextUtils.isEmpty(af)) {
            return com.pushsdk.a.d;
        }
        return af;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String m() {
        String str;
        try {
            str = com.xunmeng.pinduoduo.basekit.a.b.b().b();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            return "android/" + Build.MANUFACTURER + "/" + com.xunmeng.pinduoduo.apm.common.c.h().o().n() + "/" + Build.VERSION.RELEASE;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String n() {
        return com.xunmeng.pinduoduo.basekit.commonutil.c.b();
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String q() {
        return com.xunmeng.pinduoduo.apm.common.b.h.a(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String s() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K() || !PddPapmHelper.j("ab_memory_open_monitor_5270", true)) {
            return com.pushsdk.a.d;
        }
        return ad();
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public Map<String, String> t() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return null;
        }
        return ag(com.xunmeng.pinduoduo.api_router.a.a.a().p());
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public List<Map<String, String>> u() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(com.xunmeng.pinduoduo.api_router.a.a.a().c());
        while (V.hasNext()) {
            arrayList.add(ag((PageStack) V.next()));
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String v() {
        String str;
        Map<String, String> t = t();
        if (t != null && t.containsKey("lastPageUrl")) {
            str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(t, "lastPageUrl");
        } else {
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean w() {
        return com.aimi.android.common.build.b.v();
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public boolean x() {
        return com.xunmeng.pinduoduo.apm.common.b.h.b(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String y(boolean z) {
        return com.xunmeng.pinduoduo.apm.common.b.h.c(this, z);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String z(boolean z) {
        return com.xunmeng.pinduoduo.apm.common.b.h.d(this, z);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void O(String str, String str2, Throwable th) {
        Logger.d(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void R(String str, String str2, Throwable th) {
        Logger.i(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void U(String str, String str2, Throwable th) {
        Logger.w(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public void W(String str, String str2, Throwable th) {
        Logger.e(str, str2, th);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String b() {
        return com.aimi.android.common.build.a.h;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String c() {
        return com.aimi.android.common.build.a.n;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.g
    public String f() {
        return "main";
    }
}
