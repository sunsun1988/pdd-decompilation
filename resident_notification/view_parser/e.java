package com.xunmeng.pinduoduo.resident_notification.view_parser;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.cache.a;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static final Long g = 10485760L;
    private com.xunmeng.pinduoduo.basekit.cache.a h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final e f19692a = new e();
    }

    private byte[] j(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (IOException e) {
                e = e;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                this.h.k(fileInputStream);
                this.h.k(byteArrayOutputStream);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
            byteArrayOutputStream = null;
        }
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read >= 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        this.h.k(fileInputStream);
                        this.h.k(byteArrayOutputStream);
                        return byteArray;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                this.h.k(fileInputStream);
                this.h.k(byteArrayOutputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            Logger.e("ImageDownloadManager", e);
            this.h.k(fileInputStream);
            this.h.k(byteArrayOutputStream);
            return null;
        }
    }

    private boolean i(String str) {
        com.xunmeng.pinduoduo.basekit.cache.a aVar = this.h;
        boolean z = false;
        if (aVar == null || aVar.p() || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            try {
                a.b n = this.h.n(MD5Utils.digest(str));
                if (n != null) {
                    z = true;
                }
                this.h.k(n);
                return z;
            } catch (Exception e) {
                Logger.e("ImageDownloadManager", e);
                this.h.k(null);
                return false;
            }
        } catch (Throwable th) {
            this.h.k(null);
            throw th;
        }
    }

    public void b(final String str) {
        com.xunmeng.pinduoduo.basekit.cache.a aVar = this.h;
        if (aVar != null && !aVar.p() && !TextUtils.isEmpty(str)) {
            final String digest = MD5Utils.digest(str);
            try {
                try {
                    a.b n = this.h.n(digest);
                    if (n != null) {
                        this.h.k(n);
                        return;
                    }
                    this.h.k(n);
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        GlideUtils.with(NewBaseApplication.getContext()).load(str).downloadOnly(new EmptyTarget<File>() { // from class: com.xunmeng.pinduoduo.resident_notification.view_parser.e.1
                            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                            /* renamed from: d */
                            public void onResourceReady(File file) {
                                super.onResourceReady(file);
                                if (e.this.f(file, digest)) {
                                    Logger.logI("ImageDownloadManager", "save image to disk cache: " + digest, "0");
                                    return;
                                }
                                d.a(str, com.xunmeng.pinduoduo.aop_defensor.l.H(file));
                                Logger.logI("ImageDownloadManager", "fail to save image to disk cache: " + digest, "0");
                            }

                            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                            public void onLoadFailed(Drawable drawable) {
                                super.onLoadFailed(drawable);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ce", "0");
                            }
                        });
                        return;
                    }
                    File downloadOnly = GlideUtils.with(NewBaseApplication.getContext()).load(str).downloadOnly();
                    if (downloadOnly == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ce", "0");
                    } else if (f(downloadOnly, digest)) {
                        Logger.logI("ImageDownloadManager", "save image to disk cache: " + digest, "0");
                    } else {
                        d.a(str, com.xunmeng.pinduoduo.aop_defensor.l.H(downloadOnly));
                        Logger.logI("ImageDownloadManager", "fail to save image to disk cache: " + digest, "0");
                    }
                } catch (Exception e) {
                    Logger.e("ImageDownloadManager", e);
                    this.h.k(null);
                }
            } catch (Throwable th) {
                this.h.k(null);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Bitmap d(String str) {
        a.b bVar;
        com.xunmeng.pinduoduo.basekit.cache.a aVar = this.h;
        Closeable closeable = null;
        if (aVar == null || aVar.p() || TextUtils.isEmpty(str)) {
            return null;
        }
        String digest = MD5Utils.digest(str);
        try {
            try {
                bVar = this.h.n(digest);
                if (bVar != null) {
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(bVar.c(0));
                        this.h.k(bVar);
                        return decodeStream;
                    } catch (Exception e) {
                        e = e;
                        Logger.e("ImageDownloadManager", e);
                        this.h.k(bVar);
                        return null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                bVar = null;
            } catch (Throwable th) {
                th = th;
                this.h.k(closeable);
                throw th;
            }
            this.h.k(bVar);
            return null;
        } catch (Throwable th2) {
            th = th2;
            closeable = digest;
            this.h.k(closeable);
            throw th;
        }
    }

    private e() {
        File p = StorageApi.p(SceneType.APP_NOTIFICATION_DYNAMIC_PAINTER);
        if (p == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Cf", "0");
            p = new File(NewBaseApplication.getContext().getCacheDir(), SceneType.APP_NOTIFICATION_DYNAMIC_PAINTER.getDir());
        }
        try {
            this.h = com.xunmeng.pinduoduo.basekit.cache.a.j(p, 1, 1, g.longValue());
        } catch (Exception e) {
            Logger.e("ImageDownloadManager", "fail to open disk cache", e);
            this.h = null;
        }
    }

    public Bitmap c(String str) {
        Bitmap d = d(str);
        if (d != null) {
            return d;
        }
        return d.c(str);
    }

    public boolean e(String str) {
        if (!i(str) && !d.b(str)) {
            return false;
        }
        return true;
    }

    public boolean f(File file, String str) {
        byte[] j = j(file);
        if (j == null) {
            return false;
        }
        OutputStream outputStream = null;
        try {
            try {
                a.C0485a r = this.h.r(str);
                if (r != null) {
                    outputStream = r.c(0);
                    outputStream.write(j);
                    r.e();
                    this.h.x();
                    return true;
                }
            } catch (Exception e) {
                Logger.e("ImageDownloadManager", "fail to copy file from " + com.xunmeng.pinduoduo.aop_defensor.l.H(file) + " to disk cache: " + str, e);
            }
            return false;
        } finally {
            this.h.k(outputStream);
        }
    }

    public static e a() {
        return a.f19692a;
    }
}
