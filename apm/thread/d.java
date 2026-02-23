package com.xunmeng.pinduoduo.apm.thread;

import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.TrackScenerio;
import com.xunmeng.pinduoduo.threadpool.at;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6723a;
    private static Random d = new Random();
    private static boolean e = false;
    private static int f = 10;
    private static int g = 50;
    private static int h = 10;
    private static int i = CommandConfig.VIDEO_DUMP;
    private static int j = 50;
    private static boolean k = false;
    private static int l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f6723a, true, 3319).f1422a) {
            return;
        }
        m();
        if (!k) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], null, f6723a, true, 3327).f1422a || !k) {
            return;
        }
        if (e) {
            e = false;
            n(UUID.randomUUID().toString(), ThreadPool.getInstance().stopTracks(TrackScenerio.Scenerio_Global));
        }
        if (!com.aimi.android.common.build.b.i() ? !(l >= j || d.nextInt(g) != 1) : !(l >= i || d.nextInt(h) != 1)) {
            z = true;
        }
        if (z || com.aimi.android.common.build.a.f883a) {
            ThreadPool.getInstance().beginTrackTasks(TrackScenerio.Scenerio_Global);
            e = true;
        }
    }

    private static void m() {
        if (com.android.efix.d.c(new Object[0], null, f6723a, true, 3323).f1422a) {
            return;
        }
        String configuration = Configuration.getInstance().getConfiguration("apm.thread_task_config", com.pushsdk.a.d);
        Logger.logI("APM.TaskCollector", "config =" + configuration, "0");
        try {
            JSONObject jSONObject = new JSONObject(configuration);
            f = jSONObject.optInt("report_bg_sampling", f);
            g = jSONObject.optInt("track_subprocess_sampling", g);
            h = jSONObject.optInt("track_mainprocess_sampling", h);
            i = jSONObject.optInt("main_process_max_report", i);
            j = jSONObject.optInt("sub_prcoess_max_report", j);
            k = true;
        } catch (Throwable th) {
            Logger.e("APM.TaskCollector", "loadConfig", th);
        }
    }

    private static void o(String str, a aVar) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{str, aVar}, null, f6723a, true, 3336).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        l.I(hashMap, "biz_name", aVar.c.name());
        l.I(hashMap, "thread_type", aVar.d.name());
        l.I(hashMap, "process", com.aimi.android.common.build.b.c);
        l.I(hashMap2, "report_id", str);
        l.I(hashMap2, "task_name", aVar.f6724a);
        if (!TextUtils.isEmpty(aVar.b)) {
            l.I(hashMap2, "task_sub_name", aVar.b);
        }
        String str2 = "1";
        if (aVar.m) {
            obj = "1";
        } else {
            obj = "0";
        }
        l.I(hashMap2, "idle_task", obj);
        l.I(hashMap2, "bgOrFgEnqueue", at.x(aVar.g));
        l.I(hashMap2, "bgOrFgBefore", at.x(aVar.e));
        l.I(hashMap2, "bgOrFgAfter", at.x(aVar.f));
        l.I(hashMap3, "wall_time", Long.valueOf(aVar.i));
        l.I(hashMap3, "cpu_time", Long.valueOf(aVar.h));
        l.I(hashMap3, "up_time", Long.valueOf(aVar.j));
        l.I(hashMap3, "dur_from_launch", Long.valueOf(aVar.k));
        l.I(hashMap3, "wait_time", Long.valueOf(aVar.l));
        l.I(hashMap3, "execute_count", Long.valueOf(aVar.n));
        if (!aVar.o) {
            str2 = "0";
        }
        l.I(hashMap2, "no_log", str2);
        ITracker.PMMReport().customReport(new c.a().q(70025L).l(hashMap).n(hashMap2).o(hashMap3).p(hashMap4).v());
        if (com.aimi.android.common.build.a.f883a) {
            Logger.logD("APM.TaskCollector", "doReport70025 reported, tags: " + hashMap + ", extras: " + hashMap2 + ", longMetrics: " + hashMap3, "0");
        }
    }

    private static void p(String str, String str2, a aVar) {
        String str3;
        int i2;
        if (com.android.efix.d.c(new Object[]{str, str2, aVar}, null, f6723a, true, 3340).f1422a || !aVar.f6724a.contains("#")) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        l.I(hashMap, "biz_name", aVar.c.name());
        l.I(hashMap, "task_name", str);
        l.I(hashMap, "thread_type", String.valueOf(aVar.d));
        l.I(hashMap, "process", com.aimi.android.common.build.b.c);
        l.I(hashMap2, "report_id", str2);
        if (!TextUtils.isEmpty(aVar.b)) {
            l.I(hashMap2, "task_sub_name", aVar.b);
        }
        if (!aVar.m) {
            str3 = "0";
        } else {
            str3 = "1";
        }
        l.I(hashMap2, "idle_task", str3);
        l.I(hashMap3, "wall_time", Long.valueOf(aVar.i));
        l.I(hashMap3, "cpu_time", Long.valueOf(aVar.h));
        l.I(hashMap3, "up_time", Long.valueOf(aVar.j));
        l.I(hashMap3, "dur_from_launch", Long.valueOf(aVar.k));
        l.I(hashMap3, "wait_time", Long.valueOf(aVar.l));
        l.I(hashMap3, "execute_count", Long.valueOf(aVar.n));
        if (aVar.d == ThreadType.MainThread) {
            i2 = 91598;
        } else if (aVar.d != ThreadType.IoThread && aVar.d != ThreadType.ComputeThread && aVar.d != ThreadType.ScheduledThread && aVar.d != ThreadType.SingleThread && aVar.d != ThreadType.NonBlockThread && aVar.d != ThreadType.WorkerHandlerThread) {
            i2 = 91601;
        } else {
            i2 = 91599;
        }
        ITracker.PMMReport().customReport(new c.a().q(i2).l(hashMap).n(hashMap2).o(hashMap3).p(hashMap4).v());
        if (com.aimi.android.common.build.a.f883a) {
            Logger.logD("APM.TaskCollector", "doReportFgTaskForMonitor groupId: " + i2 + ", tags: " + hashMap + ", extras: " + hashMap2 + ", longMetrics: " + hashMap3, "0");
        }
    }

    private static void q(String str, String str2, a aVar) {
        String str3;
        if (com.android.efix.d.c(new Object[]{str, str2, aVar}, null, f6723a, true, 3344).f1422a || !aVar.f6724a.contains("#")) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        l.I(hashMap, "biz_name", aVar.c.name());
        l.I(hashMap, "task_name", str);
        l.I(hashMap, "thread_type", String.valueOf(aVar.d));
        l.I(hashMap, "process", com.aimi.android.common.build.b.c);
        l.I(hashMap2, "report_id", str2);
        if (!TextUtils.isEmpty(aVar.b)) {
            l.I(hashMap2, "task_sub_name", aVar.b);
        }
        if (!aVar.m) {
            str3 = "0";
        } else {
            str3 = "1";
        }
        l.I(hashMap2, "idle_task", str3);
        l.I(hashMap3, "total_wall_time", Long.valueOf(aVar.i));
        l.I(hashMap3, "total_cpu_time", Long.valueOf(aVar.h));
        l.I(hashMap3, "execute_count", Long.valueOf(aVar.n));
        ITracker.PMMReport().customReport(new c.a().q(91600L).l(hashMap).n(hashMap2).o(hashMap3).p(hashMap4).v());
        if (com.aimi.android.common.build.a.f883a) {
            Logger.logD("APM.TaskCollector", "doReportBgTaskForMonitor reported groupid:91600, tags: " + hashMap + ", extras: " + hashMap2 + ", longMetrics: " + hashMap3, "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f6724a;
        String b;
        ThreadBiz c;
        ThreadType d;
        byte e;
        byte f;
        byte g;
        boolean m;
        long h = -1;
        long i = -1;
        long j = -1;
        long k = -1;
        long l = -1;
        short n = 0;
        boolean o = false;

        a(String str, ThreadBiz threadBiz, ThreadType threadType) {
            this.f6724a = str;
            this.c = threadBiz;
            this.d = threadType;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void n(java.lang.String r16, java.util.Queue<com.xunmeng.pinduoduo.threadpool.at> r17) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.thread.d.n(java.lang.String, java.util.Queue):void");
    }
}
