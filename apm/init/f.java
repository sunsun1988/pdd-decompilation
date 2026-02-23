package com.xunmeng.pinduoduo.apm.init;

import android.app.ApplicationExitInfo;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.api_router.a.a;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.apm.common.UnwindUtils;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.common.utils.j;
import com.xunmeng.pinduoduo.apm.crash.activity.EmptyActivity;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.apm.init.methodtrace.IMethodTraceGlobalService;
import com.xunmeng.pinduoduo.apm.xunwind.XUnwind;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sp_monitor.SpAnrData;
import com.xunmeng.pinduoduo.sp_monitor.b;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements com.xunmeng.pinduoduo.apm.b.e {
    public static com.android.efix.a Q;

    private void U() {
        if (com.android.efix.d.c(new Object[0], this, Q, false, 3251).f1422a || !com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            return;
        }
        com.xunmeng.pinduoduo.api_router.a.a.a().s(new a.InterfaceC0354a() { // from class: com.xunmeng.pinduoduo.apm.init.f.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6634a;

            @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
            public void d(PageStack pageStack) {
                if (com.android.efix.d.c(new Object[]{pageStack}, this, f6634a, false, 20226).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "IPageChangeListener.onUpdate.");
                PapmThreadPool.b().h().postAtFrontOfQueue("PddCrashPluginCallback#updatePageInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.f.5.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f6635a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f6635a, false, 20224).f1422a) {
                            return;
                        }
                        com.xunmeng.pinduoduo.apm.crash.core.b.g();
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
            public void b(PageStack pageStack) {
            }

            @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
            public void c(PageStack pageStack) {
            }
        });
    }

    private void W(Service service, String str) {
        NotificationManager notificationManager;
        if (com.android.efix.d.c(new Object[]{service, str}, this, Q, false, 3321).f1422a || service == null || (notificationManager = (NotificationManager) service.getSystemService("notification")) == null) {
            return;
        }
        NotificationChannel notificationChannel = null;
        try {
            notificationChannel = notificationManager.getNotificationChannel(str);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
        if (notificationChannel == null) {
            notificationChannel = new NotificationChannel(str, "其他通知", 0);
        }
        try {
            notificationManager.createNotificationChannel(notificationChannel);
        } catch (Throwable th2) {
            ThrowableExtension.printStackTrace(th2);
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3307);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_apm_upload_process_exit_6790", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public com.xunmeng.pinduoduo.apm.crash.processexit.a D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3308);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.crash.processexit.a) c.b;
        }
        return (com.xunmeng.pinduoduo.apm.crash.processexit.a) com.xunmeng.pinduoduo.apm.common.utils.g.d(PddPapmHelper.l("apm.process_exit_config", "{\n    \"exit_reasons_ab_keys\": {\n        \"0\": \"ab_apm_reason_unknown_6780\",\n        \"2\": \"ab_apm_reason_signaled_6780\",\n        \"3\": \"ab_apm_reason_low_memory_6780\",\n        \"9\": \"ab_apm_reason_resource_usage_6780\",\n        \"13\": \"ab_apm_reason_other_6780\"\n    }\n}"), com.xunmeng.pinduoduo.apm.crash.processexit.a.class);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void E(final ApplicationExitInfo applicationExitInfo) {
        if (com.android.efix.d.c(new Object[]{applicationExitInfo}, this, Q, false, 3343).f1422a) {
            return;
        }
        PapmThreadPool.b().h().post("Papm#AnrRecordMonitorReportTask", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.f.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6638a;

            /* JADX WARN: Removed duplicated region for block: B:37:0x00c4 A[Catch: Exception -> 0x0172, TryCatch #0 {Exception -> 0x0172, blocks: (B:5:0x0010, B:8:0x0017, B:11:0x0021, B:17:0x006b, B:18:0x008c, B:20:0x0096, B:29:0x00ac, B:31:0x00b6, B:37:0x00c4, B:39:0x00ce, B:41:0x00eb, B:40:0x00dd, B:42:0x00f6, B:50:0x010b, B:52:0x0115, B:54:0x0132, B:53:0x0124, B:56:0x013f, B:58:0x0149, B:60:0x0166, B:59:0x0158), top: B:65:0x0010 }] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x010b A[Catch: Exception -> 0x0172, TryCatch #0 {Exception -> 0x0172, blocks: (B:5:0x0010, B:8:0x0017, B:11:0x0021, B:17:0x006b, B:18:0x008c, B:20:0x0096, B:29:0x00ac, B:31:0x00b6, B:37:0x00c4, B:39:0x00ce, B:41:0x00eb, B:40:0x00dd, B:42:0x00f6, B:50:0x010b, B:52:0x0115, B:54:0x0132, B:53:0x0124, B:56:0x013f, B:58:0x0149, B:60:0x0166, B:59:0x0158), top: B:65:0x0010 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 379
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.init.f.AnonymousClass8.run():void");
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public com.xunmeng.pinduoduo.apm.anr.cause.a G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3335);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.anr.cause.a) c.b;
        }
        return (com.xunmeng.pinduoduo.apm.anr.cause.a) com.xunmeng.pinduoduo.apm.common.utils.g.d(PddPapmHelper.i("ab_anr_cause_parse_config_7090", com.pushsdk.a.d), com.xunmeng.pinduoduo.apm.anr.cause.a.class);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public com.xunmeng.pinduoduo.apm.anr.cause.a.b H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3337);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.anr.cause.a.b) c.b;
        }
        com.xunmeng.pinduoduo.apm.e.e m = PddPapmHelper.m();
        if (m != null && m.f6607a) {
            return new com.xunmeng.pinduoduo.apm.init.a.a();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public com.xunmeng.pinduoduo.apm.anr.cause.a.c I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3339);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.anr.cause.a.c) c.b;
        }
        return new com.xunmeng.pinduoduo.apm.anr.cause.a.a();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public com.xunmeng.pinduoduo.apm.anr.cause.a.d J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3359);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.anr.cause.a.d) c.b;
        }
        return com.xunmeng.pinduoduo.apm.b.f.J(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3348);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("papm_enable_runtime_memory_info_check_after_anr_6900", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void L(j.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, Q, false, 3349).f1422a || aVar == null) {
            return;
        }
        double d = aVar.b;
        double d2 = aVar.c;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = d - d2;
        double d4 = aVar.f6564a;
        Double.isNaN(d4);
        if (!(d3 / d4 > 0.9d)) {
            return;
        }
        try {
            ErrorReportParams.a aVar2 = new ErrorReportParams.a();
            aVar2.q(100487);
            aVar2.o(90002);
            aVar2.p("after anr find low runtime memory");
            HashMap hashMap = new HashMap();
            hashMap.put("runtime_memory_info", aVar.toString());
            aVar2.B(hashMap);
            ITracker.PMMReport().errorReport(aVar2.F());
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Crash.Plugin.Callback", "checkRuntimeMemoryInfoForAnr error!", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3342);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("papm_enable_rectify_anr_foreground_6093", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void N(final boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, Q, false, 3341).f1422a || z == z2) {
            return;
        }
        PapmThreadPool.b().h().post("Papm#AnrForegroundRectifyReportTask", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.f.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6637a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f6637a, false, 20229).f1422a) {
                    return;
                }
                try {
                    ErrorReportParams.a aVar = new ErrorReportParams.a();
                    aVar.q(100487);
                    if (z) {
                        aVar.o(93002);
                        aVar.p("rectify anr to background");
                    } else {
                        aVar.o(93001);
                        aVar.p("rectify anr to foreground");
                    }
                    ITracker.PMMReport().errorReport(aVar.F());
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Crash.Plugin.Callback", "report anr foreground rectify error!", e);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void O(Context context, Intent intent) {
        if (!com.android.efix.d.c(new Object[]{context, intent}, this, Q, false, 3310).f1422a && Build.VERSION.SDK_INT >= 26) {
            try {
                com.xunmeng.pinduoduo.sa.aop.c.b(context, intent, "com.xunmeng.pinduoduo.apm.init.e_12#startFGServiceForBackgroundCrashReport");
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.j("Papm.Crash.Plugin.Callback", com.pushsdk.a.d, th);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void P(final Service service) {
        long j;
        if (com.android.efix.d.c(new Object[]{service}, this, Q, false, 3312).f1422a) {
            return;
        }
        PddHandler d = PapmThreadPool.b().d();
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.f.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6636a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f6636a, false, 20228).f1422a) {
                    return;
                }
                f.this.S(service);
                f.this.T(service);
            }
        };
        if (Build.VERSION.SDK_INT <= 27) {
            j = 3000;
        } else {
            j = 5000;
        }
        d.postDelayed("CrashReportIntentService#startForeground", runnable, j);
    }

    public void S(Service service) {
        if (com.android.efix.d.c(new Object[]{service}, this, Q, false, 3314).f1422a || service == null) {
            return;
        }
        PendingIntent a2 = com.xunmeng.pinduoduo.aop_defensor.m.a(service, 0, new Intent(service, EmptyActivity.class), 0);
        W(service, com.pushsdk.a.d);
        try {
            service.startForeground(19901020, new NotificationCompat.Builder(service, com.pushsdk.a.d).setSmallIcon(service.getApplicationInfo().icon).setContentTitle("拼多多").setContentText("应用运行中").setContentIntent(a2).build());
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    public void T(Service service) {
        if (com.android.efix.d.c(new Object[]{service}, this, Q, false, 3317).f1422a || service == null) {
            return;
        }
        try {
            service.stopForeground(true);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public int a(int i) {
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, Q, false, 3237);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i3 = i != 4 ? 50 : 1;
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return i3;
        }
        String l = PddPapmHelper.l("apm.crash_daily_upload_max_count", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return i3;
        }
        try {
            JSONObject jSONObject = new JSONObject(l);
            String valueOf = String.valueOf(i);
            if (i == 4) {
                i2 = 3;
            } else {
                i2 = 100;
            }
            return jSONObject.optInt(valueOf, i2);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", Log.getStackTraceString(th));
            return i3;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public long b(int i) {
        int i2 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, Q, false, 3242);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return 0;
        }
        String l = PddPapmHelper.l("apm.crash_upload_min_interval", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 0;
        }
        try {
            i2 = new JSONObject(l).getInt(String.valueOf(i));
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", Log.getStackTraceString(th));
        }
        return i2;
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public long c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3257);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return 60L;
        }
        String l = PddPapmHelper.l("apm.common_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 60L;
        }
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(l).optLong("cloudStartMinReportInterval");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 60L;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public long d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3264);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        String l = PddPapmHelper.l("apm.common_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 30L;
        }
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(l).optLong("hotStartMinReportInterval");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 30L;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean e(ExceptionBean exceptionBean) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{exceptionBean}, this, Q, false, 3355);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apm.b.f.e(this, exceptionBean);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3260);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return false;
        }
        return PddPapmHelper.j("ab_enable_first_launch_process_tracker_5550", true);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3266);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !com.xunmeng.pinduoduo.apm.common.c.h().K();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3272);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return false;
        }
        return PddPapmHelper.j("ab_clear_crash_and_anr_time_5700", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean i(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 3285);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K() || TextUtils.isEmpty(str)) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("file descriptor >= FD_SETSIZE");
        jSONArray.put("Could not read input channel file descriptors from parcel");
        String l = PddPapmHelper.l("apm.allow_get_fd_list_exception_info_whitelist", jSONArray.toString());
        if (TextUtils.isEmpty(l)) {
            return false;
        }
        try {
            JSONArray jSONArray2 = new JSONArray(l);
            for (int i = 0; i < jSONArray2.length(); i++) {
                String optString = jSONArray2.optString(i);
                if (!TextUtils.isEmpty(optString) && str.contains(optString)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Crash.Plugin.Callback", com.pushsdk.a.d, th);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3289);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return false;
        }
        return PddPapmHelper.j("ab_allow_report_fd_list_5810", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3291);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.S(PddPapmHelper.k("apm_exp_allow_report_filtered_maps", com.pushsdk.a.d), "true");
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3303);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K() || TextUtils.isEmpty(com.xunmeng.pinduoduo.apm.common.c.h().o().k())) {
            return false;
        }
        return PddPapmHelper.h("ab_native_crash_upload_tombstone_6091", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3346);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("papm_enable_check_undelivered_broadcast_8050", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3347);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("papm_enable_report_gc_info_for_anr_8090", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3326);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.S(PddPapmHelper.k("apm_exp_allow_buddy_report_663", com.pushsdk.a.d), "true");
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3270);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return false;
        }
        return PddPapmHelper.I("ab_papm_get_last_crash_info_v2_8200");
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3334);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_papm_enable_anr_data_append_tombstone_7080", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3332);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return PddPapmHelper.h("ab_papm_enable_dump_all_jvm_thread_stacks_6980", true);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public com.xunmeng.pinduoduo.apm.b.g t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3352);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.apm.b.g) c.b;
        }
        return new g();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void u(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, Q, false, 3357).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.b.f.u(this, str, z);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void v(int i, LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), linkedHashMap, linkedHashMap2}, this, Q, false, 3293).f1422a) {
            return;
        }
        ITracker.PMMReport().customReport(new c.a().q(i).l(linkedHashMap).n(linkedHashMap2).v());
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public String w() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3274);
        if (c.f1422a) {
            return (String) c.b;
        }
        Queue<com.xunmeng.pinduoduo.apm.caton.k> B = com.xunmeng.pinduoduo.apm.caton.b.u().B();
        if (B == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        synchronized (B) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault());
            while (!B.isEmpty()) {
                com.xunmeng.pinduoduo.apm.caton.k poll = B.poll();
                long f = poll.f() - poll.e();
                sb.append(simpleDateFormat.format(new Date(poll.e())));
                sb.append("-");
                sb.append(simpleDateFormat.format(new Date(poll.f())));
                sb.append("\t");
                if (f >= 0) {
                    str = String.valueOf(f);
                } else {
                    str = " ";
                }
                sb.append(str);
                sb.append("\t");
                sb.append(poll.d());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public String x() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3279);
        if (c.f1422a) {
            return (String) c.b;
        }
        Queue<com.xunmeng.pinduoduo.apm.caton.k> C = com.xunmeng.pinduoduo.apm.caton.b.u().C();
        if (C == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        synchronized (C) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
            while (!C.isEmpty()) {
                com.xunmeng.pinduoduo.apm.caton.k poll = C.poll();
                long f = (poll.f() - poll.e()) / 1000;
                sb.append(simpleDateFormat.format(new Date(poll.e())));
                sb.append("-");
                sb.append(simpleDateFormat.format(new Date(poll.f())));
                sb.append("\t");
                if (f >= 0) {
                    str = String.valueOf(f);
                } else {
                    str = " ";
                }
                sb.append(str);
                sb.append("\t");
                sb.append(poll.d());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public String y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3282);
        if (c.f1422a) {
            return (String) c.b;
        }
        if ((!AbTest.isTrue("ab_apm_enable_method_trace", false) && !com.aimi.android.common.build.a.f883a) || !com.xunmeng.pinduoduo.apm.common.c.h().u() || !Router.hasRoute("route_global_service_apm_method_trace")) {
            return com.pushsdk.a.d;
        }
        return ((IMethodTraceGlobalService) Router.build("route_global_service_apm_method_trace").getGlobalService(IMethodTraceGlobalService.class)).getRecentlyTraceData();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public String z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 3283);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return com.pushsdk.a.d;
        }
        try {
            Map<String, Long> d = com.xunmeng.pinduoduo.q.a.a.a().d();
            if (d == null) {
                return com.pushsdk.a.d;
            }
            long j = 0;
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Long> entry : d.entrySet()) {
                long longValue = entry.getValue().longValue() - j;
                j = entry.getValue().longValue();
                sb.append(entry.getKey());
                sb.append(" : ");
                sb.append(longValue);
                sb.append("ms\n");
            }
            return sb.toString();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "launchTimeCostLog error.", th);
            return com.pushsdk.a.d;
        }
    }

    private void V() {
        if (com.android.efix.d.c(new Object[0], this, Q, false, 3253).f1422a) {
            return;
        }
        Map<String, String> c = com.xunmeng.pinduoduo.apm.common.protocol.a.a().c();
        try {
            String a2 = com.xunmeng.pinduoduo.app_storage_base.d.a(com.xunmeng.pinduoduo.apm.common.c.h().n(), com.xunmeng.pinduoduo.apm.common.c.h().p());
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "storagePermissionStatus is: " + a2);
            if (!TextUtils.isEmpty(a2)) {
                c.put("storagePermissionStatus", a2);
            }
        } catch (Throwable unused) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "initCommonKVData InternalStoragePerChecker.getStoragePermissionStatus error.");
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public Map<String, String> A(int i) {
        String str;
        String str2;
        List<com.xunmeng.pinduoduo.apm.c.b> n;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, Q, false, 3295);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        String str3 = null;
        String str4 = null;
        List<SpAnrData> list = null;
        if (i == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "android_id", com.xunmeng.pinduoduo.apm.common.utils.c.i(com.xunmeng.pinduoduo.apm.common.c.h().n()));
            try {
                str3 = com.xunmeng.pinduoduo.apollo.a.l().I().g("CRASH");
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "customData get error.", th);
            }
            if (!TextUtils.isEmpty(str3)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "vids", str3);
            }
        } else if (i == 3) {
            try {
                str4 = com.xunmeng.pinduoduo.apollo.a.l().I().g("ERROR");
            } catch (Throwable th2) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "customData get error.", th2);
            }
            if (!TextUtils.isEmpty(str4)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "vids", str4);
            }
        } else if (i == 2) {
            try {
                str = com.xunmeng.pinduoduo.apollo.a.l().I().g("ANR");
            } catch (Throwable th3) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "customData get error.", th3);
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "vids", str);
            }
            try {
                list = b.a.f22698a.d();
                str2 = "sp data is empty.";
            } catch (Throwable th4) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "spData get error.", th4);
                str2 = "get sp data error: " + com.xunmeng.pinduoduo.aop_defensor.l.r(th4);
            }
            if (list != null && !list.isEmpty()) {
                try {
                    str2 = com.xunmeng.pinduoduo.apm.common.utils.g.f(list);
                } catch (Throwable th5) {
                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "spData 2 json error.", th5);
                    str2 = "get sp data error: " + com.xunmeng.pinduoduo.aop_defensor.l.r(th5);
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "spDataList size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(list) + "spDataJson is: " + str2);
            } else {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "spData get null or empty.");
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "spData", str2);
            try {
                List<com.xunmeng.pinduoduo.popup.container.b> M = com.xunmeng.pinduoduo.popup.j.M();
                StringBuilder sb = new StringBuilder();
                for (com.xunmeng.pinduoduo.popup.container.b bVar : M) {
                    sb.append(bVar.a());
                    sb.append("\n");
                }
                hashMap.put("pop_layers", sb.toString());
            } catch (Throwable th6) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "popup layers get error.", th6);
            }
            try {
                hashMap.put("binder_record", com.xunmeng.pinduoduo.apm.a.a.a().d());
            } catch (Throwable th7) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "get binder record error.", th7);
            }
            try {
                if (PddPapmHelper.h("papm_enable_anr_report_gc_info_6091", false)) {
                    String e = com.xunmeng.pinduoduo.apm.d.c.a().e();
                    if (!TextUtils.isEmpty(e)) {
                        hashMap.put("gc_trace_history", e);
                    }
                }
                if (AbTest.isTrue("ab_cpu_monitor_init_enable", true) && (n = com.xunmeng.pinduoduo.apm.c.a.i().n(3)) != null && !n.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    for (com.xunmeng.pinduoduo.apm.c.b bVar2 : n) {
                        sb2.append(bVar2.toString());
                        sb2.append("\n");
                    }
                    if (!TextUtils.isEmpty(sb2.toString())) {
                        hashMap.put("system_cpu_usage", sb2.toString());
                    }
                }
            } catch (Throwable th8) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "get GcTrace record error.", th8);
            }
        }
        return hashMap;
    }

    public void R(final Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, Q, false, 20258).f1422a) {
            return;
        }
        try {
            XUnwind.init(new XUnwind.a() { // from class: com.xunmeng.pinduoduo.apm.init.f.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6632a;

                @Override // com.xunmeng.pinduoduo.apm.xunwind.XUnwind.a
                public void d(String str) throws Throwable {
                    if (com.android.efix.d.c(new Object[]{str}, this, f6632a, false, 20225).f1422a) {
                        return;
                    }
                    com.aimi.android.common.util.k.n(context, str);
                }
            });
            UnwindUtils.init(new UnwindUtils.Callback() { // from class: com.xunmeng.pinduoduo.apm.init.f.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6633a;

                @Override // com.xunmeng.pinduoduo.apm.common.UnwindUtils.Callback
                public String getLocalThread(int i, String str) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f6633a, false, 20223);
                    if (c.f1422a) {
                        return (String) c.b;
                    }
                    return XUnwind.getLocalThread(i, str);
                }
            });
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "initUnwindUtils success");
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "initUnwindUtils failed:" + th);
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void s() {
        if (com.android.efix.d.c(new Object[0], this, Q, false, 3247).f1422a) {
            return;
        }
        PddPapmHelper.b();
        com.xunmeng.pinduoduo.apm.init.b.a.e();
        p.a().b();
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return;
        }
        PddPapmHelper.q();
        PddPapmHelper.o();
        PddPapmHelper.r();
        PddPapmHelper.s();
        PddPapmHelper.t();
        PddPapmHelper.w();
        PddPapmHelper.x();
        try {
            com.xunmeng.pinduoduo.apm.b.a d = com.xunmeng.pinduoduo.web_util.c.d(com.xunmeng.pinduoduo.apm.common.c.h().n());
            com.xunmeng.pinduoduo.apm.b.c c = com.xunmeng.pinduoduo.web_util.c.c(com.xunmeng.pinduoduo.apm.common.c.h().n());
            if (d != null) {
                com.xunmeng.pinduoduo.apm.crash.core.a.l().H(d);
            }
            if (c != null) {
                com.xunmeng.pinduoduo.apm.crash.core.a.l().J(c);
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", com.pushsdk.a.d, th);
        }
        if (com.aimi.android.common.build.b.k() && PddPapmHelper.a()) {
            return;
        }
        U();
        V();
        String p = com.xunmeng.pinduoduo.apm.common.c.h().p();
        if (!TextUtils.isEmpty(p) && p.endsWith("sandboxed_process0")) {
            return;
        }
        com.xunmeng.pinduoduo.apm.caton.b.u().z(new e());
        com.xunmeng.pinduoduo.apm.crash.core.a.l().J(j.a().b());
        com.xunmeng.pinduoduo.apm.init.b.a.b().c();
        try {
            com.xunmeng.pinduoduo.apm.caton.a.a f = com.xunmeng.pinduoduo.web_util.c.f(com.xunmeng.pinduoduo.apm.common.c.h().n());
            if (f != null) {
                com.xunmeng.pinduoduo.apm.caton.b.u().x(f);
            }
        } catch (Throwable th2) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Plugin.Callback", "web app registerCatonCallback exception", th2);
        }
        ThreadPool.getInstance().delayTask(ThreadBiz.Papm, "Papm#startMethodTraceService", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.f.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6629a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f6629a, false, 20220).f1422a) {
                    return;
                }
                if ((AbTest.isTrue("ab_apm_enable_method_trace", false) || com.aimi.android.common.build.a.f883a) && com.xunmeng.pinduoduo.apm.common.c.h().u() && Router.hasRoute("route_global_service_apm_method_trace")) {
                    ((IMethodTraceGlobalService) Router.build("route_global_service_apm_method_trace").getGlobalService(IMethodTraceGlobalService.class)).onStart();
                }
            }
        }, 3000L);
        PddPapmHelper.J("ab_papm_get_last_crash_info_v2_8200", false);
        ThreadPool.getInstance().delayTask(ThreadBiz.Papm, "Papm#initUnwind", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.f.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6630a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f6630a, false, 20221).f1422a || !com.xunmeng.pinduoduo.apm.e.d.x().C()) {
                    return;
                }
                final Context context = NewBaseApplication.getContext();
                if (com.aimi.android.common.util.k.r(context, "xunwind")) {
                    f.this.R(context);
                } else {
                    com.xunmeng.pinduoduo.dynamic_so.d.h(new ArrayList(Collections.singleton("xunwind")), new d.a() { // from class: com.xunmeng.pinduoduo.apm.init.f.2.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f6631a;

                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onFailed(String str, String str2) {
                            if (com.android.efix.d.c(new Object[]{str, str2}, this, f6631a, false, 20227).f1422a) {
                                return;
                            }
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "initUnwindUtils failed:" + str2);
                        }

                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onLocalSoCheckEnd(boolean z, List list) {
                            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list}, this, f6631a, false, 20234).f1422a) {
                                return;
                            }
                            v.a(this, z, list);
                        }

                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onReady(String str) {
                            if (com.android.efix.d.c(new Object[]{str}, this, f6631a, false, 20222).f1422a) {
                                return;
                            }
                            f.this.R(context);
                        }
                    });
                }
            }
        }, 3000L);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public void B(LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2) {
    }

    @Override // com.xunmeng.pinduoduo.apm.b.e
    public com.xunmeng.pinduoduo.apm.common.b.f F() {
        return com.xunmeng.pinduoduo.apm.e.g.f;
    }
}
