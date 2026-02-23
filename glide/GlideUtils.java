package com.xunmeng.pinduoduo.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.g;
import com.bumptech.glide.i.f;
import com.bumptech.glide.k;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.i;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.target.l;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.glide.config.model.CdnParams;
import com.xunmeng.pinduoduo.glide.config.model.GlideOptimizeParams;
import com.xunmeng.pinduoduo.glide.monitor.h;
import com.xunmeng.pinduoduo.glide.pdic.PdicDecoder;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import com.xunmeng.pinduoduo.util.ac;
import java.io.File;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class GlideUtils {
    public static boolean f;
    private static boolean g;
    private static boolean h;
    private static int i;
    private static int j;
    private static final AtomicLong k = new AtomicLong(0);
    private static final Listener l = new Listener() { // from class: com.xunmeng.pinduoduo.glide.GlideUtils.1
        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onException(Exception exc, Object obj, Target target, boolean z) {
            return false;
        }
    };
    private static final HashMap<String, String> m = new HashMap<>(8);
    private static final Map<String, String> n = new ConcurrentHashMap();
    private static final f<String, byte[]> o = new f<>(4);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Builder<T> {
        protected int A;
        protected int B;
        protected int C;
        protected int D;
        protected int E;
        protected int F;
        protected int G;
        protected int H;
        protected boolean I;
        protected boolean J;
        protected Animation K;
        protected com.bumptech.glide.load.b L;
        protected Priority M;
        protected int N;
        protected Listener O;
        protected b P;
        @Deprecated
        protected String Q;
        protected String R;
        protected String S;
        private String T;
        private Map<String, String> U;
        private boolean V;
        private DecodeFormat W;
        private c X;
        private boolean Y;
        private boolean Z;
        private long aa;
        private int ab;
        private int ac;
        private boolean ad;
        private boolean ae;
        protected Context e;
        protected k f;
        protected int g;
        protected boolean h;
        protected DiskCacheStrategy i;
        protected com.bumptech.glide.load.engine.cache.extensional.a j;
        protected com.bumptech.glide.load.b.b k;
        protected long l;
        protected Map<String, String> m;
        protected boolean n;
        protected boolean o;
        protected boolean p;
        protected boolean q;
        protected boolean r;
        protected ImageCDNParams s;
        protected Transformation<Bitmap>[] t;
        protected boolean u;
        protected String v;
        protected T w;
        protected Drawable x;
        protected Drawable y;
        protected boolean z;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class a implements e {

            /* renamed from: a  reason: collision with root package name */
            private final com.bumptech.glide.load.b.b f15526a;
            private final Listener b;
            private final b c;

            @Override // com.bumptech.glide.request.e
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                if (exc == null) {
                    exc = new Exception("decodeFailed");
                }
                h.t().j(exc, target, this.f15526a);
                b bVar = this.c;
                if (bVar != null) {
                    bVar.e(com.xunmeng.pinduoduo.glide.monitor.c.a(this.f15526a), exc, obj, target, z);
                }
                com.bumptech.glide.load.b.b bVar2 = this.f15526a;
                if (bVar2 != null && bVar2.w && !this.f15526a.v) {
                    obj = com.xunmeng.pinduoduo.glide.e.a.q(obj.toString());
                }
                Listener listener = this.b;
                if (listener != null && listener.onException(exc, obj, target, z)) {
                    return true;
                }
                return false;
            }

            public a(com.bumptech.glide.load.b.b bVar, Listener listener, b bVar2) {
                this.f15526a = bVar;
                this.b = listener;
                this.c = bVar2;
            }

            @Override // com.bumptech.glide.request.e
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                h.t().i(target, z, this.f15526a);
                b bVar = this.c;
                if (bVar != null) {
                    bVar.d(com.xunmeng.pinduoduo.glide.monitor.c.a(this.f15526a), obj, obj2, target, z, z2);
                }
                com.bumptech.glide.load.b.b bVar2 = this.f15526a;
                if (bVar2 != null && bVar2.w && !this.f15526a.v) {
                    obj2 = com.xunmeng.pinduoduo.glide.e.a.q(obj2.toString());
                }
                Object obj3 = obj2;
                Listener listener = this.b;
                if (listener != null && listener.onResourceReady(obj, obj3, target, z, z2)) {
                    return true;
                }
                return false;
            }
        }

        public Builder<T> addClientCDNParams() {
            this.r = true;
            return this;
        }

        public Builder<T> asBitmap() {
            this.I = true;
            return this;
        }

        public Builder<T> atFrontOfQueue() {
            this.Z = true;
            return this;
        }

        public Builder<T> atMost() {
            this.J = true;
            return this;
        }

        public Builder<T> centerCrop() {
            return transform(new CenterCrop(this.e));
        }

        public Builder<T> childThreadPreload() {
            this.Y = true;
            return this;
        }

        public Builder<T> cropCdnWidthHeight(int i, int i2) {
            if (i <= 0 || i2 <= 0) {
                i = -1;
                i2 = -1;
            }
            this.A = i;
            this.B = i2;
            this.p = true;
            this.g = 60;
            this.C = -1;
            this.D = -1;
            this.z = true;
            return this;
        }

        public Builder<T> crossFade(boolean z) {
            a(null, z);
            return this;
        }

        public Builder<T> dontAnimate() {
            return a(null, false);
        }

        public Builder<T> dontTransform() {
            this.u = true;
            return this;
        }

        public Builder<T> fitCenter() {
            return transform(new com.bumptech.glide.load.resource.bitmap.h(this.e));
        }

        public Builder<T> fitXY() {
            return transform(new i(this.e));
        }

        public Builder<T> ignoreComponentPackage() {
            this.h = true;
            return this;
        }

        public Builder<T> imageCDNParams(int i, int i2) {
            this.p = true;
            this.g = com.xunmeng.pinduoduo.glide.util.c.a(i, false);
            this.C = com.xunmeng.pinduoduo.glide.util.e.a(i2);
            this.z = true;
            return this;
        }

        public Builder<T> imageCDNParams(ImageCDNParams imageCDNParams) {
            this.p = true;
            this.s = imageCDNParams;
            this.z = true;
            return this;
        }

        public Builder<T> nonUsePdic() {
            this.n = true;
            return this;
        }

        public Builder<T> originImageFormat() {
            this.n = true;
            this.p = false;
            return this;
        }

        @Deprecated
        public Builder<T> quality(int i) {
            this.g = com.xunmeng.pinduoduo.glide.util.c.a(i, true);
            this.z = true;
            return this;
        }

        public Builder<T> scale(int i) {
            if (i >= 1 && i <= 100) {
                this.D = i;
            }
            this.C = -1;
            this.z = true;
            return this;
        }

        public Builder(Fragment fragment) {
            this.g = GlideOptimizeParams.getInstance().getDefaultImageQuality();
            this.h = false;
            this.i = DiskCacheStrategy.RESULT;
            this.j = com.xunmeng.pinduoduo.glide.diskcache.e.f();
            this.n = false;
            this.o = true;
            this.p = false;
            this.q = false;
            this.r = false;
            this.t = null;
            this.u = false;
            this.v = com.pushsdk.a.d;
            this.T = com.pushsdk.a.d;
            this.x = null;
            this.y = null;
            this.z = false;
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = 5;
            this.G = -1;
            this.H = -1;
            this.I = false;
            this.J = false;
            this.K = null;
            this.V = false;
            this.L = null;
            this.M = Priority.NORMAL;
            this.O = GlideUtils.l;
            this.Y = false;
            this.Z = false;
            this.R = com.pushsdk.a.d;
            this.aa = 0L;
            this.S = com.pushsdk.a.d;
            this.ab = 0;
            this.ac = 0;
            this.ad = false;
            this.ae = false;
            try {
                this.f = Glide.with(fragment);
            } catch (IllegalArgumentException e) {
                Logger.logE("Image.GlideUtils", "Glide.with(fragment) occur e:" + Log.getStackTraceString(e), "0");
                this.f = null;
            } catch (NullPointerException e2) {
                Logger.logE("Image.GlideUtils", "Glide.with(fragment) occur e:" + Log.getStackTraceString(e2), "0");
                this.f = null;
            }
            Context context = fragment.getContext();
            this.e = context;
            if (context == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073x2", "0");
                this.e = NewBaseApplication.getContext();
            }
            b();
        }

        private Builder<T> a(Animation animation, boolean z) {
            this.K = animation;
            this.V = z;
            return this;
        }

        private String a() {
            T t = this.w;
            if (t != null) {
                return t.toString();
            }
            return "null model";
        }

        private void a(Target target) {
            com.bumptech.glide.load.b.b bVar;
            boolean z = target instanceof com.xunmeng.pinduoduo.glide.target.a;
            if (z) {
                originImageFormat();
                this.I = true;
            }
            c();
            this.w = (T) b((Builder<T>) this.w);
            if (z && (bVar = this.k) != null) {
                bVar.x = true;
            }
            h.t().x(this.w.toString(), this.l, this.T, this.k);
            if (target instanceof l) {
                a(((l) target).a());
            }
            if (this.I) {
                d().ak(target, true);
            } else {
                getDrawableBuilder().ak(target, true);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String, M] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private <M> M b(M r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof java.lang.String
                if (r0 == 0) goto Ld1
                r0 = r7
                java.lang.String r0 = (java.lang.String) r0
                com.bumptech.glide.load.b.b r1 = r6.k
                if (r1 == 0) goto Lf
                boolean r1 = r1.v
                if (r1 == 0) goto L13
            Lf:
                boolean r1 = r6.n
                if (r1 == 0) goto L14
            L13:
                return r7
            L14:
                com.xunmeng.pinduoduo.glide.config.c r1 = com.xunmeng.pinduoduo.glide.config.c.c()
                java.lang.String r2 = com.bumptech.glide.i.k.E(r0)
                boolean r1 = r1.u(r2)
                if (r1 == 0) goto Ld1
                com.bumptech.glide.f.c r7 = com.bumptech.glide.f.c.c()
                boolean r7 = r7.z()
                if (r7 == 0) goto L2d
                return r0
            L2d:
                r7 = 0
                java.lang.String r1 = ".jpg"
                boolean r1 = r0.endsWith(r1)
                java.lang.String r2 = "/format/pdic/decver/4"
                java.lang.String r3 = "imageMogr2"
                r4 = 1
                if (r1 != 0) goto L59
                java.lang.String r1 = ".jpeg"
                boolean r1 = r0.endsWith(r1)
                if (r1 == 0) goto L44
                goto L59
            L44:
                java.lang.String r1 = "/format/webp"
                boolean r5 = r0.contains(r1)
                if (r5 == 0) goto L57
                boolean r3 = r0.contains(r3)
                if (r3 == 0) goto L57
                java.lang.String r7 = r0.replace(r1, r2)
                goto L8a
            L57:
                r1 = r0
                goto L8c
            L59:
                java.lang.String r7 = r6.T
                r1 = 60
                int r7 = com.xunmeng.pinduoduo.glide.GlideUtils.access$800(r1, r7)
                com.bumptech.glide.load.b.b r5 = r6.k
                if (r5 == 0) goto L6b
                r5.t = r1
                com.bumptech.glide.load.b.b r1 = r6.k
                r1.u = r7
            L6b:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r0)
                java.lang.String r5 = "?"
                r1.append(r5)
                r1.append(r3)
                r1.append(r2)
                java.lang.String r2 = "/quality/"
                r1.append(r2)
                r1.append(r7)
                java.lang.String r7 = r1.toString()
            L8a:
                r1 = r7
                r7 = 1
            L8c:
                com.xunmeng.pinduoduo.glide.config.d r2 = com.xunmeng.pinduoduo.glide.config.d.c()
                boolean r2 = r2.g()
                if (r2 == 0) goto Lb2
                if (r7 == 0) goto Lcf
                boolean r7 = com.xunmeng.pinduoduo.glide.GlideUtils.access$900()
                if (r7 != 0) goto Lcf
                com.xunmeng.pinduoduo.glide.GlideUtils.access$902(r4)
                com.xunmeng.pinduoduo.threadpool.ThreadPool r7 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
                com.xunmeng.pinduoduo.threadpool.ThreadBiz r0 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Image
                com.xunmeng.pinduoduo.glide.GlideUtils$Builder$2 r2 = new com.xunmeng.pinduoduo.glide.GlideUtils$Builder$2
                r2.<init>()
                java.lang.String r3 = "GlideUtils#tryLoadSo"
                r7.ioTask(r0, r3, r2)
                goto Lcf
            Lb2:
                if (r7 == 0) goto Lc2
                boolean r7 = com.xunmeng.pinduoduo.glide.GlideUtils.access$900()
                if (r7 != 0) goto Lc2
                android.content.Context r7 = com.xunmeng.pinduoduo.putils.NewBaseApplication.b
                com.xunmeng.pinduoduo.glide.GlideUtils.access$1000(r7)
                com.xunmeng.pinduoduo.glide.GlideUtils.access$902(r4)
            Lc2:
                boolean r7 = com.xunmeng.pinduoduo.glide.GlideUtils.access$900()
                if (r7 == 0) goto Lcf
                com.xunmeng.pinduoduo.glide.pdic.a r7 = com.bumptech.glide.Glide.getPdicDecoder()
                if (r7 != 0) goto Lcf
                goto Ld0
            Lcf:
                r0 = r1
            Ld0:
                return r0
            Ld1:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.glide.GlideUtils.Builder.b(java.lang.Object):java.lang.Object");
        }

        private void b() {
            Map<String, String> a2 = GlideUtils.a(this.e);
            if (!ac.c(a2)) {
                this.T = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(a2, "page_sn");
            }
            this.U = a2;
            this.l = GlideUtils.k.getAndIncrement();
        }

        private void b(String str) {
            com.bumptech.glide.a.a isInMemoryCache = GlideUtils.isInMemoryCache(this.e, str);
            if (isInMemoryCache.a()) {
                int b = isInMemoryCache.b();
                int c = isInMemoryCache.c();
                String e = isInMemoryCache.e();
                final String d = isInMemoryCache.d();
                override(b, c);
                load(e);
                Logger.logI("Image.GlideUtils", "sceneForLegoPopup matched memory cache, realUrl:" + e + ", width:" + b + ", height:" + c + ", transformId:" + d, "0");
                transform(new Transformation<Bitmap>() { // from class: com.xunmeng.pinduoduo.glide.GlideUtils.Builder.1
                    @Override // com.bumptech.glide.load.Transformation
                    public String getId() {
                        return d;
                    }

                    @Override // com.bumptech.glide.load.Transformation
                    public com.bumptech.glide.load.engine.i<Bitmap> transform(com.bumptech.glide.load.engine.i<Bitmap> iVar, int i, int i2) {
                        return iVar;
                    }
                });
                return;
            }
            width(0);
            override(500, 500);
            dontTransform();
            Logger.logI("Image.GlideUtils", "sceneForLegoPopup has not match memory cache, may callback by preload request, imageOriginUrl:" + str, "0");
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void c() {
            /*
                Method dump skipped, instructions count: 278
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.glide.GlideUtils.Builder.c():void");
        }

        private com.bumptech.glide.a d() {
            com.bumptech.glide.a<T, Bitmap> O;
            int i;
            com.bumptech.glide.a<T, Bitmap> R = this.f.q(this.w).z().U(this.i).S(this.k).T(this.j).I(!this.o).J(new a(this.k, this.O, this.P)).R(this.M);
            if (this.J) {
                R.a();
            }
            c cVar = this.X;
            if (cVar != null) {
                cVar.ak(this.e, R, this);
            }
            int i2 = this.G;
            if (i2 > 0 && (i = this.H) > 0) {
                R = R.H(i2, i);
            }
            Animation animation = this.K;
            if (animation != null) {
                O = R.N(animation);
            } else if (this.V) {
                O = R.j();
            } else {
                O = R.O();
            }
            Transformation<Bitmap>[] transformationArr = this.t;
            if (transformationArr != null && transformationArr.length > 0) {
                O = O.Q(transformationArr);
            } else if (this.u) {
                O = O.P();
            }
            DecodeFormat decodeFormat = this.W;
            if (decodeFormat != null) {
                O = O.d(decodeFormat);
            }
            com.bumptech.glide.load.b bVar = this.L;
            if (bVar != null) {
                O = O.G(bVar);
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                O = O.L(drawable);
            }
            Drawable drawable2 = this.y;
            if (drawable2 != null) {
                return O.K(drawable2);
            }
            return O;
        }

        public Builder<T> decodeDesiredSize(int i, int i2) {
            this.G = i;
            this.H = i2;
            return this;
        }

        public File downloadOnly() {
            if (this.f == null) {
                Logger.logE("Image.GlideUtils", "downloadOnly: requestManager null, url:" + a(), "0");
                this.f = Glide.with(NewBaseApplication.getContext());
            }
            File file = null;
            if (this.w == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073yp", "0");
                return null;
            }
            c();
            h.t().x(this.w.toString(), this.l, this.T, this.k);
            com.bumptech.glide.request.a<File> ab = this.f.q(this.w).r(this.k).q(this.j).ab(this.k, Integer.MIN_VALUE, Integer.MIN_VALUE);
            try {
                file = ab.get();
                e = null;
            } catch (InterruptedException e) {
                e = e;
            } catch (ExecutionException e2) {
                e = e2;
            }
            if (file != null) {
                h.t().i(ab, false, this.k);
            } else {
                h t = h.t();
                if (e == null) {
                    e = new Exception("sync downloadOnly failed");
                }
                t.j(e, ab, this.k);
            }
            return file;
        }

        public String downloadOnly(EmptyTarget<File> emptyTarget) {
            if (this.f == null) {
                String a2 = a();
                Logger.logE("Image.GlideUtils", "downloadOnly: requestManager null, url:" + a2, "0");
                return a2;
            } else if (this.w == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073yo", "0");
                if (emptyTarget != null) {
                    emptyTarget.onLoadFailed(new RuntimeException("model null"), null);
                }
                return com.pushsdk.a.d;
            } else {
                c();
                String obj = this.w.toString();
                emptyTarget.setBusinessOptions(this.k);
                h.t().x(obj, this.l, this.T, this.k);
                this.f.q(this.w).r(this.k).q(this.j).aa(emptyTarget);
                return obj;
            }
        }

        public Builder<T> error(int i) {
            Context context = this.e;
            if (context != null && i != 0) {
                this.y = android.support.v4.content.a.f.a(context.getResources(), i, null);
            }
            return this;
        }

        public Builder<T> fade() {
            return fade(CommandConfig.VIDEO_DUMP);
        }

        public Builder<T> fade(int i) {
            Animation animation;
            if (i > 0) {
                animation = AnimationUtils.loadAnimation(this.e, R.anim.pdd_res_0x7f01007a);
                animation.setDuration(i);
            } else {
                animation = null;
            }
            return a(animation, false);
        }

        public Object fetch(int i, int i2) throws ExecutionException, InterruptedException {
            if (this.f == null) {
                String a2 = a();
                Logger.logE("Image.GlideUtils", "fetch: requestManager null, url:" + a2, "0");
                return a2;
            } else if (this.w == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073yg", "0");
                return null;
            } else {
                c();
                this.w = (T) b((Builder<T>) this.w);
                h.t().x(this.w.toString(), this.l, this.T, this.k);
                if (!com.bumptech.glide.i.k.h(i, i2)) {
                    Logger.logW("Image.GlideUtils", "fetch assigned invalid width:" + i + ", height:" + i2 + ", loadId:" + this.l, "0");
                    i = Integer.MIN_VALUE;
                    i2 = Integer.MIN_VALUE;
                }
                if (this.I) {
                    return d().al(this.k, i, i2).get();
                }
                return getDrawableBuilder().al(this.k, i, i2).get();
            }
        }

        public Builder<T> gaussRadius(int i) {
            this.E = i;
            this.z = true;
            return this;
        }

        public Builder<T> gaussSigma(int i) {
            this.F = i;
            this.z = true;
            return this;
        }

        public com.bumptech.glide.c getDrawableBuilder() {
            com.bumptech.glide.c<T> O;
            int i;
            com.bumptech.glide.c<T> R = this.f.q(this.w).U(this.i).S(this.k).T(this.j).I(!this.o).J(new a(this.k, this.O, this.P)).R(this.M);
            c cVar = this.X;
            if (cVar != null) {
                cVar.ak(this.e, R, this);
            }
            int i2 = this.G;
            if (i2 > 0 && (i = this.H) > 0) {
                R = R.H(i2, i);
            }
            Animation animation = this.K;
            if (animation != null) {
                O = R.N(animation);
            } else if (this.V) {
                O = R.i();
            } else {
                O = R.O();
            }
            Transformation<Bitmap>[] transformationArr = this.t;
            if (transformationArr != null && transformationArr.length > 0) {
                O = O.g(transformationArr);
            } else if (this.u) {
                O = O.P();
            }
            com.bumptech.glide.load.b bVar = this.L;
            if (bVar != null) {
                O = O.G(bVar);
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                O = O.L(drawable);
            }
            Drawable drawable2 = this.y;
            if (drawable2 != null) {
                return O.K(drawable2);
            }
            return O;
        }

        public String getRealLoadUrl() {
            if (this.w != null) {
                c();
                T t = (T) b((Builder<T>) this.w);
                this.w = t;
                return t.toString();
            }
            throw new IllegalArgumentException("You must be called load(@NonNull T model) method before invoke this method");
        }

        @Deprecated
        public Builder<T> hd(boolean z) {
            this.q = z;
            this.z = true;
            return this;
        }

        public String into(ImageView imageView) {
            if (this.f == null) {
                String a2 = a();
                Logger.logE("Image.GlideUtils", "into(ImageView): requestManager null, url:" + a2, "0");
                return a2;
            } else if (this.w == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073xD", "0");
                imageView.setImageDrawable(this.y);
                return com.pushsdk.a.d;
            } else if (imageView == null) {
                String b = com.bumptech.glide.i.i.b(20);
                String a3 = a();
                Logger.logE("Image.GlideUtils", "into(ImageView): target null, url:" + a3 + ", stackInfo:" + b, "0");
                return a3;
            } else {
                a(this.S);
                a(imageView);
                return this.w.toString();
            }
        }

        public String into(Target target) {
            if (this.f == null) {
                String a2 = a();
                Logger.logE("Image.GlideUtils", "into(Target): requestManager null, url:" + a2, "0");
                return a2;
            } else if (this.w == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073xP", "0");
                return com.pushsdk.a.d;
            } else if (target == null) {
                String b = com.bumptech.glide.i.i.b(20);
                String a3 = a();
                Logger.logE("Image.GlideUtils", "into(ImageView): target null, url:" + a3 + ", stackInfo:" + b, "0");
                return a3;
            } else {
                a(this.S);
                a(target);
                return this.w.toString();
            }
        }

        @Deprecated
        public Builder<T> isWebp(boolean z) {
            this.p = z;
            this.z = true;
            return this;
        }

        @Deprecated
        public Builder<T> override(int i, int i2) {
            this.G = i;
            this.H = i2;
            return this;
        }

        public Builder<T> placeholder(int i) {
            Context context = this.e;
            if (context != null && i != 0) {
                return placeholder(context.getResources().getDrawable(i));
            }
            return placeholder((Drawable) null);
        }

        public String preload() {
            boolean z;
            if (this.f == null) {
                String a2 = a();
                Logger.logE("Image.GlideUtils", "preload: requestManager null, url:" + a2, "0");
                return a2;
            } else if (this.w == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073yh", "0");
                return com.pushsdk.a.d;
            } else {
                c();
                T t = (T) b((Builder<T>) this.w);
                this.w = t;
                String obj = t.toString();
                com.bumptech.glide.load.b.b bVar = this.k;
                boolean z2 = true;
                if (bVar != null) {
                    if (this.Y && com.bumptech.glide.i.k.n()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bVar.n = z;
                }
                h.t().x(obj, this.l, this.T, this.k);
                if (this.I) {
                    com.bumptech.glide.a d = d();
                    com.bumptech.glide.load.b.b bVar2 = this.k;
                    if (bVar2 != null && bVar2.n) {
                        z2 = false;
                    }
                    d.an(z2);
                } else {
                    com.bumptech.glide.c drawableBuilder = getDrawableBuilder();
                    com.bumptech.glide.load.b.b bVar3 = this.k;
                    if (bVar3 != null && bVar3.n) {
                        z2 = false;
                    }
                    drawableBuilder.an(z2);
                }
                return obj;
            }
        }

        @Deprecated
        public Builder<T> quality(ImageQuality imageQuality) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass4.f15523a, imageQuality.ordinal());
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            this.g = GlideOptimizeParams.getInstance().getGoodsDetailImageQuality();
                        }
                    } else {
                        this.g = GlideOptimizeParams.getInstance().getFastImageQuality();
                    }
                } else {
                    this.g = GlideOptimizeParams.getInstance().getDefaultHalfImageQuality();
                }
            } else {
                this.g = GlideOptimizeParams.getInstance().getDefaultImageQuality();
            }
            if (this.g >= 80) {
                this.g = 70;
            }
            this.z = true;
            return this;
        }

        public Builder<T> signature(String str) {
            com.bumptech.glide.h.c cVar;
            if (str == null) {
                cVar = null;
            } else {
                cVar = new com.bumptech.glide.h.c(str);
            }
            return signature(cVar);
        }

        public Builder<T> wmSize(int i) {
            this.N = i;
            this.z = true;
            return this;
        }

        public Builder(Context context) {
            this.g = GlideOptimizeParams.getInstance().getDefaultImageQuality();
            this.h = false;
            this.i = DiskCacheStrategy.RESULT;
            this.j = com.xunmeng.pinduoduo.glide.diskcache.e.f();
            this.n = false;
            this.o = true;
            this.p = false;
            this.q = false;
            this.r = false;
            this.t = null;
            this.u = false;
            this.v = com.pushsdk.a.d;
            this.T = com.pushsdk.a.d;
            this.x = null;
            this.y = null;
            this.z = false;
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = 5;
            this.G = -1;
            this.H = -1;
            this.I = false;
            this.J = false;
            this.K = null;
            this.V = false;
            this.L = null;
            this.M = Priority.NORMAL;
            this.O = GlideUtils.l;
            this.Y = false;
            this.Z = false;
            this.R = com.pushsdk.a.d;
            this.aa = 0L;
            this.S = com.pushsdk.a.d;
            this.ab = 0;
            this.ac = 0;
            this.ad = false;
            this.ae = false;
            try {
                this.f = Glide.with(context);
            } catch (IllegalArgumentException e) {
                Logger.logE("Image.GlideUtils", "Glide.with(context) occur e:" + Log.getStackTraceString(e), "0");
                this.f = null;
            }
            this.e = context;
            b();
        }

        public Builder(Builder builder) {
            this.g = GlideOptimizeParams.getInstance().getDefaultImageQuality();
            this.h = false;
            this.i = DiskCacheStrategy.RESULT;
            this.j = com.xunmeng.pinduoduo.glide.diskcache.e.f();
            this.n = false;
            this.o = true;
            this.p = false;
            this.q = false;
            this.r = false;
            this.t = null;
            this.u = false;
            this.v = com.pushsdk.a.d;
            this.T = com.pushsdk.a.d;
            this.x = null;
            this.y = null;
            this.z = false;
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = 5;
            this.G = -1;
            this.H = -1;
            this.I = false;
            this.J = false;
            this.K = null;
            this.V = false;
            this.L = null;
            this.M = Priority.NORMAL;
            this.O = GlideUtils.l;
            this.Y = false;
            this.Z = false;
            this.R = com.pushsdk.a.d;
            this.aa = 0L;
            this.S = com.pushsdk.a.d;
            this.ab = 0;
            this.ac = 0;
            this.ad = false;
            this.ae = false;
            this.e = builder.e;
            this.f = builder.f;
            this.g = builder.g;
            this.i = builder.i;
            this.o = builder.o;
            this.p = builder.p;
            this.q = builder.q;
            this.t = builder.t;
            this.v = builder.v;
            this.x = builder.x;
            this.y = builder.y;
            this.C = builder.C;
            this.G = builder.G;
            this.H = builder.H;
            this.I = builder.I;
            this.K = builder.K;
            this.L = builder.L;
            this.M = builder.M;
            this.N = builder.N;
            this.O = builder.O;
            this.D = builder.D;
            this.A = builder.A;
            this.B = builder.B;
            this.E = builder.E;
            this.F = builder.F;
            this.j = builder.j;
            this.k = builder.k;
            this.S = builder.S;
        }

        private void a(ImageView imageView) {
            c();
            this.w = (T) b((Builder<T>) this.w);
            h.t().x(this.w.toString(), this.l, this.T, this.k);
            a((Object) imageView);
            if (this.I) {
                d().B(imageView);
            } else {
                getDrawableBuilder().B(imageView);
            }
        }

        private void a(Object obj) {
            if (!obj.getClass().equals(ImageView.class) && Build.VERSION.SDK_INT < 21) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073xd", "0");
                this.V = false;
                this.K = null;
            }
        }

        private void a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            T t = this.w;
            if (t instanceof String) {
                String str2 = (String) t;
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("lego_popup", str)) {
                    b(str2);
                }
            }
        }

        public Builder<T> cacheConfig(int i) {
            this.j = com.xunmeng.pinduoduo.glide.diskcache.c.a(i);
            return this;
        }

        @Deprecated
        public Builder<T> diskCache(DiskCacheStrategy diskCacheStrategy) {
            return diskCacheStrategy(diskCacheStrategy);
        }

        public Builder<T> inDensity(InDensity inDensity) {
            this.ab = inDensity.value;
            this.ac = GlideUtils.access$500();
            return this;
        }

        public Builder<T> loadMemoryCacheInfo(com.bumptech.glide.a.a aVar) {
            com.bumptech.glide.h.c cVar;
            this.w = (T) aVar.h();
            if (aVar.f() == null) {
                cVar = null;
            } else {
                cVar = new com.bumptech.glide.h.c(aVar.f());
            }
            this.L = cVar;
            this.G = aVar.b();
            this.H = aVar.c();
            transform(new com.xunmeng.pinduoduo.glide.g.b(aVar.d()));
            return this;
        }

        public Builder<T> pageSn(long j) {
            this.T = String.valueOf(j);
            return this;
        }

        public Builder<T> placeHolder(int i) {
            return placeholder(i);
        }

        public Builder<T> watermark(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.v = str;
            }
            this.z = true;
            return this;
        }

        @Deprecated
        public Builder<T> width(int i) {
            this.C = com.xunmeng.pinduoduo.glide.util.e.a(i);
            this.z = true;
            return this;
        }

        public Builder<T> addRequestHeader(Map<String, String> map) {
            this.m = map;
            return this;
        }

        public Builder<T> bizId(long j) {
            this.aa = j;
            return this;
        }

        public Builder<T> cacheConfig(com.bumptech.glide.load.engine.cache.extensional.a aVar) {
            this.j = aVar;
            return this;
        }

        public Builder<T> customBizType(String str) {
            this.R = str;
            return this;
        }

        public Builder<T> diskCacheStrategy(DiskCacheStrategy diskCacheStrategy) {
            this.i = diskCacheStrategy;
            return this;
        }

        public Builder<T> error(Drawable drawable) {
            this.y = drawable;
            return this;
        }

        public Builder<T> format(DecodeFormat decodeFormat) {
            this.W = decodeFormat;
            return this;
        }

        @Deprecated
        public Builder<T> imageBusinessType(String str) {
            this.Q = str;
            return this;
        }

        public Builder<T> listener(Listener listener) {
            this.O = listener;
            return this;
        }

        public Builder<T> load(T t) {
            this.w = t;
            return this;
        }

        public Builder<T> loadMonitorListener(b bVar) {
            this.P = bVar;
            return this;
        }

        public Builder<T> memoryCache(boolean z) {
            this.o = z;
            return this;
        }

        public Builder<T> placeholder(Drawable drawable) {
            this.x = drawable;
            return this;
        }

        public Builder<T> priority(Priority priority) {
            this.M = priority;
            return this;
        }

        @Deprecated
        public Builder<T> reportEmptyUrlStack(boolean z) {
            return this;
        }

        public Builder<T> scene(String str) {
            this.S = str;
            return this;
        }

        public Builder<T> signature(com.bumptech.glide.load.b bVar) {
            this.L = bVar;
            return this;
        }

        public Builder<T> thumbnail(c cVar) {
            this.X = cVar;
            return this;
        }

        @SafeVarargs
        public final Builder<T> transform(Transformation<Bitmap>... transformationArr) {
            this.t = transformationArr;
            return this;
        }

        public Builder<T> uniqueGifDecoder(boolean z) {
            this.ad = z;
            return this;
        }

        @Deprecated
        public Builder<T> asDynamicWebp() {
            return this;
        }

        @Deprecated
        public Builder<T> build() {
            return this;
        }

        public T getModel() {
            return this.w;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum ImageCDNParams {
        FULL_SCREEN(800, 70),
        HALF_SCREEN(500, 60),
        THIRD_SCREEN(375, 50),
        QUARTER_SCREEN(CommandConfig.VIDEO_DUMP, 60);
        
        private int quality;
        private int width;

        public int getQuality() {
            if (this.width == 240) {
                this.quality = 60;
            }
            return this.quality;
        }

        ImageCDNParams(int i, int i2) {
            this.width = i;
            this.quality = i2;
            if (GlideUtils.access$000() < 1080) {
                if (i == 800) {
                    this.width = 720;
                } else if (i == 500) {
                    this.width = 400;
                } else if (i == 375) {
                    this.width = 240;
                } else {
                    this.width = 160;
                }
            }
            if (GlideUtils.f) {
                int i3 = this.width;
                if (i3 == 200 || i3 == 160) {
                    this.width = 144;
                }
            }
        }

        public int getWidth() {
            return this.width;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum ImageQuality {
        HALF,
        DEFAULT,
        FAST,
        GOODS_DETAIL
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface Listener {
        boolean onException(Exception exc, Object obj, Target target, boolean z);

        boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(Builder<String> builder, String str);

        void b(ImageView imageView, Bitmap bitmap, String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void d(com.xunmeng.pinduoduo.glide.monitor.c cVar, Object obj, Object obj2, Target target, boolean z, boolean z2);

        void e(com.xunmeng.pinduoduo.glide.monitor.c cVar, Exception exc, Object obj, Target target, boolean z);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c extends Builder {
        private String ad;
        private byte[] ae;
        private String af;
        private int ag;
        private int ah;
        private Transformation<Bitmap> ai;
        private String aj;

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: T */
        public c ignoreComponentPackage() {
            this.h = true;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: Y */
        public c dontAnimate() {
            return al(null);
        }

        public static c a(Context context, String str) {
            return new c(context, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ak(Context context, com.bumptech.glide.e eVar, Builder builder) {
            com.bumptech.glide.e o;
            com.bumptech.glide.e O;
            int i;
            if (TextUtils.isEmpty(this.ad) && this.ae == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073x0", "0");
                return;
            }
            k with = Glide.with(context);
            if (this.ad != null) {
                h.t().x(this.ad, this.l, this.aj, this.k);
                if (builder.I) {
                    o = with.m(this.ad).z();
                } else {
                    o = with.m(this.ad);
                }
            } else {
                h.t().x(this.af, this.l, this.aj, this.k);
                if (builder.I) {
                    o = with.o(this.ae).z();
                } else {
                    o = with.o(this.ae);
                }
            }
            int i2 = this.ag;
            if (i2 > 0 && (i = this.ah) > 0) {
                o.H(i2, i);
            }
            if (this.j != null) {
                o.T(this.j);
            }
            if (this.L != null) {
                o.G(this.L);
            }
            Transformation<Bitmap> transformation = this.ai;
            if (transformation != null) {
                if (o instanceof com.bumptech.glide.c) {
                    ((com.bumptech.glide.c) o).g(transformation);
                } else if (o instanceof com.bumptech.glide.a) {
                    ((com.bumptech.glide.b) o).Q(transformation);
                }
            }
            if (this.i != null) {
                o.U(this.i);
            }
            if (this.K != null) {
                O = o.N(this.K);
            } else {
                O = o.O();
            }
            O.J(new Builder.a(this.k, this.O, this.P));
            if (this.k != null && this.m != null) {
                this.k.d = this.m;
            }
            if (this.k != null) {
                O.S(this.k);
            }
            eVar.Y(O);
        }

        public static c b(Context context, byte[] bArr) {
            return new c(context, bArr);
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: X */
        public c signature(String str) {
            this.L = new com.bumptech.glide.h.c(str);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: Z */
        public c fade() {
            return fade(CommandConfig.VIDEO_DUMP);
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: aa */
        public c fade(int i) {
            Animation animation;
            if (i > 0) {
                animation = AnimationUtils.loadAnimation(this.e, R.anim.pdd_res_0x7f01007a);
                animation.setDuration(i);
            } else {
                animation = null;
            }
            return al(animation);
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: c */
        public c override(int i, int i2) {
            this.ag = i;
            this.ah = i2;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: d */
        public c decodeDesiredSize(int i, int i2) {
            this.ag = i;
            this.ah = i2;
            return this;
        }

        private c(Context context, String str) {
            super(context);
            this.ad = str;
            Map a2 = GlideUtils.a(context);
            if (!ac.c(a2)) {
                this.aj = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(a2, "page_sn");
            }
            this.k = com.bumptech.glide.load.b.b.bw(this.ad, this.aj, this.l, a2, this.Q, this.R, this.h, true);
            if (!TextUtils.isEmpty(this.ad)) {
                if (this.ad.startsWith("http")) {
                    this.k.v = true;
                } else {
                    this.ad = com.xunmeng.pinduoduo.glide.e.a.p(this.ad);
                }
            }
        }

        private c(Context context, byte[] bArr) {
            super(context);
            String str;
            this.ae = bArr;
            Map a2 = GlideUtils.a(context);
            if (!ac.c(a2)) {
                this.aj = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(a2, "page_sn");
            }
            if (bArr != null) {
                str = "data:" + bArr.length;
            } else {
                str = "null";
            }
            String str2 = str;
            this.af = str2;
            this.k = com.bumptech.glide.load.b.b.bw(str2, this.aj, this.l, a2, this.Q, this.R, this.h, false);
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: W */
        public c cacheConfig(int i) {
            this.j = com.xunmeng.pinduoduo.glide.diskcache.c.a(i);
            return this;
        }

        private c al(Animation animation) {
            this.K = animation;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: U */
        public c diskCacheStrategy(DiskCacheStrategy diskCacheStrategy) {
            this.i = diskCacheStrategy;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: V */
        public c cacheConfig(com.bumptech.glide.load.engine.cache.extensional.a aVar) {
            this.j = aVar;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Builder
        /* renamed from: ab */
        public c listener(Listener listener) {
            this.O = listener;
            return this;
        }
    }

    private static boolean a(Builder builder) {
        int length;
        try {
            com.xunmeng.pinduoduo.glide.f.c d = com.xunmeng.pinduoduo.glide.f.d.c().d(builder.v, builder.k);
            if (d != null) {
                if (!com.xunmeng.pinduoduo.glide.f.d.c().f(d.b)) {
                    com.xunmeng.pinduoduo.glide.f.d.c().h(d);
                }
                com.xunmeng.pinduoduo.glide.f.a aVar = new com.xunmeng.pinduoduo.glide.f.a(builder.e, d);
                if (builder.t == null) {
                    length = 0;
                } else {
                    length = builder.t.length;
                }
                Transformation<Bitmap>[] transformationArr = new Transformation[length + 1];
                transformationArr[0] = aVar;
                if (length > 0) {
                    System.arraycopy(builder.t, 0, transformationArr, 1, builder.t.length);
                }
                builder.t = transformationArr;
                if (builder.k != null) {
                    builder.k.bt = true;
                }
                return true;
            }
        } catch (Exception e) {
            Logger.logE("Image.GlideUtils", "getWatermarkInfo throw:" + e, "0");
        }
        return false;
    }

    public static String getWebpSupportUrl(String str, int i2, int i3) {
        return getWebpSupportUrl(str, ".webp", i2, com.xunmeng.pinduoduo.glide.util.c.a(i3, true));
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.glide.GlideUtils$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15523a;

        static {
            int[] iArr = new int[ImageQuality.values().length];
            f15523a = iArr;
            try {
                iArr[ImageQuality.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15523a[ImageQuality.HALF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15523a[ImageQuality.FAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15523a[ImageQuality.GOODS_DETAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum InDensity {
        LOW(120),
        MEDIUM(160),
        HIGH(240),
        XHIGH(320),
        XXHIGH(480),
        XXXHIGH(640);
        
        private final int value;

        InDensity(int i) {
            this.value = i;
        }
    }

    private static int a() {
        if (i == 0) {
            try {
                i = NewBaseApplication.getContext().getResources().getDisplayMetrics().densityDpi;
                Logger.logI("Image.GlideUtils", "getScreenDensityDpi:" + i, "0");
            } catch (Exception unused) {
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> a(Context context) {
        if (context != null) {
            try {
                return com.xunmeng.pinduoduo.glide.e.a.g(context);
            } catch (Exception e) {
                Logger.logE("Image.GlideUtils", "getPageSn occur e: " + e, "0");
            }
        }
        return new HashMap();
    }

    private static int b() {
        if (j == 0) {
            j = com.xunmeng.pinduoduo.glide.e.a.i();
        }
        return j;
    }

    private static String b(String str, Builder builder) {
        int e;
        try {
            if (TextUtils.isEmpty(builder.T)) {
                return str;
            }
            if (str.contains("/quality/")) {
                int indexOf = str.indexOf("/quality/") + 9;
                int indexOf2 = str.indexOf(47, indexOf);
                if (indexOf2 == -1) {
                    e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(str.substring(indexOf), 0);
                } else {
                    e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(str.substring(indexOf, indexOf2), 0);
                }
                if (e > 0) {
                    int I = com.xunmeng.pinduoduo.glide.config.c.c().I(e, builder.T);
                    if (e == I) {
                        return str;
                    }
                    if (builder.k != null) {
                        builder.k.t = e;
                        builder.k.u = I;
                    }
                    return str.replace("/quality/" + e, "/quality/" + I);
                }
                return str;
            }
            return str;
        } catch (Exception e2) {
            Logger.logE("Image.GlideUtils", "getExpQualityUrl occur e: " + e2, "0");
            return str;
        }
    }

    private static boolean b(String str) {
        return str.contains("?");
    }

    private static boolean c(String str) {
        if (!str.contains(".gif") && !str.contains(".webp")) {
            return false;
        }
        return true;
    }

    public static void clearDiskCache(final Context context, final com.bumptech.glide.load.engine.cache.extensional.a aVar, final boolean z) {
        try {
            NoLogRunnable noLogRunnable = new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.glide.GlideUtils.2
                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    return ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    return z.a(this);
                }

                @Override // java.lang.Runnable
                public void run() {
                    long b2 = com.bumptech.glide.i.e.b();
                    Glide.get(context).clearDiskCache(aVar, z);
                    Logger.logW("Image.GlideUtils", "clearDiskCache, cost:" + com.bumptech.glide.i.e.c(b2), "0");
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Image, "GlideUtils#clearDiskCache", noLogRunnable);
            } else {
                noLogRunnable.run();
            }
        } catch (Exception e) {
            Logger.logW("Image.GlideUtils", "clearDiskCache, e:" + e, "0");
        }
    }

    public static String getResourceFromSourceCache(Context context, String str) {
        int i2;
        String str2;
        String str3;
        if (context != null && str != null) {
            if (com.aimi.android.common.build.a.f883a) {
                com.bumptech.glide.i.k.l();
            }
            int indexOf = str.indexOf("?");
            if (indexOf != -1) {
                String b2 = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
                if (b() >= 1080) {
                    i2 = 375;
                } else {
                    i2 = 240;
                }
                String str4 = b2 + "?imageMogr2/format/webp/quality/50/thumbnail/" + i2 + LivePlayUrlEntity.PLUS_SIGN;
                if (f) {
                    str4 = str4 + "9999%3E";
                }
                String sourceCacheFilePath = Glide.get(context).getSourceCacheFilePath(str4);
                if (sourceCacheFilePath == null) {
                    List<CdnParams> cdnParamsList = GlideOptimizeParams.getInstance().getCdnParamsList();
                    if (!ac.a(cdnParamsList)) {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(cdnParamsList);
                        while (V.hasNext()) {
                            CdnParams cdnParams = (CdnParams) V.next();
                            if (cdnParams != null && cdnParams.getQuality() > 0) {
                                str2 = str4;
                                str3 = sourceCacheFilePath;
                                if (cdnParams.getQuality() <= 100 && cdnParams.getThumbnail() > 0) {
                                    str4 = b2 + "?imageMogr2/format/webp/quality/" + cdnParams.getQuality() + "/thumbnail/" + cdnParams.getThumbnail() + LivePlayUrlEntity.PLUS_SIGN;
                                    if (f) {
                                        str4 = str4 + "9999%3E";
                                    }
                                    sourceCacheFilePath = Glide.get(context).getSourceCacheFilePath(str4);
                                    if (sourceCacheFilePath != null) {
                                        Logger.logI("Image.GlideUtils", "getResourceFromSourceCache diskCachePath:" + sourceCacheFilePath + ", url:" + str + ", convertUrl:" + str4, "0");
                                        return sourceCacheFilePath;
                                    }
                                }
                            } else {
                                str2 = str4;
                                str3 = sourceCacheFilePath;
                            }
                            str4 = str2;
                            sourceCacheFilePath = str3;
                        }
                    } else {
                        String str5 = b2 + "?imageMogr2/format/webp/quality/70/thumbnail/500" + LivePlayUrlEntity.PLUS_SIGN;
                        if (f) {
                            str5 = str5 + "9999%3E";
                        }
                        str4 = str5;
                        sourceCacheFilePath = Glide.get(context).getSourceCacheFilePath(str4);
                    }
                }
                if (sourceCacheFilePath != null) {
                    Logger.logI("Image.GlideUtils", "getResourceFromSourceCache diskCachePath:" + sourceCacheFilePath + ", url:" + str + ", convertUrl:" + str4, "0");
                }
                return sourceCacheFilePath;
            }
            String sourceCacheFilePath2 = Glide.get(context).getSourceCacheFilePath(str);
            if (sourceCacheFilePath2 != null) {
                Logger.logI("Image.GlideUtils", "getResourceFromSourceCache diskCachePath:" + sourceCacheFilePath2 + ", url:" + str, "0");
            }
            return sourceCacheFilePath2;
        }
        Logger.logW("Image.GlideUtils", "getResourceFromSourceCache context or url null, url:" + str, "0");
        return null;
    }

    public static String getWebpSupportUrl(String str, int i2) {
        return getWebpSupportUrl(str, ".webp", ImageCDNParams.FULL_SCREEN.getWidth(), com.xunmeng.pinduoduo.glide.util.c.a(i2, true));
    }

    public static boolean isExistsLocalImageCache(Context context, String str) {
        if (context != null && str != null) {
            if (Glide.get(context).getSourceCacheFilePath(str) != null) {
                return true;
            }
            return a(str);
        }
        Logger.logW("Image.GlideUtils", "isExistsLocalImageCache don't match compulsive condition, url:" + str, "0");
        return false;
    }

    public static boolean isExistsLocalImageCache(Context context, String str, com.bumptech.glide.load.engine.cache.extensional.a aVar) {
        if (context != null && str != null) {
            if (Glide.get(context).getSourceCacheFilePath(str, aVar) != null) {
                return true;
            }
            return a(str);
        }
        Logger.logW("Image.GlideUtils", "isExistsLocalImageCache with CacheConfig don't match compulsive condition, url:" + str, "0");
        return false;
    }

    public static boolean isWebpSupport() {
        if (g) {
            return true;
        }
        com.xunmeng.pinduoduo.mmkv.a f2 = new MMKVCompat.a(MMKVModuleSource.Image, "module_pdd_glide").a(MMKVCompat.ProcessMode.appendProcessName).f();
        g = f2.g("key_is_webp_support");
        Logger.logI("Image.GlideUtils", "isWebpSupport:" + g, "0");
        if (!g) {
            int d = f2.d("key_webp_retry_count");
            if (d > 3) {
                return false;
            }
            try {
                byte[] b2 = com.xunmeng.pinduoduo.basekit.commonutil.a.b("data:image/webp;base64,UklGRlAAAABXRUJQVlA4WAoAAAAQAAAADwAADwAAQUxQSBIAAAABBxAR/Q8ABOH/3EFE/1MDAABWUDggGAAAADABAJ0BKhAAEAACACYlpAADcAD+/PQAAA==".substring(23));
                if (b2 != null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(b2, 0, b2.length, options);
                    if (options.outHeight == 16 && options.outWidth == 16) {
                        g = true;
                        f2.putBoolean("key_is_webp_support", true);
                    }
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            f2.putInt("key_webp_retry_count", d + 1);
        }
        return g;
    }

    public static void loadBase64StringImageResource(Context context, ImageView imageView, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf("base64,");
            if (indexOf != -1) {
                byte[] b2 = com.xunmeng.pinduoduo.basekit.commonutil.a.b(com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m("base64,")));
                if (b2 != null && b2.length != 0) {
                    with(context).load(b2).signature(com.bumptech.glide.i.k.x(b2)).into(imageView);
                    return;
                }
                Logger.logW("Image.GlideUtils", "loadBase64StringImageResource Base64.decode failed, base64String:" + str, "0");
                return;
            }
            Logger.logW("Image.GlideUtils", "loadBase64StringImageResource isn't match, base64String:" + str, "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073x7", "0");
    }

    public static String modifyTencentYunWaterMark(String str, int i2) {
        try {
            if (!TextUtils.isEmpty(str) && i2 > 0) {
                String substring = str.substring(str.indexOf("image") + 6);
                int indexOf = substring.indexOf("/");
                if (indexOf != -1) {
                    substring = substring.substring(0, indexOf);
                }
                byte[] b2 = com.xunmeng.pinduoduo.basekit.commonutil.a.b(substring);
                if (b2 != null && b2.length > 1) {
                    String replace = str.replace(substring, com.bumptech.glide.i.k.d((new String(b2) + "?imageMogr2/thumbnail/!" + i2 + "p").getBytes(Charset.defaultCharset())));
                    if (replace.indexOf("dx/") != -1) {
                        int indexOf2 = replace.indexOf("dx/");
                        int indexOf3 = replace.indexOf("dy/");
                        String substring2 = replace.substring(indexOf2 + 3);
                        if (substring2.indexOf("/") != -1) {
                            substring2 = substring2.substring(0, substring2.indexOf("/"));
                        }
                        int a2 = (com.xunmeng.pinduoduo.basekit.commonutil.b.a(substring2) * i2) / 100;
                        String substring3 = replace.substring(indexOf3 + 3);
                        if (substring3.indexOf("/") != -1) {
                            substring3 = substring3.substring(0, substring3.indexOf("/"));
                        }
                        return replace.replace("dx/" + substring2, "dx/" + a2).replace("dy/" + substring3, "dy/" + ((com.xunmeng.pinduoduo.basekit.commonutil.b.a(substring3) * i2) / 100));
                    }
                    return replace;
                }
            }
            return com.pushsdk.a.d;
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073yj\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", e.toString(), Integer.valueOf(i2), str);
            return str;
        }
    }

    public static void preloadBase64StringImageResource(Context context, String str, int i2, int i3) {
        if (context != null && !TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf("base64,");
            if (indexOf != -1) {
                byte[] b2 = com.xunmeng.pinduoduo.basekit.commonutil.a.b(com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m("base64,")));
                if (b2 != null && b2.length != 0) {
                    with(context).load(b2).decodeDesiredSize(i2, i3).signature(com.bumptech.glide.i.k.x(b2)).preload();
                    return;
                }
                Logger.logW("Image.GlideUtils", "preloadBase64StringImageResource Base64.decode failed, base64String:" + str, "0");
                return;
            }
            Logger.logW("Image.GlideUtils", "preloadBase64StringImageResource isn't match, base64String:" + str, "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073x7", "0");
    }

    public static void preloadImageIntoMemoryCache(Context context, String str, String str2, int i2) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            HashMap<String, String> hashMap = m;
            if (hashMap.size() >= 20) {
                hashMap.clear();
            }
            try {
                Uri parse = Uri.parse(str);
                str = parse.getHost() + parse.getPath();
            } catch (Exception e) {
                Logger.logE("Image.GlideUtils", "preloadImageIntoMemoryCache occur e:" + e + ", cdnUrl:" + str, "0");
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(m, str, str2);
            if (i2 <= 0) {
                i2 = b() / 2;
            }
            with(context).load(str2).override(i2, i2).diskCacheStrategy(DiskCacheStrategy.NONE).preload();
        }
    }

    public static void preloadImageIntoMemoryCache(Context context, String str, byte[] bArr, int i2) {
        if (context != null && !TextUtils.isEmpty(str) && bArr != null && bArr.length != 0) {
            try {
                Uri parse = Uri.parse(str);
                str = parse.getHost() + parse.getPath();
            } catch (Exception e) {
                Logger.logE("Image.GlideUtils", "preloadImageIntoMemoryCache occur e:" + e + ", cdnUrl:" + str, "0");
            }
            if (i2 <= 0) {
                i2 = b() / 2;
            }
            String x = com.bumptech.glide.i.k.x(bArr);
            Map<String, String> map = n;
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 20) {
                map.clear();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, x);
            o.m(str, bArr);
            with(context).load(bArr).signature(x).override(i2, i2).childThreadPreload().preload();
            return;
        }
        Logger.logW("Image.GlideUtils", "preloadImageIntoMemoryCache return, cdnUrl:" + str, "0");
    }

    public static <T> Builder<T> with(Context context) {
        return new Builder<>(context);
    }

    public static <T> Builder<T> with(Fragment fragment) {
        return new Builder<>(fragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int a(int i2, String str) {
        try {
            return com.xunmeng.pinduoduo.glide.config.c.c().I(i2, str);
        } catch (Exception e) {
            Logger.logE("Image.GlideUtils", "QualityExperiment occur e: " + e, "0");
            return i2;
        }
    }

    private static int a(ImageCDNParams imageCDNParams, String str) {
        try {
            return com.xunmeng.pinduoduo.glide.config.c.c().H(imageCDNParams, str);
        } catch (Exception e) {
            Logger.logE("Image.GlideUtils", "QualityExperiment occur e: " + e, "0");
            return imageCDNParams.getQuality();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String a(String str, Builder builder) {
        boolean z;
        boolean z2;
        boolean b2 = b(str);
        if (!builder.r && b2) {
            return b(str, builder);
        }
        if (c(str)) {
            builder.diskCacheStrategy(DiskCacheStrategy.SOURCE);
            return str;
        } else if (!checkTencentyunOsUrl(str)) {
            return str;
        } else {
            StringBuilder sb = new StringBuilder(str);
            int i2 = builder.g;
            boolean z3 = false;
            if (builder.s != null) {
                builder.C = builder.s.getWidth();
                i2 = builder.s.getQuality();
                builder.g = a(builder.s, builder.T);
                z = true;
            } else {
                builder.g = a(builder.g, builder.T);
                z = false;
            }
            if (builder.k != null) {
                builder.k.t = i2;
                builder.k.u = builder.g;
                builder.k.bp = builder.C;
            }
            if (g.a().H() && !TextUtils.isEmpty(builder.v)) {
                z2 = a(builder);
            } else {
                z2 = false;
            }
            if (!TextUtils.isEmpty(builder.v) && !z2) {
                z3 = true;
            }
            if (builder.z) {
                if (!b2) {
                    sb.append("?");
                    sb.append("imageMogr2");
                }
                if (!z3 && isWebpSupport() && builder.p && e(str)) {
                    sb.append("/format/webp");
                }
                sb.append("/quality/");
                sb.append(builder.g);
                if (f && z) {
                    if (builder.C != -1) {
                        sb.append("/thumbnail/");
                        sb.append(builder.C);
                        sb.append(LivePlayUrlEntity.PLUS_SIGN);
                        sb.append("9999%3E");
                    } else if (builder.D != -1) {
                        sb.append("/thumbnail/");
                        sb.append("!");
                        sb.append(builder.D);
                        sb.append("p");
                    } else if (builder.A != -1 && builder.B != -1) {
                        sb.append("/crop/");
                        sb.append(builder.A);
                        sb.append(LivePlayUrlEntity.PLUS_SIGN);
                        sb.append(builder.B);
                    }
                } else if (builder.D != -1) {
                    sb.append("/thumbnail/");
                    sb.append("!");
                    sb.append(builder.D);
                    sb.append("p");
                } else if (builder.C != -1) {
                    sb.append("/thumbnail/");
                    sb.append(builder.C);
                    sb.append(LivePlayUrlEntity.PLUS_SIGN);
                } else if (builder.A != -1 && builder.B != -1) {
                    sb.append("/crop/");
                    sb.append(builder.A);
                    sb.append(LivePlayUrlEntity.PLUS_SIGN);
                    sb.append(builder.B);
                }
                if (builder.E != -1) {
                    sb.append("/blur/");
                    sb.append(builder.E);
                    sb.append(LivePlayUrlEntity.PLUS_SIGN);
                    sb.append(builder.F);
                }
            }
            if (z3) {
                if (builder.N < 400) {
                    Logger.logI("Image.GlideUtils", "modify watermark percent, loadId:" + builder.l + ", origin wmSize:" + builder.N + ", width:" + builder.C, "0");
                    builder.N = 400;
                }
                if (builder.C > 0) {
                    builder.v = modifyTencentYunWaterMark(builder.v, (builder.C * 100) / builder.N);
                }
                sb.append("|");
                sb.append(builder.v);
                if (isWebpSupport() && e(str)) {
                    sb.append("|");
                    sb.append("imageMogr2");
                    sb.append("/format/webp");
                }
                if (builder.k != null) {
                    builder.k.bo = true;
                }
            }
            return sb.toString();
        }
    }

    private static boolean a(String str) {
        URI uri;
        try {
            uri = URI.create(str);
        } catch (Exception e) {
            Logger.logE("Image.GlideUtils", "isFromComponentPackage URI.create occur e:" + e + ", url:" + str, "0");
            uri = null;
        }
        if (uri == null) {
            return false;
        }
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return com.xunmeng.pinduoduo.glide.e.a.j(host + path);
    }

    static /* synthetic */ int access$000() {
        return b();
    }

    static /* synthetic */ int access$500() {
        return a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context) {
        PdicDecoder pdicDecoder;
        long b2 = com.bumptech.glide.i.e.b();
        PdicDecoder pdicDecoder2 = new PdicDecoder();
        pdicDecoder2.a(context);
        if (pdicDecoder2.b()) {
            pdicDecoder = pdicDecoder2;
        } else {
            pdicDecoder = null;
        }
        Glide.setPdicDecoder(pdicDecoder);
        if (pdicDecoder2.b()) {
            Logger.logI("Image.GlideUtils", "init pdic decoder success, cost:" + com.bumptech.glide.i.e.c(b2), "0");
            return;
        }
        Logger.logI("Image.GlideUtils", "init pdic decoder failed, cost:" + com.bumptech.glide.i.e.c(b2), "0");
    }

    public static boolean checkTencentyunOsUrl(String str) {
        String c2;
        if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
            if (com.xunmeng.pinduoduo.glide.config.d.c().g()) {
                c2 = com.bumptech.glide.i.k.E(str);
            } else {
                c2 = com.xunmeng.basiccomponent.cdn.j.f.c(str);
            }
            return com.xunmeng.pinduoduo.glide.config.c.c().t(c2);
        }
        return false;
    }

    public static void clearMemory(Context context) {
        if (Glide.isSetup()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073wC", "0");
            Glide.get(context).clearMemory();
        }
    }

    public static void clearMemoryGray(Context context) {
        if (com.xunmeng.pinduoduo.glide.config.d.c().y()) {
            return;
        }
        clearMemory(context);
    }

    private static boolean d(String str) {
        if (!b(str) && !c(str)) {
            return false;
        }
        return true;
    }

    private static boolean e(String str) {
        if (com.xunmeng.pinduoduo.glide.util.b.a() && str.endsWith(".png")) {
            return false;
        }
        return true;
    }

    public static String getCropUrlForMicroMessenger(String str, int i2, int i3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (i2 > 0 && i3 > 0) {
            if (c(str)) {
                return str;
            }
            if (checkTencentyunOsUrl(str)) {
                StringBuilder sb = new StringBuilder(str);
                if (str.contains("imageMogr2")) {
                    if (!str.contains("/crop/")) {
                        sb.append("/quality/");
                        sb.append(60);
                        sb.append("/crop/");
                        sb.append(i2);
                        sb.append(LivePlayUrlEntity.PLUS_SIGN);
                        sb.append(i3);
                    }
                } else {
                    sb.append("?");
                    sb.append("imageMogr2");
                    sb.append("/quality/");
                    sb.append(60);
                    sb.append("/crop/");
                    sb.append(i2);
                    sb.append(LivePlayUrlEntity.PLUS_SIGN);
                    sb.append(i3);
                }
                return sb.toString();
            }
        } else {
            Logger.logW("Image.GlideUtils", "getCropUrlForMicroMessenger cropWidth:" + i2 + ", cropHeight:" + i3 + " invalid, url:" + str, "0");
        }
        return str;
    }

    public static String getForceSizeUrl(String str, int i2, int i3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (i2 > 0 && i3 > 0) {
            if (c(str)) {
                return str;
            }
            if (checkTencentyunOsUrl(str)) {
                StringBuilder sb = new StringBuilder(str);
                if (str.contains("imageMogr2")) {
                    if (!str.contains("/thumbnail/")) {
                        sb.append("/quality/");
                        sb.append(60);
                        sb.append("/thumbnail/");
                        sb.append(i2);
                        sb.append(LivePlayUrlEntity.PLUS_SIGN);
                        sb.append(i3);
                        sb.append("!");
                    }
                } else {
                    sb.append("?");
                    sb.append("imageMogr2");
                    sb.append("/format/webp");
                    sb.append("/quality/");
                    sb.append(60);
                    sb.append("/thumbnail/");
                    sb.append(i2);
                    sb.append(LivePlayUrlEntity.PLUS_SIGN);
                    sb.append(i3);
                    sb.append("!");
                }
                return sb.toString();
            }
        } else {
            Logger.logW("Image.GlideUtils", "getForceSizeUrl forceWidth:" + i2 + ", forceHeight:" + i3 + " invalid, url:" + str, "0");
        }
        return str;
    }

    public static List<com.bumptech.glide.a.a> getMemoryCacheInfoList(Context context, String str) {
        String str2;
        com.bumptech.glide.i.k.i();
        if (context != null && !TextUtils.isEmpty(str)) {
            if (!str.contains("watermark") && !str.contains("/blur/")) {
                try {
                    Uri parse = Uri.parse(str);
                    str2 = parse.getHost() + parse.getPath();
                } catch (Exception e) {
                    Logger.logE("Image.GlideUtils", "getMemoryCacheInfoList e:" + e + ", imageUrl:" + str, "0");
                    str2 = str;
                }
                if (TextUtils.isEmpty(str2)) {
                    Logger.logW("Image.GlideUtils", "getMemoryCacheInfoList urlHostPath illegality, imageUrl:" + str, "0");
                    return new ArrayList();
                }
                return Glide.get(context).getMemoryCacheInfoList(str2);
            }
            Logger.logW("Image.GlideUtils", "getMemoryCacheInfoList not satisfied for watermark or blur, imageUrl:" + str, "0");
            return new ArrayList();
        }
        Logger.logW("Image.GlideUtils", "getMemoryCacheInfoList context or imageUrl illegality, imageUrl:" + str, "0");
        return new ArrayList();
    }

    @Deprecated
    public static List<com.bumptech.glide.a.a> getMemoryCacheInfoList(Context context, String str, int i2) {
        return getMemoryCacheInfoList(context, str);
    }

    @Deprecated
    public static String getTencentYunWaterMarkUrl(String str, int i2, int i3, int i4, String str2) {
        if (!TextUtils.isEmpty(str) && !d(str)) {
            boolean z = !TextUtils.isEmpty(str2);
            StringBuilder sb = new StringBuilder(str);
            sb.append("?");
            sb.append("imageMogr2");
            if (!z && isWebpSupport() && e(str)) {
                sb.append("/format/webp");
            }
            sb.append("/quality/");
            sb.append(com.xunmeng.pinduoduo.glide.util.c.a(i3, true));
            if (i2 > 0) {
                sb.append("/thumbnail/");
                sb.append(com.xunmeng.pinduoduo.glide.util.e.a(i2));
                sb.append(LivePlayUrlEntity.PLUS_SIGN);
            }
            if (z) {
                sb.append("|");
                sb.append(str2);
                if (isWebpSupport() && e(str)) {
                    sb.append("|");
                    sb.append("imageMogr2");
                    sb.append("/format/webp");
                }
            }
            return sb.toString();
        }
        return str;
    }

    @Deprecated
    public static String getWebpSupportUrl(String str, String str2, int i2, int i3) {
        if (!TextUtils.isEmpty(str) && !d(str) && checkTencentyunOsUrl(str)) {
            StringBuilder sb = new StringBuilder(str);
            if (!str.endsWith("?")) {
                sb.append("?");
            }
            sb.append("imageMogr2");
            if (isWebpSupport() && e(str)) {
                sb.append("/format/webp");
            }
            sb.append("/quality/");
            sb.append(com.xunmeng.pinduoduo.glide.util.c.a(i3, true));
            if (i2 != -1) {
                sb.append("/thumbnail/");
                sb.append(i2);
                sb.append(LivePlayUrlEntity.PLUS_SIGN);
            }
            if (f) {
                sb.append("9999%3E");
            }
            return sb.toString();
        }
        return str;
    }

    public static int[] getWidthAndQuality(int i2) {
        int sizeSmall;
        int sizeMedium;
        int sizeLarge;
        int smallSizeQuality;
        int mediumSizeQuality;
        int largeSizeQuality;
        int b2 = b();
        if (b2 >= 1080) {
            sizeSmall = GlideOptimizeParams.getInstance().getSizeSmallWide();
            sizeMedium = GlideOptimizeParams.getInstance().getSizeMediumWide();
            sizeLarge = GlideOptimizeParams.getInstance().getSizeLargeWide();
            smallSizeQuality = GlideOptimizeParams.getInstance().getSmallSizeQualityWide();
            mediumSizeQuality = GlideOptimizeParams.getInstance().getMediumSizeQualityWide();
            largeSizeQuality = GlideOptimizeParams.getInstance().getLargeSizeQualityWide();
        } else {
            sizeSmall = GlideOptimizeParams.getInstance().getSizeSmall();
            sizeMedium = GlideOptimizeParams.getInstance().getSizeMedium();
            sizeLarge = GlideOptimizeParams.getInstance().getSizeLarge();
            smallSizeQuality = GlideOptimizeParams.getInstance().getSmallSizeQuality();
            mediumSizeQuality = GlideOptimizeParams.getInstance().getMediumSizeQuality();
            largeSizeQuality = GlideOptimizeParams.getInstance().getLargeSizeQuality();
        }
        double d = i2 / b2;
        double d2 = 0.33333334f;
        double d3 = 0.16666666f;
        double split1 = GlideOptimizeParams.getInstance().getSplit1();
        Double.isNaN(d3);
        Double.isNaN(d2);
        if (d > d2 + (d3 * split1)) {
            double d4 = 0.5f;
            double d5 = 0.5f;
            double split2 = GlideOptimizeParams.getInstance().getSplit2();
            Double.isNaN(d5);
            Double.isNaN(d4);
            if (d <= d4 + (d5 * split2)) {
                sizeSmall = sizeMedium;
                smallSizeQuality = mediumSizeQuality;
            } else {
                sizeSmall = sizeLarge;
                smallSizeQuality = largeSizeQuality;
            }
        }
        if (smallSizeQuality >= 80) {
            smallSizeQuality = 70;
        }
        if (sizeSmall == 240) {
            smallSizeQuality = 60;
        }
        return new int[]{sizeSmall, smallSizeQuality};
    }

    public static com.bumptech.glide.a.a isInMemoryCache(Context context, String str) {
        String str2;
        byte[] l2;
        com.bumptech.glide.i.k.i();
        if (TextUtils.isEmpty(str)) {
            Logger.logW("Image.GlideUtils", "isInMemoryCache not satisfied for empty, imageUrl:" + str, "0");
            return new com.bumptech.glide.a.a(false);
        } else if (!str.contains("watermark") && !str.contains("/blur/")) {
            try {
                Uri parse = Uri.parse(str);
                str2 = parse.getHost() + parse.getPath();
            } catch (Exception e) {
                Logger.logE("Image.GlideUtils", "isInMemoryCache occur e:" + e + ", url:" + str, "0");
                str2 = str;
            }
            if (context != null && !TextUtils.isEmpty(str2)) {
                String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(n, str2);
                if (!TextUtils.isEmpty(str3)) {
                    com.bumptech.glide.a.a memoryCacheInfo = Glide.get(context).getMemoryCacheInfo(str3, true, false);
                    if (memoryCacheInfo.a() && (l2 = o.l(str2)) != null && l2.length > 0) {
                        memoryCacheInfo.g(l2);
                    }
                    return memoryCacheInfo;
                }
                String str4 = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(m, str2);
                if (!TextUtils.isEmpty(str4)) {
                    return Glide.get(context).getMemoryCacheInfo(str4, false, false);
                }
                return Glide.get(context).getMemoryCacheInfo(str2, false, false);
            }
            Logger.logW("Image.GlideUtils", "isInMemoryCache context or urlHostPath illegality, imageUrl:" + str, "0");
            return new com.bumptech.glide.a.a(false);
        } else {
            Logger.logW("Image.GlideUtils", "isInMemoryCache not satisfied for watermark or blur, imageUrl:" + str, "0");
            return new com.bumptech.glide.a.a(false);
        }
    }

    public static void trimMemory(Context context, int i2) {
        if (Glide.isSetup()) {
            Logger.logW("Image.GlideUtils", "trimMemory, level:" + i2, "0");
            Glide.get(context).trimMemory(i2);
        }
    }

    public static void tryToLoadImageFromMemoryCache(Context context, final ImageView imageView, final String str, String str2, final a aVar) {
        boolean z;
        com.bumptech.glide.i.k.i();
        if (context != null && !TextUtils.isEmpty(str)) {
            final com.bumptech.glide.a.a isInMemoryCache = isInMemoryCache(context, str);
            if (isInMemoryCache.a() && !TextUtils.isEmpty(str2)) {
                z = com.xunmeng.pinduoduo.aop_defensor.l.R(str2, isInMemoryCache.d());
            } else {
                z = true;
            }
            final Builder<String> with = with(context);
            if (z && aVar != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073x9", "0");
                aVar.a(with, str);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073xa", "0");
                with.override(isInMemoryCache.b(), isInMemoryCache.c()).load(isInMemoryCache.e()).listener(new Listener() { // from class: com.xunmeng.pinduoduo.glide.GlideUtils.3
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                        a aVar2 = a.this;
                        if (aVar2 != null) {
                            aVar2.a(with, str);
                            return false;
                        }
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                        if ((obj instanceof j) && a.this != null) {
                            Bitmap c2 = ((j) obj).c();
                            if (c2 != null) {
                                a.this.b(imageView, c2.copy(Bitmap.Config.ARGB_8888, true), isInMemoryCache.e());
                            } else {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073x6", "0");
                                a.this.a(with, str);
                                with.diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
                            }
                        }
                        return true;
                    }
                }).transform(new com.xunmeng.pinduoduo.glide.g.b(isInMemoryCache.d()));
            }
            with.diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073x7", "0");
    }

    public static void clear(View view) {
        Glide.clear(view);
    }
}
