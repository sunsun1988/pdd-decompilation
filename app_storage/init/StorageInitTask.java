package com.xunmeng.pinduoduo.app_storage.init;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_status.f;
import com.xunmeng.pinduoduo.app_storage.d;
import com.xunmeng.pinduoduo.app_storage.h;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.dynamic_so.IDynamicSoUploadTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class StorageInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072hF", "0");
        com.xunmeng.pinduoduo.app_storage.a.a(context);
        if (com.xunmeng.pinduoduo.app_storage.c.a.E()) {
            if (com.aimi.android.common.build.b.k()) {
                h(context);
                f(context);
            }
        } else if (com.aimi.android.common.build.b.j()) {
            h(context);
            f(context);
        }
        g(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(Context context) {
        ((IDynamicSoUploadTask) Router.build("IDynamicSoUploadTask").getModuleService(IDynamicSoUploadTask.class)).uploadDynamicSoStorage(context);
    }

    private void f(final Context context) {
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "StorageInitTask#uploadSoStorage", new Runnable(context) { // from class: com.xunmeng.pinduoduo.app_storage.init.a

            /* renamed from: a  reason: collision with root package name */
            private final Context f7892a;

            @Override // java.lang.Runnable
            public void run() {
                StorageInitTask.k(this.f7892a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7892a = context;
            }
        });
    }

    private void g(final Context context) {
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "StorageInitTask#listenerStorage", new Runnable(context) { // from class: com.xunmeng.pinduoduo.app_storage.init.b

            /* renamed from: a  reason: collision with root package name */
            private final Context f7893a;

            @Override // java.lang.Runnable
            public void run() {
                StorageInitTask.j(this.f7893a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7893a = context;
            }
        });
    }

    private void h(final Context context) {
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "StorageInitTask#analyzeStorage", new Runnable(context) { // from class: com.xunmeng.pinduoduo.app_storage.init.c

            /* renamed from: a  reason: collision with root package name */
            private final Context f7894a;

            @Override // java.lang.Runnable
            public void run() {
                StorageInitTask.i(this.f7894a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7894a = context;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(Context context) {
        com.xunmeng.pinduoduo.app_storage.b.b.c().e();
        new h(context).g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Context context) {
        d.a().b(context);
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        com.xunmeng.pinduoduo.app_storage.monitor.c.a(context);
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            return;
        }
        if (RomOsUtil.n()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ht", "0");
            com.xunmeng.pinduoduo.app_status.c.b(new f() { // from class: com.xunmeng.pinduoduo.app_storage.init.StorageInitTask.1
                @Override // com.xunmeng.pinduoduo.app_status.f
                public void b(boolean z) {
                    if (z) {
                        StorageInitTask.this.e(context);
                    }
                }
            });
            return;
        }
        e(context);
    }
}
