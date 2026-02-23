package com.xunmeng.pinduoduo.arch.vita.f;

import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.inner.ReportDownloadTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements c, e {
    @Override // com.xunmeng.pinduoduo.arch.vita.f.c
    public void c(RemoteComponentInfo remoteComponentInfo, int i) {
        if (!remoteComponentInfo.isV3Comp) {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaDownloaderV2#onDownloadFailure", new ReportDownloadTask(3, remoteComponentInfo.deployId, remoteComponentInfo.uniqueName, remoteComponentInfo.privateProperties));
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.f.e
    public void e(RemoteComponentInfo remoteComponentInfo) {
        if (!remoteComponentInfo.isV3Comp) {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaDownloaderV2#ReportDownloadTask", new ReportDownloadTask(5, remoteComponentInfo.deployId, remoteComponentInfo.uniqueName, remoteComponentInfo.privateProperties));
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.f.e
    public void f(RemoteComponentInfo remoteComponentInfo, int i) {
        if (!remoteComponentInfo.isV3Comp) {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaDownloaderV2#reportPatchFailure", new ReportDownloadTask(6, remoteComponentInfo.deployId, remoteComponentInfo.uniqueName, remoteComponentInfo.privateProperties));
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.f.c
    public void a(RemoteComponentInfo remoteComponentInfo) {
        d.a(this, remoteComponentInfo);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.f.c
    public void b(RemoteComponentInfo remoteComponentInfo) {
        d.b(this, remoteComponentInfo);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.f.e
    public void d(RemoteComponentInfo remoteComponentInfo) {
        f.a(this, remoteComponentInfo);
    }
}
