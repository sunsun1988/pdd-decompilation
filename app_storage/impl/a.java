package com.xunmeng.pinduoduo.app_storage.impl;

import android.app.PddActivityThread;
import android.util.Pair;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pdd_av_foundation.biz_base.baseInterface.IVideoCacheInterface;
import com.xunmeng.pdd_av_foundation.chris.utils.DiskCacheCLear;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album_resource.IAlbumService;
import com.xunmeng.pinduoduo.app_storage_base.StorageOptCaller;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.chat.api.service.IChatService;
import com.xunmeng.pinduoduo.comment_base.service.ICommentService;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.share.ShareCleaner;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static volatile boolean e;
    private static final LinkedBlockingQueue<C0425a> f = new LinkedBlockingQueue<>();
    private static final e g = new f();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Map map, Map map2, long[] jArr) {
        long c = l.c(jArr, 0);
        long c2 = l.c(jArr, 1);
        long c3 = l.c(jArr, 2);
        l.I(map, "appSize", Long.valueOf(c));
        l.I(map, "dataSize", Long.valueOf(c2));
        l.I(map, "cacheSize", Long.valueOf(c3));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072i4\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(c), Long.valueOf(c2), Long.valueOf(c3));
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(20001).q(30046).p("biz notify opt storage").C(map).B(map2).F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_storage.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0425a {
        private com.xunmeng.pinduoduo.app_storage_base.b d;
        private long e;
        private StorageOptCaller f;

        public C0425a(com.xunmeng.pinduoduo.app_storage_base.b bVar, long j, StorageOptCaller storageOptCaller) {
            this.d = bVar;
            this.e = j;
            this.f = storageOptCaller;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.xunmeng.pinduoduo.app_storage_base.b g() {
            return this.d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long h() {
            return this.e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public StorageOptCaller i() {
            return this.f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(com.xunmeng.pinduoduo.app_storage_base.b bVar, long j, StorageOptCaller storageOptCaller, boolean z) {
        long[] t;
        boolean z2;
        if (!z && j <= 0) {
            j = m();
        }
        long j2 = j;
        if (e) {
            if (bVar != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072hy", "0");
                f.offer(new C0425a(bVar, j2, storageOptCaller));
                return;
            }
            return;
        }
        e = true;
        if (com.xunmeng.pinduoduo.app_storage.c.a.G()) {
            t = com.xunmeng.pinduoduo.app_storage_base.e.d();
        } else {
            t = StorageApi.t();
        }
        long[] jArr = t;
        if (l.c(jArr, 1) < j2) {
            z2 = true;
        } else {
            z2 = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072hA\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j2), Long.valueOf(l.c(jArr, 1)));
        if (!z2) {
            l(false, j2, 0L, storageOptCaller.getBiz(), l.c(jArr, 1));
            e = false;
            k(bVar, l.c(jArr, 1));
            return;
        }
        g.a();
        h(bVar, j2, l.c(jArr, 1), storageOptCaller);
    }

    private static void h(com.xunmeng.pinduoduo.app_storage_base.b bVar, long j, long j2, StorageOptCaller storageOptCaller) {
        long[] t;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        k.a().S(com.xunmeng.pinduoduo.app_storage.c.a.w(), new com.xunmeng.pinduoduo.arch.vita.a(countDownLatch) { // from class: com.xunmeng.pinduoduo.app_storage.impl.b

            /* renamed from: a  reason: collision with root package name */
            private final CountDownLatch f7887a;

            @Override // com.xunmeng.pinduoduo.arch.vita.a
            public void c(Pair pair) {
                a.p(this.f7887a, pair);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7887a = countDownLatch;
            }
        });
        i(countDownLatch);
        final CountDownLatch countDownLatch2 = new CountDownLatch(1);
        com.android.uno_api.e.a().b().cleanWebViewCache(new com.android.uno_api.a(countDownLatch2) { // from class: com.xunmeng.pinduoduo.app_storage.impl.c
            private final CountDownLatch b;

            @Override // com.android.uno_api.a
            public void a(boolean z) {
                a.o(this.b, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = countDownLatch2;
            }
        });
        i(countDownLatch2);
        com.xunmeng.pinduoduo.glide.b.a().c(false);
        ((IChatService) Router.build("route_app_chat_service").getModuleService(IChatService.class)).clearChatCache();
        com.xunmeng.pinduoduo.app_storage.a.c();
        ((ICommentService) Router.build("route_module_comment_app").getModuleService(ICommentService.class)).deleteOldCommentCache();
        ((IVideoCacheInterface) Router.build("IVideoCacheInterface").getModuleService(IVideoCacheInterface.class)).removeVideoCache();
        com.xunmeng.pdd_av_foundation.pddplayerkit.d.c.a().f(PddActivityThread.getApplication());
        DiskCacheCLear.clearDiskCache();
        ((IAlbumService) Router.build("album_service").getModuleService(IAlbumService.class)).onCleanAlbumCacheFile();
        ShareCleaner.a();
        com.xunmeng.pinduoduo.app_storage.a.b();
        com.xunmeng.pdd_av_foundation.pddplayerkit.d.c.a().e();
        ((TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class)).deleteSocialCacheFile();
        g.c();
        if (com.xunmeng.pinduoduo.app_storage.c.a.G()) {
            t = com.xunmeng.pinduoduo.app_storage_base.e.d();
        } else {
            t = StorageApi.t();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072i2\u0005\u0007%s", "0", Long.valueOf(l.c(t, 1)));
        long j3 = 0;
        if (j2 > 0 && l.c(t, 1) > 0) {
            j3 = l.c(t, 1) - j2;
        }
        l(true, j, j3, storageOptCaller.getBiz(), l.c(t, 1));
        e = false;
        j();
        k(bVar, l.c(t, 1));
    }

    private static void i(CountDownLatch countDownLatch) {
        try {
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            Logger.e("Pdd.StorageReduceHandler", "latch await exception ", th);
        }
    }

    private static void j() {
        LinkedBlockingQueue<C0425a> linkedBlockingQueue = f;
        if (!linkedBlockingQueue.isEmpty()) {
            final C0425a remove = linkedBlockingQueue.remove();
            ThreadPool.getInstance().ioTask(ThreadBiz.STG, "StorageReduceHandler#notifyNextBizCall", new Runnable() { // from class: com.xunmeng.pinduoduo.app_storage.impl.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.a(C0425a.this.g(), C0425a.this.h(), C0425a.this.i(), true);
                }
            });
        }
    }

    private static void k(com.xunmeng.pinduoduo.app_storage_base.b bVar, long j) {
        if (bVar != null) {
            bVar.a(j);
        }
    }

    private static void l(boolean z, long j, long j2, String str, long j3) {
        String str2;
        if (j2 <= 0) {
            j2 = 0;
        }
        final HashMap hashMap = new HashMap();
        l.I(hashMap, "bizExpectSpaceByte", Long.valueOf(j));
        l.I(hashMap, "optSpaceByte", Long.valueOf(j2));
        if (j3 < 0) {
            j3 = 0;
        }
        l.I(hashMap, "availableSpaceByte", Long.valueOf(j3));
        final HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "caller", str);
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        l.I(hashMap2, "hasOpt", str2);
        l.I(hashMap2, "bizExpectSpaceStr", com.xunmeng.pinduoduo.app_storage_base.e.c(j, 1024));
        l.I(hashMap2, "optSpaceStr", com.xunmeng.pinduoduo.app_storage_base.e.c(j2, 1024));
        Logger.logI("Pdd.StorageReduceHandler", "report.payload:" + hashMap2, "0");
        if (com.xunmeng.pinduoduo.app_storage.c.a.G()) {
            com.xunmeng.pinduoduo.app_storage_base.c.a(PddActivityThread.currentApplication(), new com.xunmeng.pinduoduo.app_storage_base.a(hashMap, hashMap2) { // from class: com.xunmeng.pinduoduo.app_storage.impl.d

                /* renamed from: a  reason: collision with root package name */
                private final Map f7888a;
                private final Map c;

                @Override // com.xunmeng.pinduoduo.app_storage_base.a
                public void b(long[] jArr) {
                    a.n(this.f7888a, this.c, jArr);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7888a = hashMap;
                    this.c = hashMap2;
                }
            });
            return;
        }
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(20001).q(30046).p("biz notify opt storage").C(hashMap).B(hashMap2).F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(CountDownLatch countDownLatch, boolean z) {
        g.b("UnoApiManager");
        countDownLatch.countDown();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072i5", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(CountDownLatch countDownLatch, Pair pair) {
        g.b("VitaManager");
        countDownLatch.countDown();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072iy", "0");
    }

    private static long m() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.biz_lack_storage_threshold", "50"));
        if (a2 <= 0) {
            a2 = 50;
        }
        return a2 * 1024 * 1024;
    }
}
