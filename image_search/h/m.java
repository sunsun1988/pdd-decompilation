package com.xunmeng.pinduoduo.image_search.h;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends com.xunmeng.pinduoduo.image_search.f.a {
    private final String D;
    private com.xunmeng.pinduoduo.image_search.entity.f E;
    private ImageSearchBox F;

    public m(String str, com.xunmeng.pinduoduo.upload_base.entity.a aVar, com.xunmeng.pinduoduo.image_search.e.a aVar2, ImageSearchBox imageSearchBox) {
        super(str, aVar, aVar2, true, true, false);
        this.D = h.g();
        this.F = imageSearchBox;
    }

    public m(String str, com.xunmeng.pinduoduo.upload_base.entity.a aVar, com.xunmeng.pinduoduo.image_search.entity.f fVar, com.xunmeng.pinduoduo.image_search.e.a aVar2, ImageSearchBox imageSearchBox) {
        super(str, aVar, aVar2, true, true, false);
        this.D = h.g();
        this.E = fVar;
        this.F = imageSearchBox;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String G(com.xunmeng.pinduoduo.upload_base.entity.a r37) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.h.m.G(com.xunmeng.pinduoduo.upload_base.entity.a):java.lang.String");
    }

    private Bitmap H(com.xunmeng.pinduoduo.image_search.entity.f fVar, int i, int i2) {
        Bitmap bitmap;
        float f;
        if (fVar.q()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073KB", "0");
            return null;
        }
        com.xunmeng.pinduoduo.image_search.entity.f fVar2 = this.E;
        if (fVar2 != null) {
            bitmap = fVar2.t();
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        PLog.logI("Pdd.SendSearchImageTaskV2", "The original width = " + bitmap.getWidth() + "; the original height = " + bitmap.getHeight(), "0");
        if (fVar.m()) {
            bitmap = h.b(bitmap, 180, true, false, true, null);
            bitmap.copyPixelsToBuffer(fVar.f().rewind());
            if (fVar.C()) {
                fVar.n(false);
            }
        }
        Bitmap bitmap2 = bitmap;
        if (this.f16430a instanceof com.xunmeng.pinduoduo.image_search.e.a) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073L7", "0");
            ((com.xunmeng.pinduoduo.image_search.e.a) this.f16430a).c(fVar);
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        if (height <= 0 || width <= 0) {
            return null;
        }
        if (width < i2 && height < i2) {
            return null;
        }
        if (com.xunmeng.pinduoduo.image_search.b.a.a().h()) {
            float max = Math.max(width, height) / Math.min(width, height);
            PLog.logI("Pdd.SendSearchImageTaskV2", "edgeRatio=" + max, "0");
            if (max >= com.xunmeng.pinduoduo.image_search.b.a.a().g()) {
                return null;
            }
        }
        if (width < i && height < i) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073LG", "0");
            return bitmap2;
        }
        float f2 = i;
        if (width >= height) {
            f = width;
        } else {
            f = height;
        }
        float f3 = f2 / f;
        PLog.logI("Pdd.SendSearchImageTaskV2", "The ratio of scaling the image is: " + f3, "0");
        Matrix matrix = new Matrix();
        matrix.postScale(f3, f3);
        return Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix, true);
    }

    private Bitmap I(String str, int i, int i2) {
        int i3;
        Bitmap bitmap;
        float f;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i4 = 1;
        options.inJustDecodeBounds = true;
        com.xunmeng.pinduoduo.sensitive_api.c.o(str, options);
        options.inJustDecodeBounds = false;
        int i5 = options.outWidth;
        int i6 = options.outHeight;
        PLog.logI("Pdd.SendSearchImageTaskV2", "The original width = " + i5 + "; the original height = " + i6, "0");
        if (i6 < i2 && i5 < i2) {
            return null;
        }
        if (com.xunmeng.pinduoduo.image_search.b.a.a().h()) {
            float max = Math.max(i5, i6) / Math.min(i5, i6);
            PLog.logI("Pdd.SendSearchImageTaskV2", "edgeRatio=" + max, "0");
            if (max >= com.xunmeng.pinduoduo.image_search.b.a.a().g()) {
                return null;
            }
        }
        if (i5 < i && i6 < i) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073LG", "0");
            bitmap = com.xunmeng.pinduoduo.sensitive_api.c.o(str, null);
        } else {
            if (i5 > i6) {
                i3 = options.outWidth / i;
            } else {
                i3 = options.outHeight / i;
            }
            if (i3 > 0) {
                i4 = i3;
            }
            options.inSampleSize = i4;
            PLog.logI("Pdd.SendSearchImageTaskV2", "The ratio of scaling the image is: " + i3, "0");
            Bitmap o = com.xunmeng.pinduoduo.sensitive_api.c.o(str, options);
            if (o != null) {
                int width = o.getWidth();
                int height = o.getHeight();
                if (width > i || height > i) {
                    float f2 = i;
                    if (width >= height) {
                        f = width;
                    } else {
                        f = height;
                    }
                    float f3 = f2 / f;
                    Matrix matrix = new Matrix();
                    matrix.postScale(f3, f3);
                    bitmap = Bitmap.createBitmap(o, 0, 0, width, height, matrix, true);
                    if (!o.isRecycled()) {
                        o.recycle();
                    }
                }
            }
            bitmap = o;
        }
        if (bitmap != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073ML", "0");
            int b = e.b(str);
            PLog.logI("Pdd.SendSearchImageTaskV2", "The rotation of the image is " + b, "0");
            if (b != 0) {
                Matrix matrix2 = new Matrix();
                matrix2.preRotate(b);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                if (createBitmap != null) {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    return createBitmap;
                }
                return bitmap;
            }
            return bitmap;
        }
        return bitmap;
    }

    private void J(String str, long j, long j2, long j3, long j4, long j5, long j6) {
        HashMap hashMap = new HashMap();
        if (j2 > j) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_upload_scale_cost_time", Float.valueOf((float) (j2 - j)));
        }
        if (j3 > j2) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_upload_compress_cost_time", Float.valueOf((float) (j3 - j2)));
        }
        if (j4 > j3) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_upload_get_signature_cost_time", Float.valueOf((float) (j4 - j3)));
        }
        if (j5 > j4) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_upload_file_cost_time", Float.valueOf((float) (j5 - j4)));
        }
        if (j5 > j) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_upload_all_processes_cost_time", Float.valueOf((float) (j5 - j)));
        }
        if (j6 > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_upload_file_size", Float.valueOf((float) j6));
        }
        if (!hashMap.isEmpty()) {
            com.xunmeng.pinduoduo.app_apm_page.apm.page.d.a(str, hashMap);
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : hashMap.entrySet()) {
                sb.append((String) entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append("; ");
            }
            PLog.logI("Pdd.SendSearchImageTaskV2", sb.toString(), "0");
        }
    }

    private String K(String str, String str2) {
        File file = new File(str);
        if (!file.isDirectory() && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.image_search.h.l_1#a")) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Ne", "0");
        }
        String str3 = str + str2;
        super.q(str3);
        return str3;
    }

    public static boolean s(String str, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (!TextUtils.isEmpty(str)) {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    try {
                        fileOutputStream2.write(bArr);
                        fileOutputStream2.flush();
                        fileOutputStream = fileOutputStream2;
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        PLog.logE("Pdd.SendSearchImageTaskV2", Log.getStackTraceString(e) + "\n\t with the filePath: " + str, "0");
                        com.aimi.android.common.util.g.d(fileOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        com.aimi.android.common.util.g.d(fileOutputStream);
                        throw th;
                    }
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073NM", "0");
                }
                com.aimi.android.common.util.g.d(fileOutputStream);
                return true;
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.image_search.f.a, com.xunmeng.pinduoduo.av.a
    /* renamed from: k */
    public Object[] b(Object[] objArr) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jj", "0");
        Object[] objArr2 = new Object[1];
        if (k.o() && z()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Jl", "0");
            return objArr2;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d);
        while (V.hasNext()) {
            String m = m((com.xunmeng.pinduoduo.upload_base.entity.a) V.next());
            if (!TextUtils.isEmpty(m)) {
                p(m);
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(String str, byte[] bArr) {
        s(K(this.D, str), bArr);
    }

    @Override // com.xunmeng.pinduoduo.image_search.f.a
    protected String m(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        String G = G(aVar);
        if (this.i != null && this.c != null) {
            Logger.logI("Pdd.SendSearchImageTaskV2", "remove task id: " + this.c, "0");
            this.i.remove(this.c);
        }
        return G;
    }
}
