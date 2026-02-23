package com.xunmeng.pinduoduo.process_stats;

import android.app.PddActivityThread;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.basiccomponent.memorymonitor.model.MemMonitorInfo;
import com.xunmeng.basiccomponent.memorymonitor.model.PageInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.live_base_interface.ILiveModuleService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import meco.logger.MecoShell;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static ILiveModuleService e;
    private static boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int c(TaskRecord taskRecord, TaskRecord taskRecord2) {
        return (taskRecord2.count > taskRecord.count ? 1 : (taskRecord2.count == taskRecord.count ? 0 : -1));
    }

    private static String h() {
        if (e == null) {
            e = (ILiveModuleService) Router.build("ILiveModuleService").getModuleService(ILiveModuleService.class);
        }
        String str = "false";
        try {
            str = String.valueOf(e.isHaveLive());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bf\u0005\u0007%s", "0", str);
            return str;
        } catch (Exception e2) {
            Logger.e("PowerIpc.Action", "have error in get live state ", e2);
            return str;
        }
    }

    private static String i() {
        if (e == null) {
            e = (ILiveModuleService) Router.build("ILiveModuleService").getModuleService(ILiveModuleService.class);
        }
        String str = "false";
        try {
            str = String.valueOf(e.isLiveFloatWindowInBackground());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074BH\u0005\u0007%s", "0", str);
            return str;
        } catch (Exception e2) {
            Logger.e("PowerIpc.Action", "have error in get live state ", e2);
            return str;
        }
    }

    private static void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074BW", "0");
        com.xunmeng.pinduoduo.cpu.b.b(PddActivityThread.getApplication().getApplicationContext());
        f = true;
    }

    private static void k() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074BX", "0");
        com.xunmeng.pinduoduo.cpu.b.c();
        f = false;
    }

    private static String l() {
        if (!f) {
            j();
        }
        ArrayList arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        for (Map.Entry<String, com.xunmeng.pinduoduo.cpu.a> entry : com.xunmeng.pinduoduo.cpu.b.d().entrySet()) {
            com.xunmeng.pinduoduo.cpu.a value = entry.getValue();
            if (value.b > 0) {
                for (Map.Entry<String, Long> entry2 : value.d.entrySet()) {
                    if (p.c(entry2.getValue()) > 0) {
                        if (!entry2.getKey().startsWith(value.f13868a)) {
                            arrayList.add(new TaskRecord(value.f13868a + "#" + entry2.getKey(), p.c(entry2.getValue())));
                        } else {
                            arrayList.add(new TaskRecord(entry2.getKey(), p.c(entry2.getValue())));
                        }
                    }
                }
                for (Map.Entry<String, Long> entry3 : value.e.entrySet()) {
                    if (p.c(entry3.getValue()) > 0) {
                        if (!entry3.getKey().startsWith(value.f13868a)) {
                            arrayList.add(new TaskRecord(value.f13868a + "#" + entry3.getKey(), p.c(entry3.getValue())));
                        } else {
                            arrayList.add(new TaskRecord(entry3.getKey(), p.c(entry3.getValue())));
                        }
                    }
                }
                if (value.c > 0) {
                    for (Map.Entry<String, Pair<Long, Integer>> entry4 : value.f.entrySet()) {
                        if (p.b((Integer) entry4.getValue().second) > 0) {
                            arrayList2.add(new TaskRecord(entry4.getKey(), p.c((Long) entry4.getValue().first), p.b((Integer) entry4.getValue().second)));
                        } else {
                            Logger.logI("PowerIpc.Action", "wrong task: cpu time " + entry4.getValue().first + ", count " + entry4.getValue().second, "0");
                        }
                    }
                }
            }
        }
        if (l.u(arrayList) > 10) {
            Collections.sort(arrayList, c.f19577a);
            while (l.u(arrayList) > 10) {
                arrayList.remove(l.u(arrayList) - 1);
            }
        }
        if (!arrayList2.isEmpty()) {
            if (l.u(arrayList2) > 10) {
                Collections.sort(arrayList2, d.f19578a);
                arrayList2 = arrayList2.subList(0, 10);
            }
            arrayList.addAll(arrayList2);
        }
        Logger.logI("PowerIpc.Action", "got task stats: " + l.u(arrayList2) + "/" + l.u(arrayList) + ", " + arrayList, "0");
        return arrayList.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ck", "0");
        com.xunmeng.pinduoduo.apm.leak.a.b();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Cl", "0");
    }

    private static String o() {
        HashSet hashSet = new HashSet();
        try {
            List<MemMonitorInfo> p = com.xunmeng.basiccomponent.memorymonitorwrapper.a.g().p();
            int i = 0;
            int size = p.size();
            Logger.logI("PowerIpc.Action", "dump pages, size " + size, "0");
            for (MemMonitorInfo memMonitorInfo : p) {
                PageInfo pageInfo = memMonitorInfo.getPageInfo();
                if (pageInfo != null) {
                    String pageUrl = pageInfo.getPageUrl();
                    if (!TextUtils.isEmpty(pageUrl)) {
                        String activityName = pageInfo.getActivityName();
                        if (hashSet.add(activityName + "#" + pageUrl)) {
                            StringBuilder sb = new StringBuilder();
                            i++;
                            sb.append(i);
                            sb.append("/");
                            sb.append(size);
                            sb.append(": ");
                            sb.append(pageUrl);
                            Logger.logD("PowerIpc.Action", sb.toString(), "0");
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e("PowerIpc.Action", th);
        }
        return hashSet.toString();
    }

    private static Map<String, String> q() {
        String str;
        String str2;
        if (!com.aimi.android.common.build.b.i()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        try {
            PageStack p = com.xunmeng.pinduoduo.api_router.a.a.a().p();
            String str3 = com.pushsdk.a.d;
            if (p != null) {
                str2 = p.page_url;
                str = p.getPageSn();
            } else {
                str = com.pushsdk.a.d;
                str2 = str;
            }
            if (str2 != null) {
                str3 = str2;
            }
            if (str3.contains("?")) {
                str3 = str3.substring(0, str3.indexOf("?"));
            }
            if (str3.contains("/") && !str3.endsWith("/")) {
                str3 = str3.substring(str3.lastIndexOf("/") + 1);
            }
            hashMap.put("lastPageUrl", str3);
            hashMap.put("lastPageSn", str);
            PageStack r = com.xunmeng.pinduoduo.api_router.a.a.a().r();
            if (r != null) {
                hashMap.put("referPageSn", r.getPageSn());
            }
        } catch (Throwable th) {
            Logger.i("PowerIpc.Action", "currentPageInfo throw throwable.", th);
        }
        return hashMap;
    }

    public static String a(int i) {
        switch (i) {
            case 1:
                return g(Process.myPid());
            case 2:
                return h();
            case 3:
                return l();
            case 4:
                return m();
            case 5:
                return o();
            case 6:
                return r();
            case 7:
                j();
                break;
            case 8:
                k();
                break;
            case 9:
                return p();
            case 10:
                return i();
            case 11:
                return s(Process.myPid());
        }
        return null;
    }

    private static String g(int i) {
        long a2 = com.xunmeng.pinduoduo.power.base.a.a.a(i);
        Logger.logI("PowerIpc.Action", "got proc cpu time " + a2, "0");
        return String.valueOf(a2);
    }

    private static String m() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Cj", "0");
            ThreadPool.getInstance().ioTask(ThreadBiz.CS, "IpcActionHelper#dumpHprof", e.f19579a);
            return "true";
        }
        n();
        return "true";
    }

    private static String p() {
        Map<String, String> q = q();
        if (q == null) {
            return com.pushsdk.a.d;
        }
        return q.toString();
    }

    private static String r() {
        Map<String, Long> pageCpuTimeMap = MecoShell.getInstance().getPageCpuTimeMap();
        Logger.logD("PowerIpc.Action", "meco page " + pageCpuTimeMap, "0");
        if (pageCpuTimeMap == null || pageCpuTimeMap.isEmpty()) {
            return null;
        }
        if (l.M(pageCpuTimeMap) > 20) {
            Logger.logE("PowerIpc.Action", "wrong meco page count " + l.M(pageCpuTimeMap), "0");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Long> entry : pageCpuTimeMap.entrySet()) {
            if (p.c(entry.getValue()) > 0) {
                arrayList.add(new com.xunmeng.pinduoduo.process_stats.a.a(entry.getKey(), p.c(entry.getValue())));
            } else {
                Logger.logI("PowerIpc.Action", "wrong meco page time " + entry.getKey() + "=" + entry.getValue(), "0");
            }
        }
        return arrayList.toString();
    }

    private static String s(int i) {
        try {
            com.xunmeng.pinduoduo.power.base.a e2 = com.xunmeng.pinduoduo.power.base.a.e(NewBaseApplication.getContext());
            if (e2 != null) {
                int m = e2.m();
                int[] iArr = new int[m];
                for (int i2 = 0; i2 < m; i2++) {
                    iArr[i2] = e2.o(i2);
                }
                return JSONFormatUtils.toJson(new com.xunmeng.pinduoduo.process_stats.utils.a(i, iArr).a());
            }
            return com.pushsdk.a.d;
        } catch (Exception e3) {
            Logger.w("PowerIpc.Action", e3);
            return com.pushsdk.a.d;
        }
    }
}
