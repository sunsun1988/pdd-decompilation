package com.xunmeng.pinduoduo.msg_floating.a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private static volatile f h;
    private WindowManager e;
    private String f;
    private String g;

    public static f a(Context context) {
        if (h == null) {
            synchronized (f.class) {
                if (h == null) {
                    h = new f(context);
                }
            }
        }
        return h;
    }

    private void i() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rotationResult", this.f);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "metricsResult", this.g);
        ITracker.error().e(30069).d(600).f("there is disagreement while checking screen landscape").g(hashMap).l();
    }

    public boolean b() {
        WindowManager windowManager = this.e;
        if (windowManager == null) {
            return true;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation == 3) {
                        this.f = "ROTATION_270";
                    }
                } else {
                    this.f = "ROTATION_180";
                }
            } else {
                this.f = "ROTATION_90";
            }
        } else {
            this.f = "ROTATION_0";
        }
        Logger.logI("LFS.ScreenOrientationUtil", this.f, "0");
        if (rotation == 1 || rotation == 3) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.e == null) {
            return true;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        com.xunmeng.pinduoduo.aop_defensor.d.e(this.e.getDefaultDisplay(), displayMetrics);
        String h2 = com.xunmeng.pinduoduo.aop_defensor.h.h("widthPixels: %d, heightPixels: %d", Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        this.g = h2;
        Logger.logI("LFS.ScreenOrientationUtil", h2, "0");
        if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
            return true;
        }
        return false;
    }

    private f(Context context) {
        this.e = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "window");
    }

    public void d() {
        boolean c = c();
        boolean b = b();
        if (c && b) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742y", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000742l", "0");
        if (AbTest.instance().isFlowControl("ab_lfs_enable_report_landscape_disagreement_5350", false)) {
            i();
        }
    }
}
