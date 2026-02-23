package com.xunmeng.pinduoduo.effectservice_cimpl.c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effect_plgx.download.Callback;
import com.xunmeng.pinduoduo.effect_plgx.download.Caller;
import com.xunmeng.pinduoduo.effect_plgx.download.Request;
import com.xunmeng.pinduoduo.effect_plgx.download.Response;
import com.xunmeng.pinduoduo.effectservice.c.f;
import com.xunmeng.pinduoduo.effectservice.entity.OMSBizType;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.h;
import com.xunmeng.pinduoduo.effectservice_cimpl.entity.EffectLocalRes;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements Comparable<a>, Runnable {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14579a = g.a("EffectServiceDownloadTask");
    public String b;
    public int c;
    public int d;
    private long p;
    private com.xunmeng.pinduoduo.effectservice_cimpl.a.b q;
    private EffectLocalRes s;
    private boolean t;
    private int u = -1;
    public boolean e = true;
    private final boolean v = com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_invoke_download_info_68300", true);
    private long r = p.c(External.instance.timeStamp().getRealLocalTime());

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void n(int i) {
        Iterator V = l.V(this.s.getDownloadListenerList());
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar != null) {
                fVar.onDownLoadFailed(this.b, i);
            }
        }
        this.s.getDownloadListenerList().clear();
    }

    private void B(final String str) {
        if (this.t) {
            m(str);
        } else {
            External.instance.scheduler().postInMainHandler("EffectServiceDownloadTask#postSuccessToMain", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.c.d

                /* renamed from: a  reason: collision with root package name */
                private final a f14583a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14583a.m(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14583a = this;
                    this.b = str;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void m(String str) {
        Iterator V = l.V(this.s.getDownloadListenerList());
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar != null) {
                if (this.v) {
                    fVar.onDownLoadSucc(new com.xunmeng.pinduoduo.effectservice.entity.a(this.b, str, this.s.getZipSize()));
                } else {
                    fVar.onDownLoadSucc(this.b, str);
                }
            }
        }
        this.s.getDownloadListenerList().clear();
    }

    private void D(int i) {
        if (this.q != null) {
            ELogger logger = External.instance.logger();
            String str = f14579a;
            logger.i(str, "postDownloadFailed, url:" + this.b);
            this.s.setStatus(2);
            this.q.c(this.s);
        }
        z(i);
    }

    private void E() {
        if (this.q != null) {
            ELogger logger = External.instance.logger();
            String str = f14579a;
            logger.i(str, "postUnZipFailed, url:" + this.b);
            this.s.setStatus(4);
            this.q.c(this.s);
        }
        z(-2);
    }

    private void F(String str) {
        if (this.q != null) {
            ELogger logger = External.instance.logger();
            String str2 = f14579a;
            logger.i(str2, "postUnZipSuccess, url:" + this.b);
            this.s.setPath(str);
            this.s.setStatus(3);
            this.q.b(this.s);
        }
        B(str);
    }

    private void G(String str, String str2) {
        String str3 = com.pushsdk.a.d;
        final com.xunmeng.pinduoduo.effectservice_cimpl.reporter.b bVar = new com.xunmeng.pinduoduo.effectservice_cimpl.reporter.b();
        try {
            final File file = new File(str, str2);
            str3 = file.getAbsolutePath();
            bVar.b = this.b;
            bVar.f14613a = SystemClock.elapsedRealtime();
            Caller<Response> newCaller = External.instance.downloader().newCaller(new Request.Builder().url(this.b).business("EFFECT_SERVICE_RESOURCE").topOfQueue(true).irisPriority(8).filename(str2).fileSavePath(str).isAutoCallbackToUIThread(false).build());
            this.d = 0;
            g();
            newCaller.start(new Callback<Response>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.c.a.1
                @Override // com.xunmeng.pinduoduo.effect_plgx.download.Callback
                /* renamed from: d */
                public void onCompleted(Response response) {
                    int i;
                    float f;
                    External.instance.logger().i(a.f14579a, "onCompleted,  url: " + a.this.b);
                    String absolutePath = file.getAbsolutePath();
                    if (com.xunmeng.pinduoduo.effectservice_cimpl.d.b.f(absolutePath) && response != null && response.getStatus() == 8) {
                        a.this.h(absolutePath);
                        if (a.this.e) {
                            bVar.g = (float) (SystemClock.elapsedRealtime() - bVar.f14613a);
                            bVar.c = 1.0f;
                            bVar.d = 0.0f;
                            bVar.f = ((float) new File(absolutePath).length()) / 1024.0f;
                            com.xunmeng.pinduoduo.effectservice_cimpl.reporter.b bVar2 = bVar;
                            bVar2.e = (bVar2.f / bVar.g) * 1024.0f;
                            com.xunmeng.pinduoduo.effectservice_cimpl.reporter.c.c(bVar);
                            External.instance.logger().i(a.f14579a, "onCompleted-onDownload-success,  url:" + a.this.b + " ,fileSize:" + bVar.f + " ,duration:" + bVar.g);
                        }
                        if (!a.this.j(absolutePath, a.this.c + File.separator + h.d(a.this.b) + File.separator)) {
                            External.instance.downloader().removeInfoById(response.getId());
                        }
                    } else {
                        if (!com.xunmeng.pinduoduo.effectservice_cimpl.d.b.f(absolutePath)) {
                            i = -7;
                        } else if (response != null && response.getStatus() != 8) {
                            i = -1;
                        } else {
                            i = -6;
                        }
                        a aVar = a.this;
                        if (response != null && response.getErrorCode() != 0) {
                            i = response.getErrorCode();
                        }
                        aVar.i(absolutePath, i);
                        if (a.this.e) {
                            bVar.g = (float) (SystemClock.elapsedRealtime() - bVar.f14613a);
                            bVar.c = 0.0f;
                            com.xunmeng.pinduoduo.effectservice_cimpl.reporter.b bVar3 = bVar;
                            if (response != null) {
                                f = response.getErrorCode();
                            } else {
                                f = -80000.0f;
                            }
                            bVar3.d = f;
                            com.xunmeng.pinduoduo.effectservice_cimpl.reporter.c.c(bVar);
                            External.instance.logger().i(a.f14579a, "onCompleted-onDownload-fail,  url: " + a.this.b + " ,errCode:" + bVar.d);
                        }
                    }
                    External.instance.storage().delete(new File(absolutePath), "unzip_file");
                }

                @Override // com.xunmeng.pinduoduo.effect_plgx.download.Callback
                public void onProgress(long j, long j2) {
                    a.this.d = (int) ((j * 100) / j2);
                    a.this.g();
                }
            });
        } catch (Exception unused) {
            ELogger logger = External.instance.logger();
            String str4 = f14579a;
            logger.i(str4, "download resource with iris exception");
            i(str3, -4);
            if (this.e) {
                bVar.g = (float) (SystemClock.elapsedRealtime() - bVar.f14613a);
                bVar.c = 0.0f;
                bVar.d = -80002.0f;
                ELogger logger2 = External.instance.logger();
                logger2.i(str4, "catch, effect_download_errCode:" + bVar.d);
                com.xunmeng.pinduoduo.effectservice_cimpl.reporter.c.c(bVar);
            }
        }
    }

    private void w(int i) {
        if (this.q != null) {
            ELogger logger = External.instance.logger();
            String str = f14579a;
            logger.i(str, "postProgress, url:" + this.b + ", progress:" + i);
        }
        x(i);
    }

    private void x(final int i) {
        if (this.t) {
            o(i);
        } else {
            External.instance.scheduler().postInMainHandler("EffectServiceDownloadTask#postFailedToMain", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.c.b

                /* renamed from: a  reason: collision with root package name */
                private final a f14581a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14581a.o(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14581a = this;
                    this.b = i;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void o(int i) {
        Iterator V = l.V(this.s.getDownloadListenerList());
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar != null) {
                fVar.onProgress(this.b, i);
            }
        }
    }

    private void z(final int i) {
        if (this.t) {
            n(i);
        } else {
            External.instance.scheduler().postInMainHandler("EffectServiceDownloadTask#postFailedToMain", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.c.c

                /* renamed from: a  reason: collision with root package name */
                private final a f14582a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14582a.n(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14582a = this;
                    this.b = i;
                }
            });
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return TextUtils.equals(this.b, ((a) obj).b);
        }
        return false;
    }

    public void f() {
        this.r = p.c(External.instance.timeStamp().getRealLocalTime());
    }

    public void g() {
        int i = this.d;
        if (i - this.u >= 5) {
            this.u = i;
            w(i);
        }
    }

    public void h(String str) {
        if (this.q != null) {
            ELogger logger = External.instance.logger();
            String str2 = f14579a;
            logger.i(str2, "postDownloadSuccess, url:" + this.b);
            this.s.setZipPath(str);
            this.s.setStatus(1);
        }
    }

    public int hashCode() {
        return l.i(String.valueOf(this.b));
    }

    public boolean j(String str, String str2) {
        boolean z;
        String d;
        ELogger logger = External.instance.logger();
        String str3 = f14579a;
        logger.i(str3, "unZip() called with: zipPath = [" + str + "], subPath = [" + str2 + "]");
        if (OMSBizType.TYPE_FONT.getInt() == this.s.getOMSBizType()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            d = com.xunmeng.pinduoduo.effectservice_cimpl.d.b.e();
        } else {
            d = com.xunmeng.pinduoduo.effectservice_cimpl.d.b.d(str2);
        }
        boolean a2 = com.xunmeng.pinduoduo.effectservice_cimpl.d.c.a(str, d, null);
        if (!a2) {
            External.instance.logger().i(str3, "retry unzip use gbk");
            a2 = com.xunmeng.pinduoduo.effectservice_cimpl.d.c.a(str, d, Charset.forName("GBK"));
        }
        if (a2) {
            w(100);
            F(d);
        } else {
            E();
        }
        return a2;
    }

    @Override // java.lang.Comparable
    /* renamed from: k */
    public int compareTo(a aVar) {
        return (aVar.r > this.r ? 1 : (aVar.r == this.r ? 0 : -1));
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xunmeng.pinduoduo.effectservice_cimpl.a.b bVar = this.q;
        if (bVar != null) {
            bVar.a(this.s);
        }
        if (TextUtils.isEmpty(this.b)) {
            ELogger logger = External.instance.logger();
            String str = f14579a;
            logger.i(str, "url is empty, unexpected!!!");
            D(-3);
            if (this.e) {
                com.xunmeng.pinduoduo.effectservice_cimpl.reporter.b bVar2 = new com.xunmeng.pinduoduo.effectservice_cimpl.reporter.b();
                bVar2.b = this.b;
                bVar2.c = 0.0f;
                bVar2.d = -80001.0f;
                ELogger logger2 = External.instance.logger();
                logger2.i(str, "execute, effect_download_errCode:" + bVar2.d);
                com.xunmeng.pinduoduo.effectservice_cimpl.reporter.c.c(bVar2);
                return;
            }
            return;
        }
        String c = com.xunmeng.pinduoduo.effectservice_cimpl.d.b.c();
        String b = com.xunmeng.pinduoduo.effectservice_cimpl.d.b.b(this.b);
        File file = new File(c);
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.effectservice_cimpl.c.a_1#run");
        }
        G(c, b);
    }

    public a(EffectLocalRes effectLocalRes, com.xunmeng.pinduoduo.effectservice_cimpl.a.b bVar) {
        this.p = 0L;
        this.c = 0;
        this.b = effectLocalRes.getUrl();
        this.p = effectLocalRes.getTabId();
        this.c = effectLocalRes.getId();
        this.s = effectLocalRes;
        this.q = bVar;
        this.t = effectLocalRes.isCallbackInCurrentThread();
    }

    public void i(String str, int i) {
        com.xunmeng.pinduoduo.effectservice_cimpl.d.b.a(str);
        D(i);
    }

    public String l() {
        return this.b;
    }
}
