package com.xunmeng.pinduoduo.mall.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.ImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.mall.c.u;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.concurrent.Callable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.c.u$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends EmptyTarget<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17451a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        AnonymousClass1(Context context, int i, a aVar) {
            this.f17451a = context;
            this.b = i;
            this.c = aVar;
        }

        @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
        /* renamed from: d */
        public void onResourceReady(final Bitmap bitmap) {
            ThreadBiz threadBiz = ThreadBiz.Mall;
            final Context context = this.f17451a;
            final int i = this.b;
            com.xunmeng.pinduoduo.bolts.b f = com.xunmeng.pinduoduo.bolts.b.f(threadBiz, "MallBitmapUtils#createHeadDecorationBitmap", new Callable(bitmap, context, i) { // from class: com.xunmeng.pinduoduo.mall.c.v

                /* renamed from: a  reason: collision with root package name */
                private final Bitmap f17454a;
                private final Context b;
                private final int c;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return u.AnonymousClass1.f(this.f17454a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17454a = bitmap;
                    this.b = context;
                    this.c = i;
                }
            });
            final a aVar = this.c;
            f.g("CreateHeadDecorationBitmap", new com.xunmeng.pinduoduo.bolts.j(aVar) { // from class: com.xunmeng.pinduoduo.mall.c.w
                private final u.a b;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                    return u.AnonymousClass1.e(this.b, bVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Object e(a aVar, com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
            if (bVar.k()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073TI", "0");
                return null;
            }
            Bitmap bitmap = (Bitmap) bVar.l();
            if (bitmap == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073TJ", "0");
                return null;
            }
            if (aVar != null) {
                aVar.a(bitmap);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Bitmap f(Bitmap bitmap, Context context, int i) throws Exception {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int displayWidth = ScreenUtil.getDisplayWidth(context);
            float max = Math.max(displayWidth / width, i / height);
            Matrix matrix = new Matrix();
            matrix.postScale(max, max);
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
            Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, displayWidth, i);
            if (s.t()) {
                createBitmap.recycle();
            }
            return createBitmap2;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.c.u$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends EmptyTarget<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17452a;
        final /* synthetic */ ImageView b;

        AnonymousClass2(Context context, ImageView imageView) {
            this.f17452a = context;
            this.b = imageView;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Bitmap e(Bitmap bitmap, Context context) throws Exception {
            Matrix matrix = new Matrix();
            matrix.postScale(0.3f, 0.3f);
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 5, matrix, true);
            return com.xunmeng.pinduoduo.util.o.a(context, Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight()));
        }

        @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
        /* renamed from: c */
        public void onResourceReady(final Bitmap bitmap) {
            ThreadBiz threadBiz = ThreadBiz.Mall;
            final Context context = this.f17452a;
            com.xunmeng.pinduoduo.bolts.b f = com.xunmeng.pinduoduo.bolts.b.f(threadBiz, "MallBitmapUtils#createHeadImmersiveBitmap", new Callable(bitmap, context) { // from class: com.xunmeng.pinduoduo.mall.c.x

                /* renamed from: a  reason: collision with root package name */
                private final Bitmap f17455a;
                private final Context b;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return u.AnonymousClass2.e(this.f17455a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17455a = bitmap;
                    this.b = context;
                }
            });
            final ImageView imageView = this.b;
            f.g("CreateHeadImmersiveBitmap", new com.xunmeng.pinduoduo.bolts.j(imageView) { // from class: com.xunmeng.pinduoduo.mall.c.y
                private final ImageView b;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                    return u.AnonymousClass2.d(this.b, bVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = imageView;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Object d(ImageView imageView, com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
            if (bVar.k()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073TF", "0");
                return null;
            }
            Bitmap bitmap = (Bitmap) bVar.l();
            if (bitmap == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073TG", "0");
                return null;
            }
            imageView.setImageBitmap(bitmap);
            return null;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.c.u$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends EmptyTarget<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17453a;
        final /* synthetic */ ImageView b;

        AnonymousClass3(Context context, ImageView imageView) {
            this.f17453a = context;
            this.b = imageView;
        }

        @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
        /* renamed from: c */
        public void onResourceReady(final Bitmap bitmap) {
            ThreadBiz threadBiz = ThreadBiz.Mall;
            final Context context = this.f17453a;
            final ImageView imageView = this.b;
            com.xunmeng.pinduoduo.bolts.b f = com.xunmeng.pinduoduo.bolts.b.f(threadBiz, "CreateImmersiveBgBitmap", new Callable(bitmap, context, imageView) { // from class: com.xunmeng.pinduoduo.mall.c.z

                /* renamed from: a  reason: collision with root package name */
                private final Bitmap f17456a;
                private final Context b;
                private final ImageView c;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return u.AnonymousClass3.e(this.f17456a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17456a = bitmap;
                    this.b = context;
                    this.c = imageView;
                }
            });
            final ImageView imageView2 = this.b;
            f.g("CreateImmersiveBgBitmap", new com.xunmeng.pinduoduo.bolts.j(imageView2) { // from class: com.xunmeng.pinduoduo.mall.c.aa
                private final ImageView b;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                    return u.AnonymousClass3.d(this.b, bVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = imageView2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Object d(ImageView imageView, com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
            if (bVar.k()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073TA", "0");
                return null;
            }
            Bitmap bitmap = (Bitmap) bVar.l();
            if (bitmap == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073TB", "0");
                return null;
            }
            imageView.setImageBitmap(bitmap);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Bitmap e(Bitmap bitmap, Context context, ImageView imageView) throws Exception {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int displayWidth = ScreenUtil.getDisplayWidth(context);
            int i = imageView.getLayoutParams().height;
            float max = Math.max(displayWidth / width, i / height);
            Matrix matrix = new Matrix();
            matrix.postScale(max, max);
            return Bitmap.createBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true), 0, 0, displayWidth, i);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(Bitmap bitmap);
    }

    public static EmptyTarget<Bitmap> a(Context context, ImageView imageView, int i, a aVar) {
        return new AnonymousClass1(context, i, aVar);
    }

    public static EmptyTarget<Bitmap> b(Context context, ImageView imageView) {
        return new AnonymousClass2(context, imageView);
    }

    public static EmptyTarget<Bitmap> c(Context context, ImageView imageView) {
        return new AnonymousClass3(context, imageView);
    }
}
