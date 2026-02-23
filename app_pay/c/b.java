package com.xunmeng.pinduoduo.app_pay.c;

import android.app.Activity;
import android.app.PddActivityThread;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.PayActivity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static volatile b e;
    private boolean f = false;
    private ServiceConnection g = new ServiceConnection() { // from class: com.xunmeng.pinduoduo.app_pay.c.b.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Logger.logI("Pay2Manager", "onServiceConnected " + componentName, "0");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Logger.logI("Pay2Manager", "onServiceDisconnected " + componentName, "0");
            Message0 message0 = new Message0();
            message0.name = "wechat_killed";
            MessageCenter.getInstance().send(message0);
        }
    };

    public static b a() {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = new b();
                }
            }
        }
        return e;
    }

    public static void d(Context context, Intent intent) {
        if ((context instanceof Activity) && PayActivity.m()) {
            Activity activity = (Activity) context;
            Logger.logI("Pay2Manager", "startActivity " + activity + " " + intent, "0");
            com.xunmeng.pinduoduo.sa.aop.b.c(activity, intent, 1234, "com.xunmeng.pinduoduo.app_pay.sdk.Pay2Manager#startActivity");
            return;
        }
        com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.app_pay.sdk.Pay2Manager#startActivity");
    }

    public void c() {
        if (!this.f) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dN", "0");
        try {
            com.xunmeng.pinduoduo.sa.aop.c.d(PddActivityThread.getApplication(), this.g, "com.xunmeng.pinduoduo.app_pay.sdk.Pay2Manager#unbind");
        } catch (Throwable th) {
            Logger.w("Pay2Manager", th);
        }
    }

    private b() {
    }

    public void b() {
        boolean l = com.xunmeng.pinduoduo.app_pay.a.l();
        this.f = l;
        if (!l) {
            return;
        }
        Logger.logI("Pay2Manager", "bind", "0");
        try {
            Intent intent = new Intent();
            intent.setClassName("com.tencent.mm", "com.tencent.mm.plugin.account.model.AccountAuthenticatorService");
            intent.setAction("android.accounts.AccountAuthenticator");
            boolean c = com.xunmeng.pinduoduo.sa.aop.c.c(PddActivityThread.getApplication(), intent, this.g, 1, "com.xunmeng.pinduoduo.app_pay.sdk.Pay2Manager#bind");
            Logger.logI("Pay2Manager", "bind service " + c, "0");
        } catch (Throwable th) {
            Logger.w("Pay2Manager", th);
        }
    }
}
