package com.xunmeng.pinduoduo.ax;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface b {
    boolean forwardWorking();

    PendingIntent pageForward(Intent intent, boolean z, String str, String str2);

    void pageForwardD(Context context, Intent intent, String str, String str2, String str3);
}
