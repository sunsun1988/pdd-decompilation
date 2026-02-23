package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.b.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private static volatile e d;
    private volatile com.bumptech.glide.b.a e;
    private boolean f = true;

    public static e a() {
        if (d == null) {
            synchronized (e.class) {
                if (d == null) {
                    d = new e();
                }
            }
        }
        return d;
    }

    private String h(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return i(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(l.i(str));
        }
    }

    private String i(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (l.m(hexString) == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public void b(final String str, final com.xunmeng.pinduoduo.chat.api.foundation.g<String> gVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "DownloadWrapper#download", new Runnable(this, str, gVar) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.f

            /* renamed from: a  reason: collision with root package name */
            private final e f13041a;
            private final String b;
            private final com.xunmeng.pinduoduo.chat.api.foundation.g c;

            @Override // java.lang.Runnable
            public void run() {
                this.f13041a.c(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13041a = this;
                this.b = str;
                this.c = gVar;
            }
        });
    }

    private e() {
    }

    private void g() throws IOException {
        boolean d2 = b.d();
        if (this.e == null || this.f != d2) {
            this.f = d2;
            if (this.e != null && !this.e.r()) {
                this.e.close();
            }
            File b = b.b();
            if (b == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000733p", "0");
            } else {
                this.e = com.bumptech.glide.b.a.f(b, 524288000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
        String b;
        try {
            g();
        } catch (IOException e) {
            PLog.w("DownloadWrapper", "init failed, ", e);
        }
        String str2 = null;
        String h = h(str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733z\u0005\u0007%s\u0005\u0007%s", "0", str, h);
        if (this.e == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000733A\u0005\u0007%s", "0", str);
            b = new g().b(str, h, b.b().getAbsolutePath());
        } else {
            try {
                a.d h2 = this.e.h(h);
                if (h2 != null) {
                    File b2 = h2.b();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000733B\u0005\u0007%s", "0", str);
                    b = b2.getAbsolutePath();
                } else {
                    a.b j = this.e.j(h);
                    if (j != null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000733C\u0005\u0007%s", "0", str);
                        new g().b(str, j.d().getName(), this.e.m().getAbsolutePath());
                        j.e();
                        a.d h3 = this.e.h(h);
                        if (h3 != null) {
                            str2 = h3.b().getAbsolutePath();
                        }
                        b = str2;
                    } else {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000733D\u0005\u0007%s", "0", str);
                        b = new g().b(str, h, this.e.m().getAbsolutePath());
                    }
                }
            } catch (IOException e2) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000733E\u0005\u0007%s\u0005\u0007%s", "0", str, Log.getStackTraceString(e2));
                b = new g().b(str, h, this.e.m().getAbsolutePath());
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733F\u0005\u0007%s", "0", b);
        if (!TextUtils.isEmpty(b)) {
            gVar.a(b);
        } else {
            gVar.b(com.pushsdk.a.d, com.pushsdk.a.d);
        }
    }
}
