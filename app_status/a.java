package com.xunmeng.pinduoduo.app_status;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.n;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static volatile a e;
    private BroadcastReceiver f;
    private CopyOnWriteArrayList<d> g = new CopyOnWriteArrayList<>();

    public static a b() {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a();
                }
            }
        }
        return e;
    }

    public void a(String str) {
        d next;
        if (this.g.isEmpty()) {
            return;
        }
        Iterator<d> it = this.g.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            char c = 65535;
            int i = l.i(str);
            if (i != -2128145023) {
                if (i != -1454123155) {
                    if (i == 823795052 && l.R(str, "android.intent.action.USER_PRESENT")) {
                        c = 2;
                    }
                } else if (l.R(str, "android.intent.action.SCREEN_ON")) {
                    c = 0;
                }
            } else if (l.R(str, "android.intent.action.SCREEN_OFF")) {
                c = 1;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        next.c();
                    }
                } else {
                    next.b();
                }
            } else {
                next.a();
            }
        }
    }

    public void d(d dVar) {
        if (dVar != null && !this.g.contains(dVar)) {
            this.g.add(dVar);
        }
    }

    private a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072gW", "0");
        if (this.f == null) {
            this.f = new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.app_status.AppScreenStatusDetector$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072gV\u0005\u0007%s", "0", action);
                    if (TextUtils.isEmpty(action)) {
                        return;
                    }
                    a.this.a(action);
                }
            };
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        n.a(NewBaseApplication.getContext(), this.f, intentFilter);
    }

    public boolean c() {
        return b.a();
    }
}
