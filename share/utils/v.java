package com.xunmeng.pinduoduo.share.utils;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v {
    private static final AtomicInteger k = new AtomicInteger(0);
    private static final File l;
    private static final File m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.share.utils.v$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.share.a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20782a;
        final /* synthetic */ com.xunmeng.pinduoduo.share.a.c b;

        AnonymousClass1(String str, com.xunmeng.pinduoduo.share.a.c cVar) {
            this.f20782a = str;
            this.b = cVar;
        }

        @Override // com.xunmeng.pinduoduo.share.a.b
        public void g() {
            this.b.a(new com.xunmeng.pinduoduo.sensitive_api.storage.j(null, 1, null));
        }

        @Override // com.xunmeng.pinduoduo.share.a.b
        public void f() {
            final StorageApi.Params A = StorageApi.Params.p().t(this.f20782a).z(SceneType.SHARE).v(v.d()).u(StorageApi.Params.FileType.IMAGE).x(true).A();
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.ACT;
            final com.xunmeng.pinduoduo.share.a.c cVar = this.b;
            threadPool.ioTask(threadBiz, "ShareStorageManager#saveToAlbum", new Runnable(cVar, A) { // from class: com.xunmeng.pinduoduo.share.utils.z

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.share.a.c f20786a;
                private final StorageApi.Params b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20786a.a(com.xunmeng.pinduoduo.sensitive_api.storage.k.a(this.b));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20786a = cVar;
                    this.b = A;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.share.utils.v$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.share.a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f20783a;
        final /* synthetic */ com.xunmeng.pinduoduo.share.a.c b;

        AnonymousClass2(Bitmap bitmap, com.xunmeng.pinduoduo.share.a.c cVar) {
            this.f20783a = bitmap;
            this.b = cVar;
        }

        @Override // com.xunmeng.pinduoduo.share.a.b
        public void g() {
            this.b.a(null);
        }

        @Override // com.xunmeng.pinduoduo.share.a.b
        public void f() {
            final StorageApi.Params A = StorageApi.Params.p().r(this.f20783a).z(SceneType.SHARE).v(v.d()).u(StorageApi.Params.FileType.IMAGE).A();
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.ACT;
            final com.xunmeng.pinduoduo.share.a.c cVar = this.b;
            threadPool.ioTask(threadBiz, "ShareStorageManager#saveToExternalStorage", new Runnable(A, cVar) { // from class: com.xunmeng.pinduoduo.share.utils.aa

                /* renamed from: a  reason: collision with root package name */
                private final StorageApi.Params f20774a;
                private final com.xunmeng.pinduoduo.share.a.c b;

                @Override // java.lang.Runnable
                public void run() {
                    this.b.a(com.xunmeng.pinduoduo.sensitive_api.storage.k.a(this.f20774a).f20569a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20774a = A;
                    this.b = cVar;
                }
            });
        }
    }

    public static void e(Bitmap bitmap, com.xunmeng.pinduoduo.share.a.c<String> cVar) {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        if (bitmap != null && !bitmap.isRecycled()) {
            File file = new File(a(), d());
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            } catch (Exception e) {
                e = e;
                bufferedOutputStream = null;
            } catch (Throwable th) {
                th = th;
                com.aimi.android.common.util.g.d(bufferedOutputStream2);
                throw th;
            }
            try {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
                    cVar.a(file.getAbsolutePath());
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    com.aimi.android.common.util.g.d(bufferedOutputStream2);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                Logger.e("AppShare.ShareStorageManager", "save to cache failed", e);
                cVar.a(null);
                com.aimi.android.common.util.g.d(bufferedOutputStream);
                return;
            }
            com.aimi.android.common.util.g.d(bufferedOutputStream);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074SP", "0");
        cVar.a(null);
    }

    static {
        File p = StorageApi.p(SceneType.SHARE);
        l = p;
        m = new File(p, "app_share");
    }

    public static File a() {
        File file = m;
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.share.utils.ShareStorageManager#getAppShareCacheRoot");
        }
        return file;
    }

    public static String d() {
        return k.getAndIncrement() + "_" + System.currentTimeMillis() + ".jpg";
    }

    public static void g(Bitmap bitmap, com.xunmeng.pinduoduo.share.a.c<String> cVar) {
        if (bitmap != null && !bitmap.isRecycled()) {
            c(new AnonymousClass2(bitmap, cVar));
        } else {
            cVar.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(boolean z, com.xunmeng.pinduoduo.share.a.b bVar) {
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Td", "0");
            bVar.f();
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Tt", "0");
        bVar.g();
    }

    public static boolean b() {
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("share").d()) == f.a.d) {
            return true;
        }
        return false;
    }

    public static void c(final com.xunmeng.pinduoduo.share.a.b bVar) {
        if (b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074SC", "0");
            bVar.f();
            return;
        }
        final PermissionRequestBuilder callback = PermissionRequestBuilder.build().scene("share").writeStorage().callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(bVar) { // from class: com.xunmeng.pinduoduo.share.utils.w
            private final com.xunmeng.pinduoduo.share.a.b c;

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "ShareStorageManager#requestWriteMediaImagesPermission", new Runnable(z, this.c) { // from class: com.xunmeng.pinduoduo.share.utils.y

                    /* renamed from: a  reason: collision with root package name */
                    private final boolean f20785a;
                    private final com.xunmeng.pinduoduo.share.a.b b;

                    @Override // java.lang.Runnable
                    public void run() {
                        v.j(this.f20785a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20785a = z;
                        this.b = r2;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = bVar;
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        });
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("ShareStorageManager#requestWriteMediaImagesPermission", new Runnable(callback) { // from class: com.xunmeng.pinduoduo.share.utils.x

            /* renamed from: a  reason: collision with root package name */
            private final PermissionRequestBuilder f20784a;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.permission.scene_manager.j.c(this.f20784a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20784a = callback;
            }
        });
    }

    public static void f(String str, com.xunmeng.pinduoduo.share.a.c<com.xunmeng.pinduoduo.sensitive_api.storage.j> cVar) {
        if (TextUtils.isEmpty(str)) {
            cVar.a(new com.xunmeng.pinduoduo.sensitive_api.storage.j(null, 3, null));
        } else {
            c(new AnonymousClass1(str, cVar));
        }
    }
}
