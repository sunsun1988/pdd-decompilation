package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public String f13042a = com.pushsdk.a.d;

    public String b(String str, String str2, String str3) {
        com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> c = com.xunmeng.basiccomponent.irisinterface.downloader.f.a().c(new c.a().w(str).A("chat").y(str2).x(str3).K(false).H(60L, TimeUnit.SECONDS).B(4).T());
        if (c == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000733m", "0");
            return com.pushsdk.a.d;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        c.a(new DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.g.1
            @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
            /* renamed from: c */
            public void onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
                if (dVar != null) {
                    String str4 = dVar.c;
                    if (!TextUtils.isEmpty(str4)) {
                        File file = new File(str4);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000733j\u0005\u0007%s", "0", file.getAbsolutePath());
                        if (l.G(file)) {
                            g.this.f13042a = file.getAbsolutePath();
                        }
                    }
                }
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
            public void onProgress(long j, long j2) {
            }
        });
        try {
            if (countDownLatch.await(60L, TimeUnit.SECONDS)) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u000733J\u0005\u0007%s", "0", str);
            }
        } catch (InterruptedException e) {
            PLog.e("RealAudioDownloader", "latch await error ", e);
        }
        return this.f13042a;
    }
}
