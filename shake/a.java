package com.xunmeng.pinduoduo.shake;

import android.media.SoundPool;
import android.os.Build;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.audio.j;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.shake.activity.ShakeActivity;
import com.xunmeng.pinduoduo.shake.model.ActivityModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ac;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static volatile a m;
    private SoundPool p;
    private volatile boolean n = false;
    private List<ShakeActivity> o = Collections.synchronizedList(new ArrayList());

    /* renamed from: a  reason: collision with root package name */
    public ShakeActivity f20659a = null;
    private int q = -1;
    private ShakeActivity.a r = new ShakeActivity.a() { // from class: com.xunmeng.pinduoduo.shake.a.2
        @Override // com.xunmeng.pinduoduo.shake.activity.ShakeActivity.a
        public void b(ShakeActivity shakeActivity, ShakeActivity.State state, ShakeActivity.State state2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Q8\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", shakeActivity.i().getActivityName(), state.name(), state2.name());
            int i = AnonymousClass3.f20661a[state2.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (a.this.f20659a == shakeActivity) {
                        a.this.f20659a = null;
                    }
                    shakeActivity.g(this);
                }
            } else {
                if (a.this.f20659a != null) {
                    a.this.f20659a.d();
                }
                a.this.f20659a = shakeActivity;
            }
            a.this.g();
        }
    };
    private com.xunmeng.pinduoduo.apollo.g.f s = new com.xunmeng.pinduoduo.apollo.g.f(this) { // from class: com.xunmeng.pinduoduo.shake.b

        /* renamed from: a  reason: collision with root package name */
        private final a f20676a;

        @Override // com.xunmeng.pinduoduo.apollo.g.f
        public void onConfigChanged(String str, String str2, String str3) {
            this.f20676a.h(str, str2, str3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f20676a = this;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(int i, SoundPool soundPool) {
        if (i != -1) {
            soundPool.unload(i);
        }
        soundPool.release();
    }

    private synchronized void u() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074QO", "0");
        Iterator V = l.V(new ArrayList(this.o));
        while (V.hasNext()) {
            ((ShakeActivity) V.next()).d();
        }
        this.o.clear();
    }

    private synchronized void x() {
        final String shakeSoundUrl;
        try {
            shakeSoundUrl = com.xunmeng.pinduoduo.shake.b.b.b().getShakeSoundUrl();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.operation.a.c.a("ShakeActivityManager", th);
        }
        if (!ac.d(shakeSoundUrl) && this.q == -1) {
            if (Build.VERSION.SDK_INT >= 21) {
                this.p = new SoundPool.Builder().setMaxStreams(6).build();
            } else {
                this.p = new SoundPool(6, 3, 0);
            }
            String str = null;
            com.xunmeng.pinduoduo.arch.vita.model.c b = k.a().w().a("web.pinduoduo").b(shakeSoundUrl);
            if (b != null) {
                str = b.a();
            }
            if (!TextUtils.isEmpty(str)) {
                this.q = this.p.load(str, 1);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074RR", "0");
                return;
            } else if (z(shakeSoundUrl)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074RS", "0");
                return;
            } else {
                j.b().c(shakeSoundUrl, new j.a(this, shakeSoundUrl) { // from class: com.xunmeng.pinduoduo.shake.d
                    private final a b;
                    private final String c;

                    @Override // com.xunmeng.pinduoduo.audio.j.a
                    public void a(String str2, boolean z) {
                        this.b.j(this.c, str2, z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = shakeSoundUrl;
                    }
                });
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rp", "0");
    }

    private synchronized void y() {
        final SoundPool soundPool = this.p;
        if (soundPool != null) {
            final int i = this.q;
            ThreadPool.getInstance().ioTask(ThreadBiz.Popup, "ShakeActivityManager#destroyShakeSound", new Runnable(i, soundPool) { // from class: com.xunmeng.pinduoduo.shake.e

                /* renamed from: a  reason: collision with root package name */
                private final int f20684a;
                private final SoundPool b;

                @Override // java.lang.Runnable
                public void run() {
                    a.i(this.f20684a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20684a = i;
                    this.b = soundPool;
                }
            });
        }
        this.q = -1;
        this.p = null;
    }

    public synchronized void c() {
        Logger.logI("ShakeActivityManager", GestureAction.ACTION_START, "0");
        if (!this.n && (com.xunmeng.pinduoduo.aa.a.a().d() || com.xunmeng.pinduoduo.app_status.c.a())) {
            this.n = true;
            com.xunmeng.pinduoduo.apollo.a.l().w("operation.shake_activity", this.s);
            l();
        }
    }

    public synchronized void d() {
        Logger.logI("ShakeActivityManager", "stop", "0");
        if (!this.n) {
            return;
        }
        com.xunmeng.pinduoduo.apollo.a.l().x("operation.shake_activity", this.s);
        u();
        y();
        this.n = false;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.shake.a$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20661a;

        static {
            int[] iArr = new int[ShakeActivity.State.values().length];
            f20661a = iArr;
            try {
                iArr[ShakeActivity.State.ONGOING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20661a[ShakeActivity.State.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static a b() {
        if (m == null) {
            synchronized (a.class) {
                if (m == null) {
                    m = new a();
                }
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void l() {
        Logger.logI("ShakeActivityManager", "setup", "0");
        u();
        List<ActivityModel> a2 = com.xunmeng.pinduoduo.shake.b.b.a();
        if (ac.a(a2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074QJ", "0");
            return;
        }
        Iterator V = l.V(a2);
        while (V.hasNext()) {
            ShakeActivity shakeActivity = new ShakeActivity((ActivityModel) V.next());
            shakeActivity.f(this.r);
            shakeActivity.c();
            this.o.add(shakeActivity);
        }
        v();
        g();
    }

    private void v() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rg", "0");
        if (com.xunmeng.pinduoduo.shake.a.b.c()) {
            g.c(new i() { // from class: com.xunmeng.pinduoduo.shake.a.1
                @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
                public void a(boolean z) {
                    super.a(z);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qd", "0");
                    a.this.f();
                }

                @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
                public void b(boolean z) {
                    super.b(z);
                }

                @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
                public void c(boolean z) {
                    super.c(z);
                }
            });
        } else {
            f();
        }
    }

    private void w() {
        com.xunmeng.pinduoduo.operation.a.b.d("ShakeActivityManager#preloadShakeRes", c.f20678a);
    }

    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074QN", "0");
        SoundPool soundPool = this.p;
        int i = this.q;
        if (i != -1 && soundPool != null) {
            soundPool.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }

    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rh", "0");
        if (!ac.a(this.o)) {
            w();
            if (this.n && !ac.d(com.xunmeng.pinduoduo.shake.b.b.b().getShakeSoundUrl())) {
                x();
            }
        }
    }

    public void g() {
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            ShakeActivity shakeActivity = (ShakeActivity) V.next();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074S0\u0005\u0007%s\u0005\u0007%s", "0", shakeActivity.i().getActivityName(), shakeActivity.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str, String str2, boolean z) {
        if (z && this.n && z(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Sn", "0");
        }
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k() {
        String shakeGif = com.xunmeng.pinduoduo.shake.b.b.b().getShakeGif();
        if (!TextUtils.isEmpty(shakeGif)) {
            GlideUtils.with(NewBaseApplication.getContext()).diskCacheStrategy(DiskCacheStrategy.ALL).load(shakeGif).downloadOnly(new EmptyTarget<>());
        }
        String shakeGifBg = com.xunmeng.pinduoduo.shake.b.b.b().getShakeGifBg();
        if (!TextUtils.isEmpty(shakeGifBg)) {
            GlideUtils.with(NewBaseApplication.getContext()).diskCacheStrategy(DiskCacheStrategy.ALL).load(shakeGifBg).downloadOnly(new EmptyTarget<>());
        }
        Iterator V = l.V(com.xunmeng.pinduoduo.shake.b.b.b().getSecondShakeGifs());
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str)) {
                GlideUtils.with(NewBaseApplication.getContext()).diskCacheStrategy(DiskCacheStrategy.ALL).load(str).downloadOnly(new EmptyTarget<>());
            }
        }
    }

    private boolean z(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            InputStream d = j.b().d(str);
            if (d instanceof FileInputStream) {
                this.q = this.p.load(((FileInputStream) d).getFD(), 0L, d.available(), 1);
                com.xunmeng.pinduoduo.arch.foundation.b.d.a(d);
                return true;
            }
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074RZ", "0");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.operation.a.b.b().post("ShakeActivityManager#setup", new Runnable(this) { // from class: com.xunmeng.pinduoduo.shake.f

            /* renamed from: a  reason: collision with root package name */
            private final a f20685a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20685a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20685a = this;
            }
        });
    }
}
