package com.xunmeng.pinduoduo.app_default_home.e;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.e.a;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.home.base.skin.SkinUtil;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f7193a;
    private volatile Bitmap n;
    private String o;
    private Future<?> p;
    private final MessageReceiver q = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.app_default_home.e.b

        /* renamed from: a  reason: collision with root package name */
        private final a f7196a;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            this.f7196a.m(message0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7196a = this;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.e.a$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.au.a {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            a.this.f();
        }

        @Override // com.xunmeng.pinduoduo.au.a
        public void a(boolean z) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "HomeScreenManager#showSnapshot", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.e.h

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass2 f7202a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7202a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7202a = this;
                }
            });
            com.xunmeng.pinduoduo.au.b.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0400a {

        /* renamed from: a  reason: collision with root package name */
        public static a f7195a = new a();
    }

    private String r() {
        if (this.o == null) {
            this.o = StorageApi.o(SceneType.HOME) + File.separator + "home.jpg";
        }
        return this.o;
    }

    private void t(SparseIntArray sparseIntArray, Map<Integer, Integer> map, Activity activity) {
        long j;
        int i;
        HashMap hashMap = new HashMap(2);
        HashMap hashMap2 = new HashMap(2);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000725i", "0");
        long currentTimeMillis = System.currentTimeMillis();
        int displayHeightV2 = ScreenUtil.getDisplayHeightV2(activity);
        Bitmap createBitmap = Bitmap.createBitmap(ScreenUtil.getDisplayWidthV2(activity), displayHeightV2, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        int d = k.a().d();
        if ((activity instanceof BaseActivity) && !u(activity, canvas, d)) {
            canvas.drawColor(SkinUtil.getHomeTopColor());
        }
        canvas.save();
        canvas.clipRect(0, d, canvas.getWidth(), canvas.getHeight());
        canvas.drawColor(-723724);
        canvas.restore();
        List<i> f = k.a().f(sparseIntArray, map, hashMap, displayHeightV2);
        if (f != null) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                j = currentTimeMillis;
                if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(f)) {
                    i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.y(f, i2);
                    Rect snapshotRect = iVar.getSnapshotRect();
                    List<i> list = f;
                    int i5 = snapshotRect.left;
                    int i6 = snapshotRect.top;
                    canvas.translate(i5 - i3, i6 - i4);
                    try {
                        iVar.drawCanvas(canvas);
                        i2++;
                        f = list;
                        i3 = i5;
                        i4 = i6;
                        currentTimeMillis = j;
                    } catch (Exception e) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result", String.valueOf(2));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exception", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        PLog.logE("PddHome.HomeScreenManager", "drawCanvas exception:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                        com.xunmeng.pinduoduo.home.base.util.b.c("home_save_screen", hashMap);
                        return;
                    }
                } else {
                    try {
                        break;
                    } catch (Exception e2) {
                        i = 3;
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exception", com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
                        PLog.logE("PddHome.HomeScreenManager", "saveScreen exception:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
                    }
                }
            }
            if (AbTest.isTrue("ab_home_check_snapshot_6800", false) && m.a(createBitmap, f.f7200a)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000725l", "0");
                com.xunmeng.pinduoduo.app_default_home.util.d.d(6331, "invalid home snapshot", com.pushsdk.a.d);
                return;
            }
            if (this.o == null) {
                this.o = StorageApi.o(SceneType.HOME) + File.separator + "home.jpg";
            }
            File file = new File(this.o);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            hashMap2.put("snapshot_size", Long.valueOf(file.length() / 1024));
            com.xunmeng.pinduoduo.home.base.util.k.a().putLong("snapshot_create_time", System.currentTimeMillis());
            PLog.logI("PddHome.HomeScreenManager", "saveScreen suc:" + file.getAbsolutePath(), "0");
            i = 0;
        } else {
            j = currentTimeMillis;
            i = 1;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "elapsed_time", Long.valueOf(System.currentTimeMillis() - j));
        com.xunmeng.pinduoduo.home.base.util.b.d("home_save_screen", hashMap, hashMap2);
    }

    public Bitmap c() {
        if (this.n == null) {
            this.n = BitmapFactory.decodeFile(r());
        }
        return this.n;
    }

    public void f() {
        if (this.f7193a == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19 && !this.f7193a.isAttachedToWindow()) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000724P", "0");
        ((WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(this.f7193a.getContext(), "window")).removeView(this.f7193a);
        this.f7193a = null;
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("snapshot_dismiss_time");
        MessageCenter.getInstance().unregister(this.q);
    }

    public boolean g() {
        if (this.f7193a != null) {
            return true;
        }
        return false;
    }

    public void h(final SparseIntArray sparseIntArray, final Map<Integer, Integer> map, final Activity activity, com.xunmeng.pinduoduo.home.base.e.b bVar) {
        bVar.a(new com.xunmeng.pinduoduo.home.base.e.c(this, sparseIntArray, map, activity) { // from class: com.xunmeng.pinduoduo.app_default_home.e.e

            /* renamed from: a  reason: collision with root package name */
            private final a f7199a;
            private final SparseIntArray c;
            private final Map d;
            private final Activity e;

            @Override // com.xunmeng.pinduoduo.home.base.e.c
            public void b() {
                this.f7199a.j(this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7199a = this;
                this.c = sparseIntArray;
                this.d = map;
                this.e = activity;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(final SparseIntArray sparseIntArray, final Map map, final Activity activity) {
        Future<?> future = this.p;
        if (future != null) {
            future.cancel(false);
        }
        this.p = ThreadPool.getInstance().delayTask(ThreadBiz.Home, "HomeScreenManager#startSaveScreenTask", new Runnable(this, sparseIntArray, map, activity) { // from class: com.xunmeng.pinduoduo.app_default_home.e.g

            /* renamed from: a  reason: collision with root package name */
            private final a f7201a;
            private final SparseIntArray b;
            private final Map c;
            private final Activity d;

            @Override // java.lang.Runnable
            public void run() {
                this.f7201a.k(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7201a = this;
                this.b = sparseIntArray;
                this.c = map;
                this.d = activity;
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        if (this.o == null) {
            this.o = StorageApi.o(SceneType.HOME) + File.separator + "home.jpg";
        }
        StorageApi.h(new File(this.o), "com.xunmeng.pinduoduo.app_default_home.snapshot.HomeScreenManager");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(Message0 message0) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(BotMessageConstants.APP_GO_TO_BACK, message0.name)) {
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean i(Integer num) {
        if (p.b(num) != -1 && p.b(num) != -723724 && p.b(num) != -2039584) {
            return true;
        }
        return false;
    }

    private void s() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeScreenManager#deleteSnapshotRunnable", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.e.d

            /* renamed from: a  reason: collision with root package name */
            private final a f7198a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7198a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7198a = this;
            }
        });
    }

    private boolean u(Context context, Canvas canvas, int i) {
        String homeTopSkinUrl = SkinUtil.getHomeTopSkinUrl();
        if (TextUtils.isEmpty(homeTopSkinUrl)) {
            return false;
        }
        try {
            Object fetch = GlideUtils.with(context).load(homeTopSkinUrl).asBitmap().fetch(Integer.MIN_VALUE, Integer.MIN_VALUE);
            if (fetch instanceof Bitmap) {
                Bitmap bitmap = (Bitmap) fetch;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width > 0 && height > 0) {
                    float displayWidthV2 = (ScreenUtil.getDisplayWidthV2(context) * 1.0f) / width;
                    Paint paint = new Paint(1);
                    paint.setFilterBitmap(true);
                    paint.setDither(true);
                    canvas.drawBitmap(bitmap, new Rect(0, height - ((int) (i / displayWidthV2)), width, height), new Rect(0, 0, ScreenUtil.getDisplayWidthV2(context), i), paint);
                    return true;
                }
                PLog.logE("PddHome.HomeScreenManager", "imageWidth=" + width + ", imageHeight=" + height, "0");
                return false;
            }
        } catch (InterruptedException e) {
            ThrowableExtension.printStackTrace(e);
        } catch (ExecutionException e2) {
            ThrowableExtension.printStackTrace(e2);
        }
        return false;
    }

    public void d(Context context) {
        if (com.aimi.android.common.auth.b.S()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723A", "0");
            return;
        }
        if (this.n == null) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_snapshot_preload", "0");
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723H", "0");
        } else {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_snapshot_preload", "1");
            PLog.logI(com.pushsdk.a.d, "\u0005\u000724b", "0");
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(new File(r()))) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000724c", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_show_snapshot", "6");
            return;
        }
        if (System.currentTimeMillis() - com.xunmeng.pinduoduo.home.base.util.k.a().e("snapshot_create_time") > 259200000) {
            s();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000724d", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_show_snapshot", GalerieService.APPID_C);
        } else if (!AppUtils.a(context)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000724g", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_show_snapshot", "2");
        } else {
            Bitmap c = c();
            Log.i("Psnt", "psnts");
            if (c == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000724L", "0");
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_show_snapshot", "1");
                return;
            }
            ImageView imageView = new ImageView(context);
            this.f7193a = imageView;
            imageView.setImageBitmap(c);
            this.f7193a.setScaleType(ImageView.ScaleType.FIT_XY);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = ScreenUtil.getDisplayWidthV2(context);
            layoutParams.height = ScreenUtil.getDisplayHeightV2(context);
            if (c.getWidth() == layoutParams.width && c.getHeight() == layoutParams.height) {
                layoutParams.gravity = 48;
                layoutParams.flags = 24;
                if (Build.VERSION.SDK_INT >= 21) {
                    layoutParams.flags |= Integer.MIN_VALUE;
                } else if (Build.VERSION.SDK_INT >= 19) {
                    layoutParams.flags |= 67108864;
                }
                this.f7193a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.app_default_home.e.a.1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000723x", "0");
                        a.this.e();
                        if (Build.VERSION.SDK_INT < 16) {
                            a.this.f7193a.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                        } else {
                            a.this.f7193a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                    }
                });
                WindowManager windowManager = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "window");
                if (Build.VERSION.SDK_INT >= 26) {
                    layoutParams.type = 2038;
                } else if (Build.VERSION.SDK_INT < 24) {
                    layoutParams.type = 2005;
                } else {
                    layoutParams.type = 2002;
                }
                try {
                    com.xunmeng.pinduoduo.app_default_home.util.l.a(windowManager, this.f7193a, layoutParams);
                    if (Build.VERSION.SDK_INT >= 24) {
                        com.xunmeng.pinduoduo.au.b.a(new AnonymousClass2());
                    }
                    s();
                    Log.i("Psnt", "psnte");
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000724N", "0");
                    MessageCenter.getInstance().register(this.q, BotMessageConstants.APP_GO_TO_BACK);
                    com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_show_snapshot", "0");
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "HomeScreenManager#dismissRunnable", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.e.c

                        /* renamed from: a  reason: collision with root package name */
                        private final a f7197a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f7197a.f();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f7197a = this;
                        }
                    }, 3000L);
                    return;
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_show_snapshot", "5");
                    PLog.logE("PddHome.HomeScreenManager", "addView exception:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                    return;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000724M", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_show_snapshot", "4");
        }
    }

    public void e() {
        com.xunmeng.pinduoduo.q.b.a().j("home_activity_visible_new");
        com.xunmeng.pinduoduo.q.b.a().o("commonKey23", "2");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_10icon_ready");
        com.xunmeng.pinduoduo.q.b.a().n("home_10icon_ready", SystemClock.elapsedRealtime());
        com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_home_header_cache_exists", "1");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_10icon_resource", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(SparseIntArray sparseIntArray, Map map, Activity activity) {
        t(sparseIntArray.clone(), map, activity);
    }

    public static a b() {
        return C0400a.f7195a;
    }
}
