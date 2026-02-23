package com.xunmeng.pinduoduo.pdd_bandage;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.app_upgrade.bean.AppUpgradeInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.l.d.b;
import com.xunmeng.pinduoduo.l.g;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.safemode.u;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements g {
    private String h(Activity activity) {
        if (activity == null) {
            return "null";
        }
        return activity.toString();
    }

    @Override // com.xunmeng.pinduoduo.l.g
    public void f(b.C0696b c0696b, boolean z) {
        String str;
        String str2;
        String str3;
        if (c0696b == null) {
            return;
        }
        final Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        if (g == null || com.xunmeng.pinduoduo.util.a.d(g)) {
            if (z) {
                g = com.xunmeng.pinduoduo.util.a.f().h();
            }
            if (g == null || com.xunmeng.pinduoduo.util.a.d(g)) {
                Logger.logE("Pdd.BandageBehavior", "guideUpgrade failed for bad activity,cur activity is " + h(g), "0");
                return;
            }
        }
        AppUpgradeInfo appUpgradeInfo = new AppUpgradeInfo();
        if (TextUtils.isEmpty(c0696b.b)) {
            str = ImString.getStringForAop(g, R.string.bandage_default_title);
        } else {
            str = c0696b.b;
        }
        appUpgradeInfo.title = str;
        if (TextUtils.isEmpty(c0696b.c)) {
            str2 = ImString.getStringForAop(g, R.string.bandage_default_tips);
        } else {
            str2 = c0696b.c;
        }
        appUpgradeInfo.tips = str2;
        if (TextUtils.isEmpty(c0696b.e)) {
            str3 = ImString.getStringForAop(g, R.string.bandage_default_ok_btn_text);
        } else {
            str3 = c0696b.e;
        }
        appUpgradeInfo.okText = str3;
        if (!TextUtils.isEmpty(c0696b.d)) {
            appUpgradeInfo.subtitle = c0696b.d;
        }
        final com.xunmeng.app_upgrade.ui.a aVar = new com.xunmeng.app_upgrade.ui.a(g, appUpgradeInfo);
        final Dialog dialog = new Dialog(g, R.style.pdd_res_0x7f110222);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        dialog.setContentView(aVar.i());
        dialog.show();
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074j7", "0");
        aVar.i().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.pdd_bandage.b.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                aVar.i().getViewTreeObserver().removeGlobalOnLayoutListener(this);
                int measuredHeight = aVar.i().getMeasuredHeight();
                Window window = dialog.getWindow();
                if (window == null) {
                    return;
                }
                WindowManager.LayoutParams attributes = window.getAttributes();
                WindowManager windowManager = g.getWindowManager();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                com.xunmeng.pinduoduo.aop_defensor.d.e(windowManager.getDefaultDisplay(), displayMetrics);
                int i = displayMetrics.widthPixels;
                double d = displayMetrics.heightPixels;
                Double.isNaN(d);
                int i2 = (int) (d * 0.65d);
                if (measuredHeight > i2) {
                    attributes.height = i2;
                } else {
                    attributes.height = -2;
                }
                double d2 = i;
                Double.isNaN(d2);
                attributes.width = (int) (d2 * 0.78d);
                window.setAttributes(attributes);
                window.setBackgroundDrawableResource(17170445);
            }
        });
        aVar.e(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.pdd_bandage.b.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.g(view.getContext(), "com.xunmeng.pinduoduo");
            }
        });
        aVar.g(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.pdd_bandage.b.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
    }

    public void g(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", r.a("market://details?id=" + str));
            intent.addFlags(268435456);
            com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.pdd_bandage.b_2#a");
        } catch (ActivityNotFoundException e) {
            ThrowableExtension.printStackTrace(e);
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074jp", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.l.g
    public void a(Throwable th) {
        int i = com.xunmeng.pinduoduo.util.a.f().i();
        Logger.logE("Pdd.BandageBehavior", "cur activity count is " + i, "0");
        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        if (!com.xunmeng.pinduoduo.util.a.d(g)) {
            Logger.e("Pdd.BandageBehavior", "finish fatal activity:" + h(g), th);
            g.finish();
            return;
        }
        Logger.e("Pdd.BandageBehavior", "can not finish fatal activity:" + h(g), th);
    }

    @Override // com.xunmeng.pinduoduo.l.g
    public void b(Throwable th) {
        Activity h = com.xunmeng.pinduoduo.util.a.f().h();
        if (!com.xunmeng.pinduoduo.util.a.d(h)) {
            Logger.e("Pdd.BandageBehavior", "finish previous activity:" + h(h), th);
            h.finish();
            return;
        }
        Logger.e("Pdd.BandageBehavior", "can not finish previous activity:" + h(h), th);
    }

    @Override // com.xunmeng.pinduoduo.l.g
    public void c(Throwable th) {
        com.xunmeng.pinduoduo.apm.crash.core.a.l().A(th);
    }

    @Override // com.xunmeng.pinduoduo.l.g
    public void d(String str) {
        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        if (g != null) {
            Logger.logE("Pdd.BandageBehavior", "router:" + str, "0");
            RouterService.getInstance().go(g, str, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.l.g
    public void e() {
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "BandageLoader", new Runnable() { // from class: com.xunmeng.pinduoduo.pdd_bandage.b.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.logE("Pdd.BandageBehavior", "load patch in thread:" + Thread.currentThread().getName(), "0");
                u.a(NewBaseApplication.getContext(), null, "https://meta.pinduoduo.com/api/app/v2/patch/upgrade", "bandage");
            }
        });
    }
}
