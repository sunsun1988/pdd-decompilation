package com.xunmeng.pinduoduo.web.webview.capture;

import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface d {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(boolean z, String str);
    }

    Bitmap captureViewWithoutAlpha(com.xunmeng.pinduoduo.web.webview.capture.a aVar);

    void destroy();

    int getAlphaChannel(com.xunmeng.pinduoduo.web.webview.capture.a aVar, int i, int i2);

    void init(Window window, View view, a aVar);
}
