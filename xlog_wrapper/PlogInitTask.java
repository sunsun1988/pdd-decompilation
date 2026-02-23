package com.xunmeng.pinduoduo.xlog_wrapper;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonSyntaxException;
import com.tencent.mars.xlog.PLog;
import com.tencent.mars.xlog.PLogCachedManager;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.xlog_wrapper.k;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PlogInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    private static boolean g = true;
    private static final k.a h = new k.a();
    private XLogConfig i = null;
    private long j = -1;
    private final AtomicBoolean k = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class XLogConfig {
        long max_log_size = 1073741824;
        int min_keep_days = 3;
        long check_gap = 3600000;

        XLogConfig() {
        }
    }

    private void l() {
        if (this.i == null) {
            String configuration = Configuration.getInstance().getConfiguration("xlog.log_cache_config", com.pushsdk.a.d);
            if (configuration != null && !configuration.isEmpty()) {
                try {
                    this.i = (XLogConfig) com.xunmeng.pinduoduo.basekit.http.gmonitor.a.f8772a.fromJson(configuration, (Class<Object>) XLogConfig.class);
                    return;
                } catch (JsonSyntaxException e) {
                    PLog.logI("PlogInitHelper", "Parse xlog config error:" + e.getMessage(), "0");
                    this.i = new XLogConfig();
                    return;
                }
            }
            this.i = new XLogConfig();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void e() {
        long uptimeMillis;
        if (!AbTest.instance().isFlowControl("ab_xlog_cache_size_limit_60300", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076dP", "0");
        } else if (!this.k.compareAndSet(false, true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076ez", "0");
        } else {
            try {
                l();
                uptimeMillis = SystemClock.uptimeMillis();
            } catch (Exception e) {
                PLog.logI("PlogInitHelper", "check cached xlog file size error:" + Log.getStackTraceString(e), "0");
            }
            if (uptimeMillis - this.j < this.i.check_gap) {
                return;
            }
            this.j = uptimeMillis;
            long logFileTotalSize = PLog.logFileTotalSize();
            if (logFileTotalSize <= this.i.max_log_size) {
                PLog.logI("PlogInitHelper", "checkCachedXLogFileSize:" + logFileTotalSize + "/" + this.i.max_log_size, "0");
            } else {
                File file = new File(PLog.cacheLogPath);
                ArrayList arrayList = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        String name = file2.getName();
                        if (!TextUtils.isEmpty(name) && name.endsWith(".xlog")) {
                            String[] split = name.split("_");
                            if (split.length > 0) {
                                linkedHashSet.add(split[split.length - 1].replace(".xlog", com.pushsdk.a.d));
                            }
                            arrayList.add(new Pair(name, Long.valueOf(file2.length())));
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(linkedHashSet);
                    Collections.sort(arrayList2);
                    Date date = new Date(System.currentTimeMillis());
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    calendar.add(5, -this.i.min_keep_days);
                    long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(new SimpleDateFormat("yyyyMMdd").format(calendar.getTime()), -1L);
                    if (f == -1) {
                        return;
                    }
                    Iterator it = arrayList2.iterator();
                    long j = logFileTotalSize;
                    int i = 0;
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (j < this.i.max_log_size) {
                            break;
                        } else if (!TextUtils.isEmpty(str)) {
                            long f2 = com.xunmeng.pinduoduo.basekit.commonutil.b.f(str, -1L);
                            if (f2 != -1) {
                                if (f2 > f) {
                                    break;
                                }
                                long j2 = 0;
                                int length = listFiles.length;
                                int i2 = 0;
                                while (i2 < length) {
                                    Iterator it2 = it;
                                    File file3 = listFiles[i2];
                                    long j3 = f;
                                    if (file3.getName().contains(str)) {
                                        j2 += file3.length();
                                        i++;
                                        StorageApi.h(file3, getClass().getName() + "#checkLogFileSize");
                                    }
                                    i2++;
                                    it = it2;
                                    f = j3;
                                }
                                j -= j2;
                            }
                        }
                    }
                    Collections.sort(arrayList, new Comparator<Pair<String, Long>>() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.PlogInitTask.2
                        @Override // java.util.Comparator
                        /* renamed from: b */
                        public int compare(Pair<String, Long> pair, Pair<String, Long> pair2) {
                            if (p.c((Long) pair.second) < p.c((Long) pair2.second)) {
                                return 1;
                            }
                            if (p.c((Long) pair.second) > p.c((Long) pair2.second)) {
                                return -1;
                            }
                            return 0;
                        }
                    });
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    StringBuilder sb = new StringBuilder();
                    int i3 = 0;
                    for (int size = arrayList.size(); i3 < size; size = size) {
                        sb.append(((String) ((Pair) arrayList.get(i3)).first) + ", " + ((Pair) arrayList.get(i3)).second + "\n");
                        i3++;
                    }
                    hashMap.put("file_size", sb.toString());
                    hashMap2.put("total_cached_size", Long.valueOf(logFileTotalSize));
                    hashMap2.put("total_files_count", Long.valueOf(listFiles.length));
                    hashMap2.put("max_cached_size", Long.valueOf(this.i.max_log_size));
                    hashMap2.put("delete_count", Long.valueOf(i));
                    hashMap2.put("delete_size", Long.valueOf(logFileTotalSize - j));
                    hashMap2.put("left_size", Long.valueOf(j));
                    ITracker.PMMReport().customReport(new c.a().q(70003L).o(hashMap2).n(hashMap).v());
                    PLog.logI("PlogInitHelper", "checkCachedXLogFileSize:fields:" + hashMap.toString() + " value:" + hashMap2.toString(), "0");
                }
            }
            this.k.compareAndSet(true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Message0 message0) {
        char c;
        String str = message0.name;
        int i = l.i(str);
        if (i != -2008640565) {
            if (i == -844089281 && l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1) {
                g = false;
                if (com.aimi.android.common.build.b.i()) {
                    ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PlogInitTask#checkLogFileSize", new Runnable(this) { // from class: com.xunmeng.pinduoduo.xlog_wrapper.d

                        /* renamed from: a  reason: collision with root package name */
                        private final PlogInitTask f26268a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f26268a.e();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f26268a = this;
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        g = true;
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (com.xunmeng.pinduoduo.e.e.c("ab_flush_log_bf_xlog_init_6380", true)) {
            PLogCachedManager.getInstance().flushToXLog();
        }
        ThreadPool.getInstance().singleTask(ThreadBiz.Network, "PlogInitTask#SetDefaultKeepDays", a.f26265a);
        MessageCenter.getInstance().register(new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.xlog_wrapper.b

            /* renamed from: a  reason: collision with root package name */
            private final PlogInitTask f26266a;

            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                this.f26266a.d(message0);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26266a = this;
            }
        }, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.xlog_wrapper.c

            /* renamed from: a  reason: collision with root package name */
            private final PlogInitTask f26267a;

            @Override // java.lang.Runnable
            public void run() {
                this.f26267a.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26267a = this;
            }
        };
        h.e();
        ThreadPool.getInstance().scheduleTask(ThreadBiz.Network, "PlogInitTask#DelayTask", runnable, 30L, TimeUnit.SECONDS);
        MessageCenter.getInstance().register(h, "XlogUpload.XlogUploadStrategy");
    }

    public static void a(int i) {
        if (com.aimi.android.common.build.b.i()) {
            com.xunmeng.core.a.b.c().a("Xlog", false).g("default_keep_days", i);
            PLog.setDefaultKeepDays(i);
            PLog.logI("PlogInitHelper", "setDefaultKeepDays:" + i, "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076dO", "0");
    }

    public static void b() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_use_thread_local_formatter_5910", true);
        Logger.logI("PlogInitHelper", "Plog use ThreadLocal Formatter:" + isFlowControl + " current:" + PLog.USE_THREAD_LOCAL_FORMATTER, "0");
        if (isFlowControl != PLog.USE_THREAD_LOCAL_FORMATTER) {
            PLog.USE_THREAD_LOCAL_FORMATTER = isFlowControl;
            File o = StorageApi.o(SceneType.XLOG);
            if (o != null) {
                File file = new File(o.getAbsolutePath() + File.separator + "abtest");
                if (isFlowControl && !l.G(file)) {
                    try {
                        StorageApi.a(file, "com.xunmeng.pinduoduo.xlog_wrapper.PlogInitTask");
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                } else if (!isFlowControl && l.G(file)) {
                    StorageApi.h(file, "com.xunmeng.pinduoduo.xlog.XlogUploadMgr");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f() {
        if (com.aimi.android.common.build.b.i()) {
            int f = com.xunmeng.core.a.b.c().a("Xlog", false).f("default_keep_days", 0);
            PLog.setDefaultKeepDays(f);
            PLog.logI("PlogInitHelper", "autoSetDefaultKeepDays:" + f, "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076fa", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        if (com.aimi.android.common.build.b.i() && g) {
            h.f();
            e();
        }
        b();
        AbTest.instance().staticRegisterABChangeListener("ab_use_thread_local_formatter_5910", false, new com.xunmeng.core.ab.api.a() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.PlogInitTask.1
            @Override // com.xunmeng.core.ab.api.a
            public void c() {
                PlogInitTask.b();
            }
        });
    }
}
