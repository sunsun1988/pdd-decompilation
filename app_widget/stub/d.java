package com.xunmeng.pinduoduo.app_widget.stub;

import android.app.PddActivityThread;
import android.widget.RemoteViews;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_widget.utils.p;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public RemoteViews a(String str, boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072jV\u0005\u0007%b", "0", Boolean.valueOf(z));
        RemoteViews remoteViews = new RemoteViews(l.F(PddActivityThread.getApplication()), b(str, z));
        c(str, z, remoteViews);
        remoteViews.setImageViewResource(R.id.stub_image, R.drawable.pdd_res_0x7f070063);
        return remoteViews;
    }

    private int b(String str, boolean z) {
        if (!z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072km", "0");
            return R.layout.pdd_res_0x7f0c004f;
        } else if (p.l(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kn", "0");
            return R.layout.pdd_res_0x7f0c0c59;
        } else if (p.k(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ks", "0");
            return R.layout.pdd_res_0x7f0c0c60;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kt", "0");
            return R.layout.pdd_res_0x7f0c004f;
        }
    }

    private void c(String str, boolean z, RemoteViews remoteViews) {
        String str2;
        if (p.j(str)) {
            if (z) {
                str2 = "#00000000";
            } else {
                str2 = "#63000000";
            }
            remoteViews.setInt(R.id.widget_root, "setBackgroundColor", h.a(str2));
        }
    }
}
