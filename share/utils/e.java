package com.xunmeng.pinduoduo.share.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.share.ah;
import com.xunmeng.pinduoduo.share.aw;
import com.xunmeng.pinduoduo.share.utils.ac;
import com.xunmeng.pinduoduo.share.x;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static byte[] b(Context context, String str, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074SD\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(i));
        byte[] bArr = null;
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074SM", "0");
            return null;
        }
        if (i <= 0) {
            i = 32768;
        }
        r.a(context);
        byte[] A = A(str);
        if (A == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074SN", "0");
            A = com.xunmeng.pinduoduo.basekit.util.d.i(NewBaseApplication.getContext());
        } else if (A.length > i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074SO", "0");
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(A, 0, A.length);
            if (decodeByteArray != null && !decodeByteArray.isRecycled()) {
                bArr = com.xunmeng.pinduoduo.basekit.util.d.h(decodeByteArray, i);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Te", "0");
            }
            A = bArr;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Tf", "0");
        }
        r.b();
        return A;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0082: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:25:0x0082 */
    private static byte[] A(String str) {
        FileInputStream fileInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Closeable closeable;
        Logger.logI("AppShare.ShareImageHelper", "getImageBytes invoked, url=" + str, "0");
        long currentTimeMillis = System.currentTimeMillis();
        Closeable closeable2 = null;
        byte[] bArr = null;
        closeable2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(GlideUtils.with(NewBaseApplication.getContext()).load(str).downloadOnly());
            } catch (Exception e) {
                e = e;
                fileInputStream = null;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
            }
            try {
                byte[] bArr2 = new byte[4096];
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = fileInputStream.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    } catch (Exception e2) {
                        e = e2;
                        Logger.e("AppShare.ShareImageHelper", e);
                        com.aimi.android.common.util.g.d(byteArrayOutputStream);
                        com.aimi.android.common.util.g.d(fileInputStream);
                        Logger.logI("AppShare.ShareImageHelper", "getImageByte consumes " + (System.currentTimeMillis() - currentTimeMillis) + "ms", "0");
                        return bArr;
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Exception e3) {
                e = e3;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                com.aimi.android.common.util.g.d(closeable2);
                com.aimi.android.common.util.g.d(fileInputStream);
                throw th;
            }
            com.aimi.android.common.util.g.d(byteArrayOutputStream);
            com.aimi.android.common.util.g.d(fileInputStream);
            Logger.logI("AppShare.ShareImageHelper", "getImageByte consumes " + (System.currentTimeMillis() - currentTimeMillis) + "ms", "0");
            return bArr;
        } catch (Throwable th3) {
            th = th3;
            closeable2 = closeable;
        }
    }

    private static byte[] C(Bitmap bitmap, long j) {
        if (bitmap != null && !bitmap.isRecycled()) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 100;
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            while (i > 0 && byteArrayOutputStream.toByteArray().length > j) {
                byteArrayOutputStream.reset();
                i -= 5;
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return byteArrayOutputStream.toByteArray();
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vn", "0");
        return null;
    }

    public static void c(Context context, com.xunmeng.pinduoduo.share.b.a aVar, final aw.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ts", "0");
        r.a(context);
        t(context, aVar, new aw.b(bVar) { // from class: com.xunmeng.pinduoduo.share.utils.f
            private final aw.b b;

            @Override // com.xunmeng.pinduoduo.share.aw.b
            public void a(Bitmap bitmap, String str) {
                e.q(this.b, bitmap, str);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = bVar;
            }
        });
    }

    public static void d(Context context, com.xunmeng.pinduoduo.share.b.a aVar, x.a aVar2) {
        int u;
        ah ahVar = aVar.W;
        if (ahVar == null) {
            aVar2.a(null);
            return;
        }
        com.xunmeng.pinduoduo.share.f.a y = y(ahVar);
        final List<String> c = y.c();
        List<Integer> a2 = y.a();
        List<aw> e = y.e();
        List<Map<aw.a, byte[]>> g = y.g();
        long currentTimeMillis = System.currentTimeMillis();
        int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(a2);
        if (u2 > 0) {
            final CountDownLatch countDownLatch = new CountDownLatch(u2);
            for (int i = 0; i < u2; i++) {
                final int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, i));
                ah ahVar2 = new ah();
                ahVar2.f20708a = ahVar.f20708a;
                ahVar2.b = ahVar.b;
                ahVar2.c = ahVar.c;
                ahVar2.d = ahVar.d;
                ahVar2.e = ahVar.e;
                ahVar2.f = (aw) com.xunmeng.pinduoduo.aop_defensor.l.y(e, i);
                x(context, ahVar2, (Map) com.xunmeng.pinduoduo.aop_defensor.l.y(g, i), true, new aw.b(countDownLatch, b, c) { // from class: com.xunmeng.pinduoduo.share.utils.m
                    private final CountDownLatch b;
                    private final int c;
                    private final List d;

                    @Override // com.xunmeng.pinduoduo.share.aw.b
                    public void a(Bitmap bitmap, String str) {
                        e.j(this.b, this.c, this.d, bitmap, str);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = countDownLatch;
                        this.c = b;
                        this.d = c;
                    }
                });
            }
            try {
                countDownLatch.await();
            } catch (Exception unused) {
            }
        }
        Logger.logI("AppShare.ShareImageHelper", "generateMultiImage consume:" + (System.currentTimeMillis() - currentTimeMillis), "0");
        if (ahVar.g == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(ahVar.g);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(c) != u) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ve\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(c)), Integer.valueOf(u));
            c.clear();
        }
        if (aVar2 != null) {
            aVar2.a(c);
        }
    }

    public static Map<aw.a, byte[]> e(List<aw.a> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            aw.a aVar = (aw.a) V.next();
            String str = aVar.f20719a;
            String o = aVar.o();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("image", str)) {
                byte[] bArr = null;
                if (!TextUtils.isEmpty(o)) {
                    if (o.startsWith("http")) {
                        bArr = A(o);
                    } else if (o.startsWith("data:")) {
                        int indexOf = o.indexOf("base64,");
                        if (indexOf != -1) {
                            o = com.xunmeng.pinduoduo.aop_defensor.i.a(o, indexOf + 7);
                        }
                        bArr = com.xunmeng.pinduoduo.basekit.commonutil.a.b(o);
                    }
                }
                if (bArr != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, aVar, bArr);
                }
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(Context context, ah ahVar, aw.b bVar) {
        new BigImageView(context, ahVar, a(context, ahVar.c), s(ahVar.e), e(ahVar.f.d), true, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p(aw.b bVar, com.xunmeng.pinduoduo.share.b.a aVar, Bitmap bitmap, String str) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("IMAGE_PH_CIPHER", aVar.Q)) {
                return;
            }
            bVar.a(bitmap, str);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074VM", "0");
        bVar.a(null, null);
    }

    private static byte[] s(String str) {
        Logger.logI("AppShare.ShareImageHelper", "getShareImage invoked, imageUrl=" + str, "0");
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Tq", "0");
            return null;
        }
        byte[] A = A(str);
        if (A == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Tr", "0");
            return com.xunmeng.pinduoduo.basekit.util.d.i(NewBaseApplication.getContext());
        }
        return A;
    }

    private static void t(Context context, final com.xunmeng.pinduoduo.share.b.a aVar, final aw.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074TX", "0");
        aw.b bVar2 = new aw.b(bVar, aVar) { // from class: com.xunmeng.pinduoduo.share.utils.g
            private final aw.b b;
            private final com.xunmeng.pinduoduo.share.b.a c;

            @Override // com.xunmeng.pinduoduo.share.aw.b
            public void a(Bitmap bitmap, String str) {
                e.p(this.b, this.c, bitmap, str);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = bVar;
                this.c = aVar;
            }
        };
        if (1 == aVar.X) {
            v(context, aVar.q, aVar.p, bVar2);
        } else if (aVar.X == 0) {
            u(context, aVar.W, bVar2);
        } else if (2 == aVar.X) {
            w(context, aVar, bVar2);
        } else {
            bVar2.a(null, null);
        }
    }

    private static void u(final Context context, final ah ahVar, final aw.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074U8", "0");
        if (ahVar != null && ahVar.f != null) {
            ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "ShareImageHelper#processOption", new Runnable(context, ahVar, bVar) { // from class: com.xunmeng.pinduoduo.share.utils.j

                /* renamed from: a  reason: collision with root package name */
                private final Context f20777a;
                private final ah b;
                private final aw.b c;

                @Override // java.lang.Runnable
                public void run() {
                    e.o(this.f20777a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20777a = context;
                    this.b = ahVar;
                    this.c = bVar;
                }
            });
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074U9", "0");
        bVar.a(null, null);
    }

    private static void v(Context context, Bitmap bitmap, String str, final aw.b bVar) {
        Logger.logI("AppShare.ShareImageHelper", "process invoked, imageUrl=" + str, "0");
        if (bitmap != null && !bitmap.isRecycled()) {
            bVar.a(bitmap, null);
        } else if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074UA", "0");
            bVar.a(null, null);
        } else {
            f(context, str, new com.xunmeng.pinduoduo.share.aa(bVar) { // from class: com.xunmeng.pinduoduo.share.utils.k
                private final aw.b b;

                @Override // com.xunmeng.pinduoduo.share.aa
                public void a(Object obj) {
                    e.B((Bitmap) obj, 1048576L, new com.xunmeng.pinduoduo.share.aa(this.b) { // from class: com.xunmeng.pinduoduo.share.utils.h
                        private final aw.b b;

                        @Override // com.xunmeng.pinduoduo.share.aa
                        public void a(Object obj2) {
                            this.b.a((Bitmap) obj2, null);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = bVar;
                }
            });
        }
    }

    private static void w(Context context, com.xunmeng.pinduoduo.share.b.a aVar, final aw.b bVar) {
        com.xunmeng.pinduoduo.share.d.h iVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074UK", "0");
        try {
            JSONObject jSONObject = new JSONObject(aVar.t);
            String optString = jSONObject.optString("template");
            if ("goods_detail".equals(optString)) {
                iVar = new com.xunmeng.pinduoduo.share.d.b(context);
            } else if ("image_qr".equals(optString)) {
                iVar = new com.xunmeng.pinduoduo.share.d.j(context);
            } else if ("plain".equals(optString)) {
                iVar = new com.xunmeng.pinduoduo.share.d.i(context);
            } else {
                bVar.a(null, null);
                return;
            }
            iVar.a(aVar, jSONObject, new com.xunmeng.pinduoduo.share.aa(bVar) { // from class: com.xunmeng.pinduoduo.share.utils.l
                private final aw.b b;

                @Override // com.xunmeng.pinduoduo.share.aa
                public void a(Object obj) {
                    e.B((Bitmap) obj, 1048576L, new com.xunmeng.pinduoduo.share.aa(this.b) { // from class: com.xunmeng.pinduoduo.share.utils.q
                        private final aw.b b;

                        @Override // com.xunmeng.pinduoduo.share.aa
                        public void a(Object obj2) {
                            this.b.a((Bitmap) obj2, null);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = bVar;
                }
            });
        } catch (Exception e) {
            Logger.e("AppShare.ShareImageHelper", e);
            bVar.a(null, null);
        }
    }

    private static void x(Context context, ah ahVar, Map<aw.a, byte[]> map, boolean z, aw.b bVar) {
        if (ahVar != null && ahVar.f != null) {
            new BigImageView(context, ahVar, a(context, ahVar.c), s(ahVar.e), map, z, bVar);
        } else {
            bVar.a(null, null);
        }
    }

    private static String z(String str) {
        String fileExtensionFromUrl;
        if (!str.startsWith("http") && !str.startsWith("amcomponent://")) {
            if (str.startsWith("data:")) {
                int indexOf = str.indexOf(";");
                if (indexOf != -1) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
                }
                int indexOf2 = str.indexOf("/");
                if (indexOf2 != -1) {
                    fileExtensionFromUrl = com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf2 + 1);
                }
            }
            fileExtensionFromUrl = "png";
        } else {
            fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        }
        return "." + fileExtensionFromUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void B(final Bitmap bitmap, final long j, final com.xunmeng.pinduoduo.share.aa<Bitmap> aaVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "ShareImageHelper#compressImageBySize1", new Runnable(bitmap, j, aaVar) { // from class: com.xunmeng.pinduoduo.share.utils.o

            /* renamed from: a  reason: collision with root package name */
            private final Bitmap f20779a;
            private final long b;
            private final com.xunmeng.pinduoduo.share.aa c;

            @Override // java.lang.Runnable
            public void run() {
                e.g(this.f20779a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20779a = bitmap;
                this.b = j;
                this.c = aaVar;
            }
        });
    }

    public static byte[] a(Context context, String str) {
        return b(context, str, 32768);
    }

    public static void f(final Context context, final String str, final com.xunmeng.pinduoduo.share.aa<Bitmap> aaVar) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("ShareImageHelper#getImageBitmap", new Runnable(context, str, aaVar) { // from class: com.xunmeng.pinduoduo.share.utils.n

            /* renamed from: a  reason: collision with root package name */
            private final Context f20778a;
            private final String b;
            private final com.xunmeng.pinduoduo.share.aa c;

            @Override // java.lang.Runnable
            public void run() {
                e.i(this.f20778a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20778a = context;
                this.b = str;
                this.c = aaVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Bitmap bitmap, long j, final com.xunmeng.pinduoduo.share.aa aaVar) {
        final Bitmap bitmap2;
        byte[] C = C(bitmap, j);
        if (C != null && C.length > 0) {
            bitmap2 = BitmapFactory.decodeByteArray(C, 0, C.length);
        } else {
            bitmap2 = null;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("ShareImageHelper#compressImageBySize2", new Runnable(aaVar, bitmap2) { // from class: com.xunmeng.pinduoduo.share.utils.p

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.share.aa f20780a;
            private final Bitmap b;

            @Override // java.lang.Runnable
            public void run() {
                this.f20780a.a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20780a = aaVar;
                this.b = bitmap2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(Context context, final String str, final com.xunmeng.pinduoduo.share.aa aaVar) {
        try {
            GlideUtils.with(context).load(str).asBitmap().memoryCache(false).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.share.utils.e.1
                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: c */
                public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        aaVar.a(bitmap);
                        return;
                    }
                    Logger.logE("AppShare.ShareImageHelper", "[getBigImage] resource isRecycled, url=" + str, "0");
                    aaVar.a(null);
                }

                @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    ac.a.a().b(30600).c("AppShare.ShareImageHelper", "getBigImage.onLoadFailed").f(BaseFragment.EXTRA_KEY_PUSH_URL, str).f("stack", Log.getStackTraceString(exc)).g();
                    aaVar.a(null);
                }
            });
        } catch (Throwable th) {
            Logger.e("AppShare.ShareImageHelper", th);
            ac.a.a().b(30600).c("AppShare.ShareImageHelper", "getBigImage.catch").f(BaseFragment.EXTRA_KEY_PUSH_URL, str).f("stack", Log.getStackTraceString(th)).g();
            aaVar.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(CountDownLatch countDownLatch, int i, List list, Bitmap bitmap, String str) {
        countDownLatch.countDown();
        if (bitmap != null && str != null) {
            if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                list.add(str);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.C(list, i, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void q(final aw.b bVar, final Bitmap bitmap, String str) {
        r.b();
        v.g(bitmap, new com.xunmeng.pinduoduo.share.a.c(bVar, bitmap) { // from class: com.xunmeng.pinduoduo.share.utils.i
            private final aw.b b;
            private final Bitmap c;

            @Override // com.xunmeng.pinduoduo.share.a.c
            public void a(Object obj) {
                this.b.a(this.c, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = bVar;
                this.c = bitmap;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0172 A[LOOP:0: B:7:0x0036->B:47:0x0172, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017a A[EDGE_INSN: B:51:0x017a->B:49:0x017a ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xunmeng.pinduoduo.share.f.a y(com.xunmeng.pinduoduo.share.ah r18) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.share.utils.e.y(com.xunmeng.pinduoduo.share.ah):com.xunmeng.pinduoduo.share.f.a");
    }
}
