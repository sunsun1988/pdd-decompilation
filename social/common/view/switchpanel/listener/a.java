package com.xunmeng.pinduoduo.social.common.view.switchpanel.listener;

import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.k;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements View.OnLayoutChangeListener {
    private int b = Integer.MIN_VALUE;
    private k c;
    private b d;

    public void a() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751U", "0");
        this.b = Integer.MIN_VALUE;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int t = this.c.t();
        PLog.logI("PanelChangeListener", "onLayoutChange panel height is " + t + ", lastTop is " + this.b, "0");
        if (!this.c.r()) {
            a();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751T", "0");
        } else if (t != this.b) {
            this.b = t;
            this.d.a();
        }
    }

    public a(k kVar, b bVar) {
        this.c = kVar;
        this.d = bVar;
    }
}
