package com.xunmeng.pinduoduo.app_storage.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.service.IChatService;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static volatile c i;
    private volatile boolean k;
    private boolean j = false;
    private final MessageReceiver l = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.app_storage.b.c.1
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            Logger.logI("Pdd.StorageOptManager", "onReceive.msg name:" + message0.name, "0");
            if (TextUtils.equals(message0.name, BotMessageConstants.APP_GO_TO_BACK)) {
                c.this.j = false;
            } else if (TextUtils.equals(message0.name, BotMessageConstants.APP_GO_TO_FRONT)) {
                c.this.j = true;
            }
        }
    };
    private final BroadcastReceiver m = new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.app_storage.b.c_2$2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            ThreadPool.getInstance().ioTask(ThreadBiz.STG, "StorageOptManager#onScreenOff", new Runnable() { // from class: com.xunmeng.pinduoduo.app_storage.b.c_2$2.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    if (!TextUtils.equals(intent.getAction(), "android.intent.action.SCREEN_OFF")) {
                        return;
                    }
                    z = c.this.j;
                    if (z) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072he", "0");
                    } else {
                        c.this.n();
                    }
                }
            });
        }
    };

    private synchronized void o() {
        com.xunmeng.pinduoduo.app_storage_base.c.a(null, new com.xunmeng.pinduoduo.app_storage_base.a(this) { // from class: com.xunmeng.pinduoduo.app_storage.b.d

            /* renamed from: a  reason: collision with root package name */
            private final c f7874a;

            @Override // com.xunmeng.pinduoduo.app_storage_base.a
            public void b(long[] jArr) {
                this.f7874a.g(jArr);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7874a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public /* synthetic */ void g(long[] jArr) {
        final long c = l.c(jArr, 0) + l.c(jArr, 1);
        p(new Runnable(c) { // from class: com.xunmeng.pinduoduo.app_storage.b.e

            /* renamed from: a  reason: collision with root package name */
            private final long f7875a;

            @Override // java.lang.Runnable
            public void run() {
                c.t(this.f7875a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7875a = c;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(long j, long[] jArr) {
        q((j - (l.c(jArr, 0) + l.c(jArr, 1))) / 1024);
    }

    public static c a() {
        if (i == null) {
            synchronized (c.class) {
                if (i == null) {
                    i = new c();
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        boolean z;
        if (this.k) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072hg", "0");
            return;
        }
        this.k = true;
        if (TimeStamp.getRealLocalTimeV2() - com.xunmeng.pinduoduo.app_storage.c.c.a().d("last_opt_storage_time") < com.xunmeng.pinduoduo.app_storage.c.a.u()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072hm", "0");
        } else {
            long[] t = StorageApi.t();
            if (t.length >= 2 && l.c(t, 0) > 0 && l.c(t, 1) > 0 && l.c(t, 1) <= l.c(t, 0) && (((float) l.c(t, 1)) * 1.0f) / ((float) l.c(t, 0)) <= com.xunmeng.pinduoduo.app_storage.c.a.v()) {
                r();
                com.xunmeng.pinduoduo.app_storage.c.c.a().c("last_opt_storage_time", TimeStamp.getRealLocalTimeV2());
                o();
            }
        }
        this.k = false;
    }

    private void p(Runnable runnable) {
        final CountDownLatch countDownLatch = new CountDownLatch(2);
        k.a().S(com.xunmeng.pinduoduo.app_storage.c.a.w(), new com.xunmeng.pinduoduo.arch.vita.a() { // from class: com.xunmeng.pinduoduo.app_storage.b.c.2
            @Override // com.xunmeng.pinduoduo.arch.vita.a
            public void c(Pair<Long, Long> pair) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072hd", "0");
                countDownLatch.countDown();
            }
        });
        com.xunmeng.pinduoduo.glide.b.a().b();
        ((IChatService) Router.build("route_app_chat_service").getModuleService(IChatService.class)).clearCacheWhenNotChat();
        com.xunmeng.pinduoduo.app_storage.a.c();
        StorageApi.r();
        countDownLatch.countDown();
        try {
            countDownLatch.await();
        } catch (Throwable th) {
            Logger.e("Pdd.StorageOptManager", th);
        }
        runnable.run();
    }

    private static void q(long j) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, "storage_handled");
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "clean_size", Long.valueOf(j));
        ITracker.PMMReport().customReport(new c.a().q(91219L).l(hashMap).o(hashMap2).v());
    }

    private static void r() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, "low_storage");
        ITracker.PMMReport().customReport(new c.a().q(91219L).l(hashMap).v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(final long j) {
        com.xunmeng.pinduoduo.app_storage_base.c.a(null, new com.xunmeng.pinduoduo.app_storage_base.a(j) { // from class: com.xunmeng.pinduoduo.app_storage.b.f

            /* renamed from: a  reason: collision with root package name */
            private final long f7876a;

            @Override // com.xunmeng.pinduoduo.app_storage_base.a
            public void b(long[] jArr) {
                c.u(this.f7876a, jArr);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7876a = j;
            }
        });
    }

    private c() {
    }

    public void b(Context context) {
        if (!com.xunmeng.pinduoduo.app_storage.c.a.F()) {
            return;
        }
        MessageCenter.getInstance().register(this.l, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        try {
            context.registerReceiver(this.m, intentFilter);
        } catch (Exception e) {
            Logger.e("Pdd.StorageOptManager", e);
        }
    }
}
