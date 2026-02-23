package com.xunmeng.pinduoduo.market_ad_common.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.market_ad_common.a.a;
import com.xunmeng.pinduoduo.market_ad_common.a.c;
import com.xunmeng.pinduoduo.market_ad_common.c.b;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.k;
import com.xunmeng.pinduoduo.market_ad_common.util.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AdReceiver extends BroadcastReceiver {
    private List<b> b;

    private void c(final String str) {
        e.a(new Runnable() { // from class: com.xunmeng.pinduoduo.market_ad_common.broadcast.AdReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                AdReceiver.this.d(str);
            }
        }, "AdReceiver#eventStatistic");
    }

    private void f() {
        if (this.b == null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new c());
            this.b.add(new com.xunmeng.pinduoduo.market_ad_common.a.b());
            this.b.add(new a());
        }
    }

    private boolean g(String str) {
        List<b> list = this.b;
        if (list == null) {
            return true;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (bVar != null && !bVar.a(str)) {
                String str2 = com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a;
                Logger.logI(str2, " doesnt accept this action " + str + " for " + bVar.toString(), "0");
                return false;
            }
        }
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        String str2 = com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a;
        Logger.logI(str2, "onReceive " + str, "0");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.xunmeng.pinduoduo.market_ad_common.b.a.a()) {
            c(str);
        }
        f();
        if (!g(str)) {
            return;
        }
        k.a().b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        int e = e(str);
        if (e >= 0) {
            com.xunmeng.pinduoduo.market_ad_common.b.a.b(e, true);
        }
    }

    private int e(String str) {
        char c;
        int i = l.i(str);
        if (i != -2128145023) {
            if (i != -1454123155) {
                if (i == 823795052 && l.R(str, "android.intent.action.USER_PRESENT")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (l.R(str, "android.intent.action.SCREEN_ON")) {
                    c = 0;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "android.intent.action.SCREEN_OFF")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1) {
            return 1;
        }
        if (c != 2) {
            return -1;
        }
        return 3;
    }
}
