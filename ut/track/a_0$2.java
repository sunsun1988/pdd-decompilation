package com.xunmeng.pinduoduo.ut.track;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a_0$2 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ d f25177a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075vf", "0");
        if (com.xunmeng.pinduoduo.ut.util.d.c() || com.xunmeng.pinduoduo.ut.util.d.f()) {
            HashMap hashMap = new HashMap(1);
            l.I(hashMap, "real_time", "1");
            this.f25177a.l(hashMap);
        }
    }
}
