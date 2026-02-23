package com.xunmeng.pinduoduo.app_widget;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_widget.BaseWidgetProvider;
import com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService;
import com.xunmeng.pinduoduo.app_widget.utils.l;
import com.xunmeng.pinduoduo.app_widget.utils.m;
import com.xunmeng.pinduoduo.app_widget.utils.n;
import com.xunmeng.pinduoduo.app_widget.utils.o;
import com.xunmeng.pinduoduo.app_widget.utils.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class WidgetProviderService implements IWidgetProviderService {
    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onRealWidgetAdd(BaseWidgetProvider baseWidgetProvider) {
        Logger.logI("WidgetProviderService", "onRwA " + baseWidgetProvider, "0");
        if (baseWidgetProvider == null) {
            return;
        }
        if (p.v("onRwA") && l.o()) {
            com.xunmeng.pinduoduo.app_widget.utils.a.a().b(com.xunmeng.pinduoduo.app_widget.stub.e.f(baseWidgetProvider.getClass()));
        }
        p.m();
        j.a().w(baseWidgetProvider);
        if (!com.xunmeng.pinduoduo.app_widget.stub.e.e(baseWidgetProvider)) {
            String d = com.xunmeng.pinduoduo.api_widget.d.d(baseWidgetProvider.getClass());
            com.xunmeng.pinduoduo.app_widget.utils.g.e(d, com.xunmeng.pinduoduo.api_widget.d.a(d));
        }
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onRealWidgetRemove(BaseWidgetProvider baseWidgetProvider) {
        Logger.logI("WidgetProviderService", "onRealWidgetRemove " + baseWidgetProvider, "0");
        if (baseWidgetProvider == null) {
            return;
        }
        if (l.G("WidgetProviderService")) {
            com.xunmeng.pinduoduo.app_widget.subscribe.c.a().b(baseWidgetProvider);
        }
        j.a().x(baseWidgetProvider);
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onSkipRefresh(Class cls, String str) {
        Logger.logI("WidgetProviderService", "onSkipRefresh " + cls + " reason " + str, "0");
        String d = com.xunmeng.pinduoduo.api_widget.d.d(cls);
        if (TextUtils.isEmpty(d)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072jm", "0");
        } else {
            com.xunmeng.pinduoduo.app_widget.stub.f.c().k(d, false);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onUpdateRefresh(final BaseWidgetProvider baseWidgetProvider, final int i) {
        Logger.logI("WidgetProviderService", "onUpdateRefresh , source: " + i, "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.CS, "widget_update", new Runnable(this, baseWidgetProvider, i) { // from class: com.xunmeng.pinduoduo.app_widget.k

            /* renamed from: a  reason: collision with root package name */
            private final WidgetProviderService f8025a;
            private final BaseWidgetProvider b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8025a.lambda$onUpdateRefresh$0$WidgetProviderService(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8025a = this;
                this.b = baseWidgetProvider;
                this.c = i;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onUpdateWidget(final Class cls, final RemoteViews remoteViews, final com.xunmeng.pinduoduo.api_widget.b bVar) {
        Logger.logI("WidgetProviderService", "onNewUpdateWidget " + cls + " remoteViews=" + remoteViews, "0");
        if (remoteViews == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072jo", "0");
        } else if (cls == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072jp", "0");
        } else {
            if (bVar == null) {
                bVar = new com.xunmeng.pinduoduo.api_widget.b();
            }
            if (bVar.f6469a == 0) {
                bVar.f6469a = R.id.api_widget_watermark_root;
            }
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "update_widget", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.WidgetProviderService.1
                @Override // java.lang.Runnable
                public void run() {
                    o.a(cls, remoteViews, bVar);
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onWidgetAdd(BaseWidgetProvider baseWidgetProvider) {
        Logger.logI("WidgetProviderService", "onWidgetAdd " + baseWidgetProvider, "0");
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onWidgetOptionsChanged(BaseWidgetProvider baseWidgetProvider, Bundle bundle) {
        int i;
        if (Build.VERSION.SDK_INT < 16) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072jS", "0");
        } else if (bundle == null) {
        } else {
            if (p.v("onWidgetOptionsChanged") && baseWidgetProvider != null && l.o()) {
                String f = com.xunmeng.pinduoduo.app_widget.stub.e.f(baseWidgetProvider.getClass());
                if (com.xunmeng.pinduoduo.app_widget.utils.a.a().c(f)) {
                    Map<String, Boolean> aj = m.b().aj();
                    if (aj == null) {
                        aj = new HashMap<>();
                    }
                    Logger.logI("WidgetProviderService.ManualDeal", "onWidgetOptionsChanged id == " + f, "0");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(aj, f, true);
                    m.b().ai(aj);
                    com.xunmeng.pinduoduo.app_widget.stub.c.b.j(13, baseWidgetProvider.getClass());
                }
            }
            int i2 = bundle.getInt("appWidgetMinWidth");
            int i3 = bundle.getInt("appWidgetMaxHeight");
            int i4 = 0;
            if (i2 > 0) {
                i = ScreenUtil.dip2px(i2);
            } else {
                i = 0;
            }
            if (i3 > 0) {
                i4 = ScreenUtil.dip2px(i3);
            }
            Logger.logI("WidgetProviderService", "onAppWidgetOptionsChanged: width=" + i2 + " height=" + i3, "0");
            Logger.logI("WidgetProviderService", "onAppWidgetOptionsChanged: widgetWidth=" + i + " widgetHeight=" + i4, "0");
            com.xunmeng.pinduoduo.app_widget.stub.a.e.a().b(baseWidgetProvider, i, i4);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService
    public void onWidgetRemove(BaseWidgetProvider baseWidgetProvider) {
        Logger.logI("WidgetProviderService", "onWidgetRemove " + baseWidgetProvider, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onUpdateRefresh$0$WidgetProviderService(final BaseWidgetProvider baseWidgetProvider, final int i) {
        if (com.xunmeng.pinduoduo.app_widget.stub.e.e(baseWidgetProvider)) {
            com.xunmeng.pinduoduo.app_widget.stub.c.b.j(i, baseWidgetProvider.getClass());
            return;
        }
        final String d = com.xunmeng.pinduoduo.api_widget.d.d(baseWidgetProvider.getClass());
        if (com.xunmeng.pinduoduo.app_widget.utils.i.P()) {
            if (com.xunmeng.pinduoduo.app_widget.utils.f.a(d) == null) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("WidgetProviderService#widget_update_refresh", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.WidgetProviderService.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.app_widget.stub.f.c().j(d);
                        baseWidgetProvider.g(11);
                    }
                });
                return;
            }
        } else {
            com.xunmeng.pinduoduo.app_widget.stub.f.c().j(d);
        }
        if (com.xunmeng.pinduoduo.app_widget.utils.i.D() && !n.f(i)) {
            Logger.logI("WidgetProviderService", "update refresh clock denied " + d, "0");
        } else if (com.xunmeng.pinduoduo.app_widget.stub.f.c().f(d, i)) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("WidgetProviderService#widget_update_refresh", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.WidgetProviderService.3
                @Override // java.lang.Runnable
                public void run() {
                    baseWidgetProvider.g(i);
                }
            });
        }
    }
}
