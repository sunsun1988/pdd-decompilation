package com.xunmeng.pinduoduo.r.b;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.vita.ac;
import com.xunmeng.pinduoduo.arch.vita.k;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.URLConnection;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends b {

    /* renamed from: a  reason: collision with root package name */
    public static final c f19687a = new c();

    public boolean b(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073f7\u0005\u0007%s", "0", str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.contains("/../")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073fA\u0005\u0007%s", "0", str);
            return false;
        }
        ac.a w = k.a().w();
        if (w.b("https://" + str) != null) {
            return true;
        }
        com.xunmeng.pinduoduo.arch.vita.inner.a.c().d(str);
        return false;
    }

    public String i(Uri uri) {
        com.xunmeng.pinduoduo.arch.vita.model.c b;
        if (uri == null || (b = k.a().w().a("web.pinduoduo").b(uri.toString())) == null) {
            return null;
        }
        return b.a();
    }

    public String r(String str) {
        return q(str, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.xunmeng.pinduoduo.r.b.c] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v3 */
    private com.xunmeng.pinduoduo.r.a.a s(File file) {
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedInputStream bufferedInputStream;
        String str;
        String str2;
        BufferedInputStream bufferedInputStream2 = null;
        byte[] bArr = null;
        bufferedInputStream2 = null;
        if (!l.G(file)) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    try {
                        byte[] bArr2 = new byte[1024];
                        str = URLConnection.guessContentTypeFromStream(bufferedInputStream);
                        while (true) {
                            try {
                                int read = bufferedInputStream.read(bArr2, 0, 1024);
                                if (-1 == read) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, read);
                            } catch (Exception unused) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073gl", "0");
                                str2 = str;
                                f(bufferedInputStream);
                                f(byteArrayOutputStream);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00073gR\u0005\u0007%s", "0", String.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
                                return new com.xunmeng.pinduoduo.r.a.a(bArr, str2);
                            }
                        }
                        bArr = byteArrayOutputStream.toByteArray();
                        str2 = str;
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream2 = bufferedInputStream;
                        f(bufferedInputStream2);
                        f(byteArrayOutputStream);
                        throw th;
                    }
                } catch (Exception unused2) {
                    str = 0;
                }
            } catch (Exception unused3) {
                bufferedInputStream = null;
                str = bufferedInputStream;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073gl", "0");
                str2 = str;
                f(bufferedInputStream);
                f(byteArrayOutputStream);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073gR\u0005\u0007%s", "0", String.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
                return new com.xunmeng.pinduoduo.r.a.a(bArr, str2);
            } catch (Throwable th2) {
                th = th2;
                f(bufferedInputStream2);
                f(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception unused4) {
            byteArrayOutputStream = null;
            bufferedInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        f(bufferedInputStream);
        f(byteArrayOutputStream);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073gR\u0005\u0007%s", "0", String.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        return new com.xunmeng.pinduoduo.r.a.a(bArr, str2);
    }

    public boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(g(str))) {
            return true;
        }
        return b(str);
    }

    public String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ac.a w = k.a().w();
        com.xunmeng.pinduoduo.arch.vita.model.c b = w.b("https://" + str);
        if (b == null) {
            return null;
        }
        return b.b();
    }

    public com.xunmeng.pinduoduo.r.a.a k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains("/../")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073fG\u0005\u0007%s", "0", str);
            return null;
        }
        ac.a a2 = k.a().w().a("web.pinduoduo");
        com.xunmeng.pinduoduo.arch.vita.model.c b = a2.b("https://" + str);
        if (b == null) {
            return null;
        }
        return s(new File(b.a()));
    }

    public com.xunmeng.pinduoduo.r.a.a l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains("/../")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073gc\u0005\u0007%s", "0", str);
            return null;
        }
        return k(str);
    }

    public String p(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains("/../")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073gW\u0005\u0007%s", "0", str);
            return null;
        }
        com.xunmeng.pinduoduo.arch.vita.model.c b = k.a().w().a("web.pinduoduo").b(str);
        if (b != null) {
            return b.a();
        }
        Uri a2 = r.a(str);
        com.xunmeng.pinduoduo.arch.vita.inner.a c = com.xunmeng.pinduoduo.arch.vita.inner.a.c();
        c.d(a2.getHost() + a2.getPath());
        return null;
    }

    public String q(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri a2 = r.a(str);
        String g = g(a2.getHost() + a2.getPath());
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        return p(str);
    }

    @Deprecated
    public String m(String str) {
        return null;
    }

    @Deprecated
    public String n(String str) {
        return null;
    }

    @Deprecated
    public boolean o(String str) {
        return false;
    }
}
