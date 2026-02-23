package com.xunmeng.pinduoduo.app_widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DdWidgetReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static Runnable f7991a = new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetReceiver.3
        @Override // java.lang.Runnable
        public void run() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072j9", "0");
            j.a().k();
        }
    };

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        Logger.logI("WidgetBroadcast", " on receive " + action, "0");
        if (l.R("android.intent.action.USER_PRESENT", action)) {
            boolean d = com.xunmeng.pinduoduo.app_widget.utils.i.d();
            Logger.logI("WidgetBroadcast", "isHomeRefresh " + d, "0");
            if (com.xunmeng.pinduoduo.app_widget.utils.i.k()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ja", "0");
                if (d) {
                    j.a().c(2);
                }
                j.a().j();
            }
        } else if (l.R("android.intent.action.SCREEN_OFF", action)) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).postDelayed("DdWidgetReceiver#onReceive", f7991a, 500L);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("DdWidgetReceiver#onReceive", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.app_widget.subscribe.e.a();
                    ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetReceiver#onReceive", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetReceiver.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.xunmeng.pinduoduo.app_widget.subscribe.b.b().c();
                        }
                    });
                }
            });
            if (RomOsUtil.d() && com.xunmeng.pinduoduo.app_widget.utils.l.E("WidgetBroadcast")) {
                ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetReceiver#onReceive", a.f8004a);
            }
            if (com.xunmeng.pinduoduo.app_widget.utils.l.H("WidgetBroadcast")) {
                ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetReceiver#onReceive", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetReceiver.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.app_widget.desk_shortcut.a.a();
                    }
                });
            }
        } else if (l.R("android.intent.action.SCREEN_ON", action)) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).removeCallbacks(f7991a);
        }
    }
}
