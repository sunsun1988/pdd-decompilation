package com.xunmeng.pinduoduo.ax;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    b f8652a;
    private String b = "MRS.DummyTransfer";

    private b c() {
        if (this.f8652a == null) {
            this.f8652a = (b) Router.build("default_market_transfer").getModuleService(b.class);
        }
        return this.f8652a;
    }

    @Override // com.xunmeng.pinduoduo.ax.b
    public boolean forwardWorking() {
        return c().forwardWorking();
    }

    @Override // com.xunmeng.pinduoduo.ax.b
    public PendingIntent pageForward(Intent intent, boolean z, String str, String str2) {
        return c().pageForward(intent, z, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.ax.b
    public void pageForwardD(Context context, Intent intent, String str, String str2, String str3) {
        c().pageForwardD(context, intent, str, str2, str3);
    }
}
