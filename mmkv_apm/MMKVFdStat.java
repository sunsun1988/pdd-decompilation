package com.xunmeng.pinduoduo.mmkv_apm;

import android.text.TextUtils;
import com.tencent.mmkv.MMKV;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class MMKVFdStat {
    private static boolean f;
    private static int g;
    private static final a h = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private int d;
        private long e;

        private a() {
            this.d = CommandConfig.VIDEO_DUMP;
            this.e = 60000L;
        }

        void a() {
            String configuration = Configuration.getInstance().getConfiguration("app_apm.mmkv_fd_stat_62900", com.pushsdk.a.d);
            Logger.logI("MMKVFdStat", "config =" + configuration, "0");
            try {
                JSONObject jSONObject = new JSONObject(configuration);
                this.d = jSONObject.getInt("peak_threshold");
                this.e = jSONObject.getInt("loop_interval") * 60 * 1000;
            } catch (Throwable unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000741u", "0");
            }
            if (this.e < 60000) {
                this.e = 60000L;
            }
            if (this.d < 200) {
                this.d = CommandConfig.VIDEO_DUMP;
            }
            Logger.logI("MMKVFdStat", "loadConfig peakThreshold:" + this.d + " loopInterval:" + this.e, "0");
        }
    }

    public static void a() {
        Logger.logI("MMKVFdStat", "stat", "0");
        a aVar = h;
        aVar.a();
        ThreadPool.getInstance().periodTask(ThreadBiz.STG, "MMKVFdStat#loopGetOpenModules", new Runnable() { // from class: com.xunmeng.pinduoduo.mmkv_apm.MMKVFdStat.1
            @Override // java.lang.Runnable
            public void run() {
                if (!MMKVFdStat.f) {
                    MMKVFdStat.i();
                    boolean unused = MMKVFdStat.f = true;
                }
                MMKVFdStat.k();
            }
        }, 5000L, aVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000741G", "0");
        RecordInfo j = j();
        if (j != null) {
            String uuid = UUID.randomUUID().toString();
            HashMap hashMap = new HashMap();
            l.I(hashMap, "reportId", uuid);
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "moduleCount", Long.valueOf(j.count));
            HashMap hashMap3 = new HashMap();
            l.I(hashMap3, "statVersion", j.appVersion + com.pushsdk.a.d);
            l.I(hashMap3, "process", MMKVCompat.c);
            ITracker.PMMReport().customReport(new c.a().q(90614L).o(hashMap2).l(hashMap3).n(hashMap).v());
            if (j.count >= h.d && j.modules != null && l.u(j.modules) != 0) {
                Iterator V = l.V(j.modules);
                while (V.hasNext()) {
                    Module module = (Module) V.next();
                    if (module != null && !TextUtils.isEmpty(module.business) && !TextUtils.isEmpty(module.mmkvId)) {
                        l.I(hashMap3, "module", module.mmkvId);
                        l.I(hashMap3, "business", module.business);
                        ITracker.PMMReport().customReport(new c.a().q(90615L).o(hashMap2).l(hashMap3).n(hashMap).v());
                    }
                }
            }
        }
    }

    private static File l() {
        File file = new File(StorageApi.o(SceneType.APM), "mmkv");
        com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.mmkv_apm.MMKVFdStat#h");
        return new File(file, MMKVCompat.c + "_fd_62900");
    }

    private static RecordInfo j() {
        File l = l();
        if (!l.G(l)) {
            return null;
        }
        byte[] i = com.aimi.android.common.util.g.i(l);
        StorageApi.h(l, "com.xunmeng.pinduoduo.mmkv_apm.MMKVFdStat");
        if (i != null && i.length != 0) {
            String str = new String(i, Charset.forName("UTF-8"));
            if (TextUtils.isEmpty(str)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u0007424", "0");
                return null;
            }
            try {
                return (RecordInfo) JSONFormatUtils.fromJson(str, RecordInfo.class);
            } catch (Exception unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u0007425", "0");
                return null;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u0007423", "0");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k() {
        String[] dump;
        int sizeOfModule = MMKV.sizeOfModule();
        if (sizeOfModule > g) {
            g = sizeOfModule;
            RecordInfo recordInfo = new RecordInfo();
            recordInfo.appVersion = com.aimi.android.common.build.a.g;
            recordInfo.count = sizeOfModule;
            if (sizeOfModule >= h.d && (dump = MMKV.dump()) != null && dump.length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : dump) {
                    com.xunmeng.pinduoduo.mmkv.h g2 = d.c.g(str);
                    if (g2 != null) {
                        String a2 = g2.a();
                        Module module = new Module();
                        module.mmkvId = str;
                        if (TextUtils.isEmpty(a2)) {
                            a2 = "Unknown";
                        }
                        module.business = a2;
                        arrayList.add(module);
                    }
                }
                recordInfo.modules = arrayList;
            }
            File l = l();
            if (l.G(l)) {
                StorageApi.h(l, "com.xunmeng.pinduoduo.mmkv_apm.MMKVFdStat");
            }
            String json = JSONFormatUtils.toJson(recordInfo);
            if (TextUtils.isEmpty(json)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000742c", "0");
                return;
            }
            Logger.logI("MMKVFdStat", "recordOpenModules content is :" + json, "0");
            com.aimi.android.common.util.g.e(l().getAbsolutePath(), json.getBytes(Charset.forName("UTF-8")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class Module {
        String business;
        String mmkvId;

        private Module() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class RecordInfo {
        int appVersion;
        int count;
        List<Module> modules;

        private RecordInfo() {
        }
    }
}
