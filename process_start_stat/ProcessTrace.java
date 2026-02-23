package com.xunmeng.pinduoduo.process_start_stat;

import android.app.PddActivityThread;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PddSystemProperties;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_runtime.AppRuntime;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.process_start_stat.ProcessTrace;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ProcessTrace {
    static final String TAG = "ProcessTrace";
    private static boolean isServiceStarted;
    private static b mTraceInfo;
    private static a reportTask;
    private static AtomicReference<b> startupTrace = new AtomicReference<>();
    private static AtomicReference<String> firstProvider = new AtomicReference<>();
    private static AtomicBoolean isReporting = new AtomicBoolean(false);
    public static final Set<String> PUSH_COMPONENTS = new HashSet<String>() { // from class: com.xunmeng.pinduoduo.process_start_stat.ProcessTrace.1
        {
            add("com.vivo.push.sdk.service.CommandClientService");
            add("com.aimi.android.common.push.oppo.OppoPushService");
            add("com.aimi.android.common.push.huawei.HwPushReceiver");
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        long f19568a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void b(int i, b bVar, long j) {
            com.xunmeng.pinduoduo.aq.a.b(i, bVar.d, bVar.c, bVar.f19569a, j, bVar.e, bVar.g, bVar.h);
            j.a();
        }

        a(long j) {
            this.f19568a = j;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x0124  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01c3 A[Catch: all -> 0x01e3, TryCatch #0 {all -> 0x01e3, blocks: (B:56:0x017c, B:58:0x01c3, B:59:0x01ca, B:61:0x01d4, B:62:0x01d9), top: B:67:0x017c }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01d4 A[Catch: all -> 0x01e3, TryCatch #0 {all -> 0x01e3, blocks: (B:56:0x017c, B:58:0x01c3, B:59:0x01ca, B:61:0x01d4, B:62:0x01d9), top: B:67:0x017c }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 488
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.process_start_stat.ProcessTrace.a.run():void");
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f19569a;
        int b;
        String c;
        String d;
        boolean e;
        Uri f;
        String g;
        final Map<String, String> h;

        public String i() {
            int i = this.b;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return null;
                        }
                        return "provider";
                    }
                    return "receiver";
                }
                return "service";
            }
            return "activity";
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Trace{comp_name='");
            sb.append(this.f19569a);
            sb.append('\'');
            sb.append(", comp_type=");
            sb.append(this.b);
            sb.append(", action='");
            sb.append(this.c);
            sb.append('\'');
            sb.append(", from='");
            sb.append(this.d);
            sb.append('\'');
            sb.append(", hasIntent='");
            sb.append(this.e);
            sb.append('\'');
            sb.append(", uri='");
            Uri uri = this.f;
            if (uri != null) {
                str = uri.toString();
            } else {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            sb.append("'");
            sb.append('}');
            return sb.toString();
        }

        public b() {
            this.h = new HashMap();
        }

        public b(b bVar) {
            HashMap hashMap = new HashMap();
            this.h = hashMap;
            this.f19569a = bVar.f19569a;
            this.b = bVar.b;
            this.c = bVar.c;
            this.d = bVar.d;
            this.e = bVar.e;
            this.g = bVar.g;
            hashMap.putAll(bVar.h);
            Uri uri = bVar.f;
            if (uri != null) {
                this.f = r.a(uri.toString());
            }
        }

        public int j() {
            return this.b;
        }
    }

    public static void startByProvider(String str, boolean z) {
        startByProvider(str, null, z);
    }

    public static Map<String, Integer> createComponentTypeMap() {
        HashMap hashMap = new HashMap();
        String configuration = Configuration.getInstance().getConfiguration("report.wakeup_component_type", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration) && AbTest.instance().isFlowControl("ab_lifecycle_wakeup_component_type_use_config", false)) {
            try {
                JSONObject jSONObject = new JSONObject(configuration);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, Integer.valueOf(jSONObject.getInt(next)));
                }
            } catch (Exception e) {
                Logger.e(TAG, e);
            }
        } else {
            hashMap.putAll(e.a());
        }
        return hashMap;
    }

    private static void fixBluetoothTraceBugOnMIUIAbove12(b bVar) {
        if (l.R("com.xunmeng.pinduoduo.lifecycle.service.MediaBrowserService", bVar.f19569a) && isAboveMIUI12() && !AppRuntime.d().i()) {
            b bVar2 = new b();
            bVar2.b = 3;
            startupTrace.set(bVar2);
        }
    }

    private static a getReportTask(long j) {
        a aVar = reportTask;
        if (aVar == null) {
            a aVar2 = new a(j);
            reportTask = aVar2;
            return aVar2;
        }
        return aVar;
    }

    public static b getStartupComponent() {
        return startupTrace.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$printStartupDelay$0$ProcessTrace(b bVar) {
        String str;
        try {
            if (bVar.f19569a != null) {
                str = bVar.f19569a;
            } else {
                str = com.pushsdk.a.d;
            }
            long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            long j = PddSystemProperties.getLong("sys.system_server.start_uptime", 0L);
            Logger.logI(TAG, "Process start for " + bVar.i() + " " + str + " screen:" + ScreenUtil.getScreenState() + " net:" + com.aimi.android.common.util.j.l(PddActivityThread.getApplication()) + " device_boot_time:" + new SimpleDateFormat(BotDateUtil.FORMAT_DATE_TIME_SECOND).format(Long.valueOf(currentTimeMillis)) + " system_server_start_time:" + new SimpleDateFormat(BotDateUtil.FORMAT_DATE_TIME_SECOND).format(Long.valueOf(j)) + " security_patch_version:" + DeviceUtil.getSecurePatchVersion() + " os_detail_version:" + com.xunmeng.pinduoduo.aq.a.c(), "0");
        } catch (Throwable th) {
            Logger.e(TAG, th);
        }
    }

    private static void reportProcessStartDelay(final b bVar) {
        long j;
        isReporting.set(true);
        if (com.aimi.android.common.build.b.k()) {
            j = 0;
        } else {
            j = 5000;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.CS).postDelayed(TAG, new Runnable(bVar) { // from class: com.xunmeng.pinduoduo.process_start_stat.b

            /* renamed from: a  reason: collision with root package name */
            private final ProcessTrace.b f19571a;

            @Override // java.lang.Runnable
            public void run() {
                ProcessTrace.lambda$reportProcessStartDelay$1$ProcessTrace(this.f19571a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19571a = bVar;
            }
        }, j);
    }

    public static void startByService(String str, Intent intent, boolean z) {
        if (isServiceStarted) {
            return;
        }
        boolean z2 = true;
        isServiceStarted = true;
        b bVar = startupTrace.get();
        if (bVar != null && !TextUtils.isEmpty(str) && bVar.b == 1) {
            if (PUSH_COMPONENTS.contains(bVar.f19569a) && h.h()) {
                String f = h.f(intent);
                Logger.logI(TAG, "get msgId: " + f, "0");
                bVar.g = f;
            }
            if (!TextUtils.equals(str, bVar.f19569a)) {
                if (!((TextUtils.isEmpty(bVar.f19569a) || !Arrays.asList("com.xunmeng.pinduoduo.lifecycle.service.AccountSync", "com.xunmeng.pinduoduo.lifecycle.service.LifeCycleJobService").contains(bVar.f19569a)) ? false : false)) {
                    Logger.logI(TAG, "Shit happens,service " + str + " onStartCommand called after " + bVar.f19569a + " onCreate", "0");
                    return;
                }
                return;
            }
            if (intent == null) {
                z2 = false;
            }
            bVar.e = z2;
            bVar.c = h.d(intent);
            bVar.d = h.e(intent);
        }
    }

    private static void tryAppendProviderName(b bVar) {
        if (bVar.b == 3) {
            String str = firstProvider.get();
            if (TextUtils.isEmpty(bVar.f19569a) && !TextUtils.isEmpty(str)) {
                bVar.f19569a = str;
            }
        }
    }

    public static String getComponentNameByTraceInfo() {
        return i.a().f19569a;
    }

    public static int getComponentType(b bVar) {
        Integer num = (Integer) l.h(createComponentTypeMap(), bVar.f19569a);
        if (num != null) {
            return p.b(num);
        }
        return -1;
    }

    public static int getComponentTypeByTraceInfo() {
        return i.a().b;
    }

    public static boolean isAboveMIUI12() {
        if (!RomOsUtil.r() && !l.S("blackshark", Build.MANUFACTURER)) {
            return false;
        }
        String a2 = com.xunmeng.pinduoduo.basekit.commonutil.c.a();
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        try {
            a2 = a2.replaceAll("[^.0-9]", com.pushsdk.a.d);
        } catch (Throwable th) {
            Logger.e(TAG, th);
        }
        return VersionUtils.versionCompare("11.999", a2);
    }

    public static boolean isAboveMIUI13() {
        if (!RomOsUtil.r() && !l.S("blackshark", Build.MANUFACTURER)) {
            return false;
        }
        String a2 = com.xunmeng.pinduoduo.basekit.commonutil.c.a();
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        try {
            a2 = a2.replaceAll("[^.0-9]", com.pushsdk.a.d);
        } catch (Throwable th) {
            Logger.e(TAG, th);
        }
        return VersionUtils.versionCompare("12.999", a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$reportProcessStartDelay$1$ProcessTrace(b bVar) {
        long j;
        int a2;
        if (!com.aimi.android.common.build.b.k() && !trackOtherProcess()) {
            return;
        }
        long currentTimeMillis = (System.currentTimeMillis() - com.xunmeng.pinduoduo.aq.a.b.a()) / 1000;
        if (com.aimi.android.common.build.b.k()) {
            if (bVar.b == 3) {
                a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("report.proc_trace_provider_delay", "1000"));
            } else {
                a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("report.proc_trace_delay", "0"));
            }
            j = a2;
            if (PUSH_COMPONENTS.contains(bVar.f19569a) && h.h()) {
                j = com.xunmeng.pinduoduo.basekit.commonutil.b.a(m.j().y("config_delay_when_track_msg_id_5930", "2000"));
                Logger.logI(TAG, "delay when track msgId: " + j, "0");
            }
        } else {
            j = 0;
        }
        a reportTask2 = getReportTask(currentTimeMillis);
        if (j <= 0) {
            reportTask2.run();
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.CS).removeCallbacks(reportTask2);
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.CS).postDelayed(TAG, reportTask2, j);
    }

    public static void onProcessStart() {
        b a2 = i.a();
        startupTrace.set(a2);
        if (com.aimi.android.common.build.b.k()) {
            fixBluetoothTraceBugOnMIUIAbove12(a2);
            tryAppendProviderName(a2);
        }
        com.aimi.android.common.build.b.u(a2.b);
        com.aimi.android.common.build.b.t(a2.f19569a);
        printStartupDelay(a2);
        reportProcessStartDelay(a2);
    }

    private static void printStartupDelay(final b bVar) {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.CS).postDelayed(TAG, new Runnable(bVar) { // from class: com.xunmeng.pinduoduo.process_start_stat.a

            /* renamed from: a  reason: collision with root package name */
            private final ProcessTrace.b f19570a;

            @Override // java.lang.Runnable
            public void run() {
                ProcessTrace.lambda$printStartupDelay$0$ProcessTrace(this.f19570a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19570a = bVar;
            }
        }, 2000L);
    }

    public static void startByProvider(String str, Uri uri, boolean z) {
        String authority;
        Map<String, String> g;
        if (!TextUtils.isEmpty(str) && firstProvider.get() == null) {
            firstProvider.set(str);
            b bVar = startupTrace.get();
            if (bVar != null && bVar.j() == 3) {
                bVar.f19569a = str;
                bVar.f = uri;
                if (com.aimi.android.common.build.a.f883a || AbTest.instance().isFlowControl("ab_process_enable_track_params_5950", false)) {
                    String y = m.j().y("ab_process_track_provider_list_5950", "com.sdk.plus.com.xunmeng.pinduoduo");
                    if (uri == null) {
                        authority = "null";
                    } else {
                        authority = uri.getAuthority();
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074B3\u0005\u0007%s\u0005\u0007%s", "0", y, authority);
                    if (!TextUtils.isEmpty(y) && !TextUtils.isEmpty(authority) && y.contains(authority) && (g = h.g(uri)) != null) {
                        bVar.h.putAll(g);
                    }
                }
                com.aimi.android.common.build.b.t(str);
            }
        }
    }

    private static boolean trackOtherProcess() {
        return AbTest.instance().isFlowControl("ab_trace_other_proc_5470", false);
    }
}
