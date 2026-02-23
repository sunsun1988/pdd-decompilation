package com.xunmeng.pinduoduo.web.webview.capture;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.web.activity.BaseWebActivity;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements c {
    private Activity c;
    private com.xunmeng.pinduoduo.web.webview.capture.b.b d;
    private a e;
    private d f;

    @Override // com.xunmeng.pinduoduo.web.webview.capture.c
    public Bitmap a() {
        boolean z;
        String str;
        d dVar = this.f;
        if (dVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000767O", "0");
            this.d.b(false);
            return null;
        }
        Bitmap captureViewWithoutAlpha = dVar.captureViewWithoutAlpha(this.e);
        com.xunmeng.pinduoduo.web.webview.capture.b.b bVar = this.d;
        if (captureViewWithoutAlpha != null) {
            z = true;
        } else {
            z = false;
        }
        bVar.b(z);
        Object[] objArr = new Object[1];
        if (captureViewWithoutAlpha == null) {
            str = "null";
        } else {
            str = "non null";
        }
        objArr[0] = str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000768d\u0005\u0007%s", "0", objArr);
        return captureViewWithoutAlpha;
    }

    public void b() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000768q", "0");
        Activity activity = this.c;
        if (activity instanceof BaseWebActivity) {
            ((BaseWebActivity) activity).aw(null);
        }
    }

    public b(Activity activity, d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000767N", "0");
        this.f = dVar;
        this.d = new com.xunmeng.pinduoduo.web.webview.capture.b.b();
        this.c = activity;
        this.e = new a(g(activity));
        if (activity instanceof BaseWebActivity) {
            ((BaseWebActivity) activity).aw(this);
        }
        this.d.a();
    }

    private View g(Activity activity) {
        return ((FrameLayout) activity.getWindow().getDecorView().getRootView()).getChildAt(0);
    }
}
