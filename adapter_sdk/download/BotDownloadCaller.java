package com.xunmeng.pinduoduo.adapter_sdk.download;

import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.a;
import com.xunmeng.basiccomponent.irisinterface.downloader.d;
import com.xunmeng.basiccomponent.irisinterface.downloader.e;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotDownloadCaller {
    private final a<d> caller;

    public void cancel() {
        this.caller.e();
    }

    public BotIrisCallerInfo info() {
        e d = this.caller.d();
        if (d != null) {
            return new BotIrisCallerInfo(d);
        }
        return null;
    }

    public void pause() {
        this.caller.b();
    }

    public void resume() {
        this.caller.c();
    }

    public String start(final BotDownloadCallback botDownloadCallback) {
        DownloadCallback<d> downloadCallback;
        if (botDownloadCallback != null) {
            downloadCallback = new DownloadCallback<d>() { // from class: com.xunmeng.pinduoduo.adapter_sdk.download.BotDownloadCaller.1
                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                /* renamed from: c */
                public void onCompleted(d dVar) {
                    botDownloadCallback.onCompleted(new BotDownloadResponse(dVar));
                }

                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                public void onProgress(long j, long j2) {
                    botDownloadCallback.onProgress(j, j2);
                }
            };
        } else {
            downloadCallback = null;
        }
        return this.caller.a(downloadCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BotDownloadCaller(a<d> aVar) {
        this.caller = aVar;
    }
}
