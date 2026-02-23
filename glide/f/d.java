package com.xunmeng.pinduoduo.glide.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.bumptech.glide.b.a;
import com.bumptech.glide.i.e;
import com.bumptech.glide.i.k;
import com.xunmeng.basiccomponent.cdn.b;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static d m;

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Bitmap> f15560a;
    public final Map<String, b> b;
    private com.bumptech.glide.b.a n;
    private final List<com.xunmeng.pinduoduo.glide.f.b> o;
    private final AtomicInteger p;
    private com.xunmeng.basiccomponent.cdn.b q;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static final d f15561a = new d();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class b extends FutureTask<Bitmap> {
        public b(final c cVar) {
            super(new Callable<Bitmap>() { // from class: com.xunmeng.pinduoduo.glide.f.d.b.1
                @Override // java.util.concurrent.Callable
                /* renamed from: c */
                public Bitmap call() throws Exception {
                    char c;
                    long b = e.b();
                    String str = cVar.b;
                    try {
                        if (d.this.e(NewBaseApplication.getContext(), cVar)) {
                            Bitmap bitmap = (Bitmap) l.h(d.this.f15560a, str);
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073xM\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(e.c(b)), cVar);
                            d.this.b.remove(str);
                            return bitmap;
                        }
                        com.xunmeng.basiccomponent.cdn.f.e eVar = new com.xunmeng.basiccomponent.cdn.f.e();
                        eVar.f2331a = cVar.f15559a;
                        Bitmap bitmap2 = null;
                        byte[] b2 = d.this.i().l(str, eVar).b();
                        if (b2 != null && b2.length > 0) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(b2, 0, b2.length, options);
                            if (decodeByteArray != null) {
                                d.this.f15560a.put(str, decodeByteArray);
                            }
                            c = 0;
                            try {
                                d.this.l(NewBaseApplication.getContext(), cVar.f15559a, str, b2);
                                bitmap2 = decodeByteArray;
                            } catch (Throwable th) {
                                th = th;
                                Object[] objArr = new Object[2];
                                objArr[c] = Long.valueOf(e.c(b));
                                objArr[1] = cVar;
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00073xM\u0005\u0007%d\u0005\u0007%s", "0", objArr);
                                d.this.b.remove(str);
                                throw th;
                            }
                        } else {
                            c = 0;
                        }
                        Object[] objArr2 = new Object[2];
                        objArr2[c] = Long.valueOf(e.c(b));
                        objArr2[1] = cVar;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073xM\u0005\u0007%d\u0005\u0007%s", "0", objArr2);
                        d.this.b.remove(str);
                        return bitmap2;
                    } catch (Throwable th2) {
                        th = th2;
                        c = 0;
                    }
                }
            });
        }
    }

    private synchronized com.bumptech.glide.b.a t(Context context) throws IOException {
        if (this.n == null) {
            File cacheDir = context.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            File file = new File(cacheDir, "watermark_image_disk_cache");
            if (!com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.glide.localwatermark.d_1#a") && (!l.G(file) || !file.isDirectory())) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073y9", "0");
                return null;
            }
            this.n = com.bumptech.glide.b.a.f(file, 5242880L);
        }
        return this.n;
    }

    private boolean u(File file, byte[] bArr) {
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            bufferedOutputStream.write(bArr, 0, bArr.length);
            bufferedOutputStream.close();
            return true;
        } catch (IOException e) {
            Logger.logW("Image.WatermarkManager", "Failed to writeByteDataToFile e:" + e, "0");
            return false;
        }
    }

    private File v(Context context, long j, String str) {
        a.d i;
        try {
            String x = k.x(str.getBytes());
            com.bumptech.glide.b.a t = t(context);
            if (t == null || (i = t.i(x, j, null)) == null) {
                return null;
            }
            return i.b();
        } catch (Exception unused) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073yu\u0005\u0007%s", "0", w(j, str));
            return null;
        }
    }

    private String w(long j, String str) {
        return h.h("loadId:%d, watermarkUrl:%s", Long.valueOf(j), str);
    }

    public synchronized b h(c cVar) {
        b bVar;
        bVar = (b) l.h(this.b, cVar.b);
        if (bVar == null) {
            bVar = new b(cVar);
            l.I(this.b, cVar.b, bVar);
            ThreadPool.getInstance().ioTask(ThreadBiz.Image, "WatermarkManager#decode", bVar);
        }
        return bVar;
    }

    public static d c() {
        if (m == null) {
            m = a.f15561a;
        }
        return m;
    }

    private com.xunmeng.pinduoduo.glide.f.b r(String str, int i, int i2) {
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.glide.f.b bVar = (com.xunmeng.pinduoduo.glide.f.b) V.next();
            int i3 = bVar.f15558a;
            int i4 = bVar.b;
            if (i == i3 && i2 == i4 && l.R(bVar.c, str)) {
                return bVar;
            }
        }
        return null;
    }

    private void s(String str, int i, int i2, Bitmap bitmap) {
        com.xunmeng.pinduoduo.glide.f.b bVar = new com.xunmeng.pinduoduo.glide.f.b();
        bVar.f15558a = i;
        bVar.b = i2;
        bVar.c = str;
        bVar.d = bitmap;
        this.o.add(bVar);
    }

    public c d(String str, com.bumptech.glide.load.b.b bVar) {
        if (!str.contains("watermark/1/blogo/2/image/") || !str.contains("/_client/palm") || this.p.get() >= 5) {
            return null;
        }
        c cVar = new c();
        if (bVar != null) {
            cVar.f15559a = bVar.e;
        }
        cVar.d = bVar;
        cVar.e = str;
        String replace = str.replace("watermark/1/blogo/2/image/", com.pushsdk.a.d);
        int indexOf = replace.indexOf("/");
        if (indexOf != -1) {
            String b2 = i.b(replace, 0, indexOf);
            if (replace.contains("gravity/south")) {
                cVar.c = "south";
            } else if (replace.contains("gravity/north")) {
                cVar.c = "north";
            }
            byte[] e = k.e(b2);
            if (e != null && e.length > 1) {
                cVar.b = new String(e);
                if (!cVar.b.startsWith("http")) {
                    return null;
                }
                return cVar;
            }
        }
        return null;
    }

    public boolean e(Context context, c cVar) {
        String str = cVar.b;
        long j = cVar.f15559a;
        if (l.h(this.f15560a, str) != null) {
            return true;
        }
        File v = v(context, j, str);
        if (v != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap decodeFile = BitmapFactory.decodeFile(v.getAbsolutePath(), options);
            if (decodeFile != null) {
                l.I(this.f15560a, str, decodeFile);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073xU\u0005\u0007%s", "0", w(j, str));
                return true;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073xV\u0005\u0007%s", "0", w(j, str));
        }
        return false;
    }

    public boolean f(String str) {
        if (l.h(this.f15560a, str) != null) {
            return true;
        }
        return false;
    }

    public Bitmap g(Bitmap bitmap, c cVar) throws Exception {
        Bitmap bitmap2;
        Bitmap bitmap3;
        String str = cVar.b;
        if (f(str)) {
            bitmap2 = (Bitmap) l.h(this.f15560a, str);
        } else {
            bitmap2 = h(cVar).get(3L, TimeUnit.SECONDS);
        }
        if (bitmap2 != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int width2 = bitmap2.getWidth();
            int height2 = bitmap2.getHeight();
            Paint paint = new Paint(6);
            Canvas canvas = new Canvas(bitmap);
            if (width == width2) {
                if ("south".equals(cVar.c)) {
                    canvas.drawBitmap(bitmap2, 0.0f, height - height2, paint);
                } else {
                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
                }
            } else {
                float f = width2;
                float f2 = (width * 1.0f) / f;
                int i = (int) (f * f2);
                int i2 = (int) (height2 * f2);
                com.xunmeng.pinduoduo.glide.f.b r = r(str, i, i2);
                if (r != null) {
                    bitmap3 = r.d;
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(createBitmap);
                    Matrix matrix = new Matrix();
                    matrix.setScale(f2, f2);
                    canvas2.drawBitmap(bitmap2, matrix, paint);
                    s(str, i, i2, createBitmap);
                    bitmap3 = createBitmap;
                }
                if ("south".equals(cVar.c)) {
                    canvas.drawBitmap(bitmap3, 0.0f, height - i2, paint);
                } else {
                    canvas.drawBitmap(bitmap3, 0.0f, 0.0f, paint);
                }
            }
            return bitmap;
        }
        throw new IllegalStateException("watermarkBitmap is null");
    }

    public com.xunmeng.basiccomponent.cdn.b i() {
        if (this.q == null) {
            this.q = new b.a().g(NewBaseApplication.getContext()).h("image").k(new com.xunmeng.pinduoduo.glide.a.d()).i(com.xunmeng.pinduoduo.glide.e.a.e()).j(new com.xunmeng.pinduoduo.glide.a.c()).l(com.xunmeng.pinduoduo.glide.config.d.c().a()).m();
        }
        return this.q;
    }

    public void j() {
        this.p.set(0);
    }

    public void k() {
        this.p.incrementAndGet();
    }

    public void l(Context context, long j, String str, byte[] bArr) {
        try {
            String x = k.x(str.getBytes());
            com.bumptech.glide.b.a t = t(context);
            if (t == null) {
                return;
            }
            a.b j2 = t.j(x);
            if (j2 != null) {
                if (u(j2.d(), bArr)) {
                    j2.e();
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00073ya\u0005\u0007%s", "0", w(j, str));
                }
                j2.h(j, null);
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073yb\u0005\u0007%s", "0", w(j, str));
        } catch (Exception unused) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073yc\u0005\u0007%s", "0", w(j, str));
        }
    }

    private d() {
        this.f15560a = new ConcurrentHashMap();
        this.o = new CopyOnWriteArrayList();
        this.b = new ConcurrentHashMap();
        this.p = new AtomicInteger(0);
    }
}
