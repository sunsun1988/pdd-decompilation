package com.xunmeng.pinduoduo.patch;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.n;
import com.xunmeng.pinduoduo.patch.c;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f18890a;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.patch.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public interface InterfaceC0767a {
            void b();
        }

        public a(Context context, final InterfaceC0767a interfaceC0767a) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            n.a(context, new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.patch.a_0$a_0$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    String action;
                    c.a.InterfaceC0767a interfaceC0767a2;
                    if (intent == null) {
                        action = com.pushsdk.a.d;
                    } else {
                        action = intent.getAction();
                    }
                    if (l.R("android.intent.action.SCREEN_OFF", action) && (interfaceC0767a2 = interfaceC0767a) != null) {
                        interfaceC0767a2.b();
                    }
                    n.c(context2, this);
                }
            }, intentFilter);
        }
    }
}
