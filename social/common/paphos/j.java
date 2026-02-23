package com.xunmeng.pinduoduo.social.common.paphos;

import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener;

/* loaded from: classes5.dex */
public final /* synthetic */ class j implements Runnable {
    private final CameraOpenListener b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(CameraOpenListener cameraOpenListener) {
        return new j(cameraOpenListener);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.onCameraOpened();
    }

    private j(CameraOpenListener cameraOpenListener) {
        this.b = cameraOpenListener;
    }
}
