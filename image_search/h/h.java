package com.xunmeng.pinduoduo.image_search.h;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.image_search.h.h;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(Bitmap bitmap);
    }

    public static byte[] a(Bitmap bitmap) {
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public static Bitmap c(Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, Matrix matrix) {
        Matrix matrix2;
        if (matrix == null) {
            matrix2 = new Matrix();
        } else {
            matrix2 = matrix;
        }
        float f = -1.0f;
        float f2 = z ? -1.0f : 1.0f;
        if (!z2) {
            f = 1.0f;
        }
        matrix2.postScale(f2, f);
        matrix2.postTranslate(bitmap.getWidth(), 0.0f);
        matrix2.postRotate(i5);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4, matrix2, true);
        if (!bitmap.isRecycled() && z3) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static byte[] d(Bitmap bitmap, int i) {
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public static byte[] e(Bitmap bitmap, int i, long j) {
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (i <= 0) {
                i = 100;
            }
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            while (i > 0 && byteArrayOutputStream.toByteArray().length > j) {
                byteArrayOutputStream.reset();
                i -= 10;
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public static void f(final Context context, ImageView imageView, final a aVar) {
        if (context != null && imageView != null) {
            Drawable drawable = imageView.getDrawable();
            final Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            } else if (drawable instanceof com.bumptech.glide.load.resource.bitmap.j) {
                bitmap = ((com.bumptech.glide.load.resource.bitmap.j) drawable).c();
            }
            if (bitmap == null) {
                return;
            }
            if (Looper.myLooper() != Looper.getMainLooper()) {
                m(context, bitmap, aVar);
            } else {
                ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageUtils#buildGaussianShadowElseComputer", new Runnable(context, bitmap, aVar) { // from class: com.xunmeng.pinduoduo.image_search.h.i

                    /* renamed from: a  reason: collision with root package name */
                    private final Context f16471a;
                    private final Bitmap b;
                    private final h.a c;

                    @Override // java.lang.Runnable
                    public void run() {
                        h.m(this.f16471a, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16471a = context;
                        this.b = bitmap;
                        this.c = aVar;
                    }
                });
            }
        }
    }

    public static String g() {
        return com.xunmeng.pinduoduo.aop_defensor.l.E(NewBaseApplication.getContext()) + File.separator + "search_image/";
    }

    public static String j(String str) {
        String str2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(BotDateUtil.FORMAT_DATE, Locale.CHINA);
        Date date = new Date(System.currentTimeMillis());
        if (NewAppConfig.debuggable()) {
            str2 = "-test.jpg";
        } else {
            str2 = ".jpg";
        }
        if (!TextUtils.isEmpty(str)) {
            return "https://_/search-img-upload/" + str + "/" + simpleDateFormat.format(date) + "/" + StringUtil.get36UUID() + str2;
        }
        return "https://_/search-img-upload/" + simpleDateFormat.format(date) + "/" + StringUtil.get36UUID() + str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(a aVar, Bitmap bitmap) {
        if (aVar != null) {
            aVar.a(bitmap);
        }
    }

    public static Bitmap b(Bitmap bitmap, int i, boolean z, boolean z2, boolean z3, Matrix matrix) {
        return c(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), i, z, z2, z3, matrix);
    }

    public static String h(byte[] bArr) {
        return MD5Utils.digest(bArr);
    }

    public static int i(Activity activity) {
        if (d.f() && com.xunmeng.pinduoduo.basekit.c.e.c(activity)) {
            return 0;
        }
        return Math.max(BarUtils.l(activity), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(Context context, Bitmap bitmap, final a aVar) {
        final Bitmap b = com.xunmeng.pinduoduo.util.o.b(context, bitmap, 0.2f, 5.0f);
        ThreadPool.getInstance().uiTask(ThreadBiz.Search, "ImageUtils#startBlur", new Runnable(aVar, b) { // from class: com.xunmeng.pinduoduo.image_search.h.j

            /* renamed from: a  reason: collision with root package name */
            private final h.a f16472a;
            private final Bitmap b;

            @Override // java.lang.Runnable
            public void run() {
                h.k(this.f16472a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16472a = aVar;
                this.b = b;
            }
        });
    }
}
