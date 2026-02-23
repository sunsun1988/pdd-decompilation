package com.xunmeng.pinduoduo.api_widget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class BaseWidgetProvider extends AppWidgetProvider implements a {
    public void c(Context context) {
        Logger.logI("BaseWidgetProvider", "onRealEnabled " + this, "0");
    }

    public void d(Context context) {
        Logger.logI("BaseWidgetProvider", "onRealDisabled " + this, "0");
    }

    @Override // com.xunmeng.pinduoduo.api_widget.a
    public void e(Context context, Bundle bundle) {
        Logger.logI("BaseWidgetProvider", "afterClickJump for " + this, "0");
    }

    @Override // com.xunmeng.pinduoduo.api_widget.a
    public void f(Context context, Bundle bundle) {
        Logger.logI("BaseWidgetProvider", "afterClick for " + this, "0");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i, bundle);
        ((IWidgetProviderService) Router.build("app_widget_provider_service").getGlobalService(IWidgetProviderService.class)).onWidgetOptionsChanged(this, bundle);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        super.onDeleted(context, iArr);
        Logger.logI("BaseWidgetProvider", "onDeleted " + this, "0");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        super.onDisabled(context);
        Logger.logI("BaseWidgetProvider", "onDisabled " + this, "0");
        IWidgetProviderService iWidgetProviderService = (IWidgetProviderService) Router.build("app_widget_provider_service").getGlobalService(IWidgetProviderService.class);
        iWidgetProviderService.onWidgetRemove(this);
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_widget_real_disable_5420", true);
        boolean isFlowControl2 = AbTest.instance().isFlowControl("ab_widget_ds_any_way_6580", false);
        Logger.logI("BaseWidgetProvider", "ds an wy " + isFlowControl2, "0");
        if (isFlowControl) {
            if (c.a().c(this)) {
                iWidgetProviderService.onRealWidgetRemove(this);
                d(context);
                return;
            } else if (isFlowControl2) {
                iWidgetProviderService.onRealWidgetRemove(this);
                d(context);
                return;
            } else {
                return;
            }
        }
        iWidgetProviderService.onRealWidgetRemove(this);
        d(context);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        super.onEnabled(context);
        Logger.logI("BaseWidgetProvider", "onEnabled " + this, "0");
        IWidgetProviderService iWidgetProviderService = (IWidgetProviderService) Router.build("app_widget_provider_service").getGlobalService(IWidgetProviderService.class);
        iWidgetProviderService.onWidgetAdd(this);
        if (AbTest.instance().isFlowControl("ab_widget_real_enable_5420", true)) {
            if (c.a().b(this)) {
                iWidgetProviderService.onRealWidgetAdd(this);
                c(context);
                return;
            }
            return;
        }
        iWidgetProviderService.onRealWidgetAdd(this);
        c(context);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            super.onReceive(context, intent);
        } catch (Throwable th) {
            Logger.w("BaseWidgetProvider", th);
            intent.setAction(com.pushsdk.a.d);
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Vb", "0");
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        super.onUpdate(context, appWidgetManager, iArr);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071UP", "0");
        ((IWidgetProviderService) Router.build("app_widget_provider_service").getGlobalService(IWidgetProviderService.class)).onUpdateRefresh(this, 4);
    }

    @Override // com.xunmeng.pinduoduo.api_widget.a
    public void a(int i, String str) {
    }

    @Override // com.xunmeng.pinduoduo.api_widget.a
    public long b() {
        return 0L;
    }
}
