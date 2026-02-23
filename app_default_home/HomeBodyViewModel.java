package com.xunmeng.pinduoduo.app_default_home;

import android.app.Application;
import android.arch.lifecycle.AndroidViewModel;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeBodyViewModel extends AndroidViewModel {
    private boolean c;

    public void a(h hVar, boolean z, com.xunmeng.pinduoduo.glide.monitor.c cVar) {
        if (this.c) {
            return;
        }
        this.c = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000720J", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("body_first_request_image_ready");
        if (cVar != null) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().c("body_image_thread_switch_time", cVar.e());
        }
        if (!z) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("body_first_request_image_exception", "1");
        }
        hVar.Y();
    }

    public HomeBodyViewModel(Application application) {
        super(application);
        this.c = false;
    }

    public boolean b() {
        return this.c;
    }
}
