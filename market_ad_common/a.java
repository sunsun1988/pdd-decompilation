package com.xunmeng.pinduoduo.market_ad_common;

import android.content.Context;
import android.content.IntentFilter;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.market_ad_common.broadcast.AdReceiver;
import com.xunmeng.pinduoduo.market_ad_common.c.c;
import com.xunmeng.pinduoduo.market_ad_common.init.b;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.i;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.k;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.o;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static boolean b;
    private b c = new b();

    public void a(Context context) {
        if (com.aimi.android.common.build.a.q) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073WA", "0");
        }
        if (b) {
            return;
        }
        if (!i.m()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073WC", "0");
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        try {
            context.registerReceiver(new AdReceiver(), intentFilter);
        } catch (Throwable th) {
            Logger.e(c.f18049a, th);
        }
        MessageCenter messageCenter = MessageCenter.getInstance();
        b bVar = this.c;
        messageCenter.register(bVar, bVar.a());
        o.a().b();
        b = true;
        if (i.l()) {
            k.a().b("action_titan_start");
        }
        com.xunmeng.pinduoduo.market_ad_common.tracker.b.c();
    }
}
