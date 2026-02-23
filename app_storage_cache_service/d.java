package com.xunmeng.pinduoduo.app_storage_cache_service;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.Context;
import android.util.Pair;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.chat.api.service.IChatService;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.router.Router;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static void j(int i) {
        if (i < 1) {
            return;
        }
        PLog.appenderDelOldFilesImpl(i);
        long logFileTotalSize = PLog.logFileTotalSize();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072hM\u0005\u0007%f", "0", Float.valueOf(((((float) logFileTotalSize) * 1.0f) / 1024.0f) / 1024.0f));
        if (logFileTotalSize >= l()) {
            j(i - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(final Context context, final b bVar, long[] jArr) {
        final long c = l.c(jArr, 0) + l.c(jArr, 1);
        a.b().a(new com.xunmeng.pinduoduo.arch.foundation.a.a(context, c, bVar) { // from class: com.xunmeng.pinduoduo.app_storage_cache_service.g
            private final Context b;
            private final long c;
            private final b d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                d.o(this.b, this.c, this.d, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = context;
                this.c = c;
                this.d = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(long j, b bVar, long[] jArr) {
        String str;
        long c = l.c(jArr, 0) + l.c(jArr, 1);
        long j2 = j - c;
        if (j2 >= 0) {
            str = b(j2, 1024);
        } else {
            str = "0B";
        }
        Logger.logI("Pdd.StorageCacheUtil", "cleanCache.result:" + str, "0");
        bVar.a(str);
        h(j, c, str);
    }

    public static String b(long j, int i) {
        int i2 = i * i;
        int i3 = i2 * i;
        if (j / i3 > 0) {
            DecimalFormat decimalFormat = new DecimalFormat("#.##");
            return com.pushsdk.a.d + decimalFormat.format(((float) j) / i3) + "GB";
        } else if (j / i2 > 0) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#.##");
            return com.pushsdk.a.d + decimalFormat2.format(((float) j) / i2) + "MB";
        } else {
            long j2 = j / i;
            if (j2 > 0) {
                return com.pushsdk.a.d + j2 + "KB";
            }
            return com.pushsdk.a.d + j + "B";
        }
    }

    public static void c(com.xunmeng.pinduoduo.arch.foundation.a.a<Object> aVar) {
        final CountDownLatch countDownLatch = new CountDownLatch(2);
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.app_storage_clean_components_expect_size_5970", "100"));
        if (a2 <= 0) {
            a2 = 100;
        }
        k.a().S(a2 * 1024 * 1024, new com.xunmeng.pinduoduo.arch.vita.a() { // from class: com.xunmeng.pinduoduo.app_storage_cache_service.d.1
            @Override // com.xunmeng.pinduoduo.arch.vita.a
            public void c(Pair<Long, Long> pair) {
                if (pair != null && pair.first != null && pair.second != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072hp\u0005\u0007%s\u0005\u0007%s", "0", d.b(p.c((Long) pair.first), 1024), d.b(p.c((Long) pair.second), 1024));
                }
                countDownLatch.countDown();
            }
        });
        com.android.uno_api.e.a().b().cleanWebViewCache(new com.android.uno_api.a(countDownLatch) { // from class: com.xunmeng.pinduoduo.app_storage_cache_service.f
            private final CountDownLatch b;

            @Override // com.android.uno_api.a
            public void a(boolean z) {
                this.b.countDown();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = countDownLatch;
            }
        });
        com.xunmeng.pinduoduo.glide.b.a().c(false);
        ((IChatService) Router.build("route_app_chat_service").getModuleService(IChatService.class)).clearChatCache();
        i();
        StorageApi.r();
        try {
            countDownLatch.await();
        } catch (Throwable th) {
            Logger.e("Pdd.StorageCacheUtil", th);
        }
        aVar.a(null);
    }

    private static void h(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "clean_cache_result", str);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "clean_cache_before", Float.valueOf((((float) j) * 1.0f) / 1024.0f));
        l.I(hashMap2, "clean_cache_after", Float.valueOf((((float) j2) * 1.0f) / 1024.0f));
        ITracker.PMMReport().customReport(new c.a().q(20063L).p(hashMap2).n(hashMap).v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Context context, final long j, final b bVar, Object obj) {
        com.xunmeng.pinduoduo.app_storage_base.c.a(context, new com.xunmeng.pinduoduo.app_storage_base.a(j, bVar) { // from class: com.xunmeng.pinduoduo.app_storage_cache_service.h

            /* renamed from: a  reason: collision with root package name */
            private final long f7907a;
            private final b c;

            @Override // com.xunmeng.pinduoduo.app_storage_base.a
            public void b(long[] jArr) {
                d.p(this.f7907a, this.c, jArr);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7907a = j;
                this.c = bVar;
            }
        });
    }

    public static void a(final b bVar) {
        final Application application = PddActivityThread.getApplication();
        com.xunmeng.pinduoduo.app_storage_base.c.a(application, new com.xunmeng.pinduoduo.app_storage_base.a(application, bVar) { // from class: com.xunmeng.pinduoduo.app_storage_cache_service.e

            /* renamed from: a  reason: collision with root package name */
            private final Context f7906a;
            private final b c;

            @Override // com.xunmeng.pinduoduo.app_storage_base.a
            public void b(long[] jArr) {
                d.n(this.f7906a, this.c, jArr);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7906a = application;
                this.c = bVar;
            }
        });
    }

    private static void i() {
        j(k());
    }

    private static int k() {
        String configuration = Configuration.getInstance().getConfiguration("device_info.clean_cache_xlog_keep_day", GalerieService.APPID_C);
        Logger.logI("Pdd.StorageCacheUtil", "getLogKeepDay.clean_cache_xlog_keep_day:" + configuration, "0");
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(configuration);
        if (a2 < 1) {
            return 3;
        }
        return a2;
    }

    private static long l() {
        String configuration = Configuration.getInstance().getConfiguration("device_info.clean_cache_xlog_threshold", "200");
        Logger.logI("Pdd.StorageCacheUtil", "getLogSizeThreshold.clean_cache_xlog_threshold:" + configuration, "0");
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(configuration);
        if (b <= 0) {
            b = 200;
        }
        return b * 1024 * 1024;
    }
}
