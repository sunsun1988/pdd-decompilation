package com.xunmeng.pinduoduo.msg_floating.ui.view;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.msg_base_resource.util.e;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements e {
    private Context e;
    private WindowManager f;
    private String g = com.pushsdk.a.d;

    @Override // com.xunmeng.pinduoduo.msg_base_resource.util.e
    public boolean b(View view, WindowManager.LayoutParams layoutParams) {
        WindowManager windowManager;
        if (view != null && layoutParams != null && (windowManager = this.f) != null) {
            try {
                com.xunmeng.pinduoduo.sensitive_api.a.a(windowManager, view, layoutParams, "com.xunmeng.pinduoduo.msg_floating.ui.view.MsgExposureImpl");
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007468\u0005\u0007%s", "0", view);
                return true;
            } catch (Throwable th) {
                try {
                    this.g = th.getClass().getSimpleName() + " : " + th.getMessage();
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
                Logger.e("LFS.DesShowImpl", "addView exception: ", th);
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.msg_base_resource.util.e
    public boolean a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745D", "0");
        return com.xunmeng.pinduoduo.msg_floating.a.a.c();
    }

    @Override // com.xunmeng.pinduoduo.msg_base_resource.util.e
    public boolean c(View view) {
        WindowManager windowManager = this.f;
        if (windowManager != null) {
            try {
                windowManager.removeView(view);
                Logger.logI("LFS.DesShowImpl", "remove %s", "0", view);
                return true;
            } catch (Throwable th) {
                Logger.e("LFS.DesShowImpl", "removeView %s", th);
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.msg_base_resource.util.e
    public boolean d(View view, WindowManager.LayoutParams layoutParams) {
        WindowManager windowManager = this.f;
        if (windowManager != null) {
            try {
                windowManager.updateViewLayout(view, layoutParams);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000746L\u0005\u0007%s", "0", view);
                return true;
            } catch (Throwable th) {
                Logger.e("LFS.DesShowImpl", "updateViewLayout %s", th);
            }
        }
        return false;
    }

    public a() {
        Application application = PddActivityThread.getApplication();
        this.e = application;
        this.f = (WindowManager) l.P(application, "window");
    }
}
